package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.FileRegion;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class HttpObjectEncoder<H extends HttpMessage> extends MessageToMessageEncoder<Object> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int COPY_CONTENT_THRESHOLD = 128;
    private static final ByteBuf CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2).writeByte(13).writeByte(10)).asReadOnly();
    static final int CRLF_SHORT = 3338;
    private static final float HEADERS_WEIGHT_HISTORICAL = 0.8f;
    private static final float HEADERS_WEIGHT_NEW = 0.2f;
    private static final int ST_CONTENT_ALWAYS_EMPTY = 3;
    private static final int ST_CONTENT_CHUNK = 2;
    private static final int ST_CONTENT_NON_CHUNK = 1;
    private static final int ST_INIT = 0;
    private static final float TRAILERS_WEIGHT_HISTORICAL = 0.8f;
    private static final float TRAILERS_WEIGHT_NEW = 0.2f;
    private static final byte[] ZERO_CRLF_CRLF;
    private static final ByteBuf ZERO_CRLF_CRLF_BUF;
    private static final int ZERO_CRLF_MEDIUM = 3149066;
    private float headersEncodedSizeAccumulator = 256.0f;
    private final List<Object> out = new ArrayList();
    private int state = 0;
    private float trailersEncodedSizeAccumulator = 256.0f;

    static {
        byte[] bArr = {48, 13, 10, 13, 10};
        ZERO_CRLF_CRLF = bArr;
        ZERO_CRLF_CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(bArr.length).writeBytes(bArr)).asReadOnly();
    }

    private static void addEncodedLengthHex(ChannelHandlerContext channelHandlerContext, long j10, List<Object> list) {
        String hexString = Long.toHexString(j10);
        ByteBuf buffer = channelHandlerContext.alloc().buffer(hexString.length() + 2);
        buffer.writeCharSequence(hexString, CharsetUtil.US_ASCII);
        ByteBufUtil.writeShortBE(buffer, CRLF_SHORT);
        list.add(buffer);
    }

    private static boolean bypassEncoderIfEmpty(ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.isReadable()) {
            return false;
        }
        list.add(byteBuf.retain());
        return true;
    }

    private static boolean checkContentState(int i10) {
        return i10 == 2 || i10 == 1 || i10 == 3;
    }

    @Deprecated
    protected static void encodeAscii(String str, ByteBuf byteBuf) {
        byteBuf.writeCharSequence(str, CharsetUtil.US_ASCII);
    }

    private void encodeByteBufAndTrailers(int i10, ChannelHandlerContext channelHandlerContext, List<Object> list, ByteBuf byteBuf, HttpHeaders httpHeaders) {
        ByteBuf byteBuf2;
        if (i10 != 1) {
            if (i10 == 2) {
                encodeChunkedHttpContent(channelHandlerContext, byteBuf, httpHeaders, list);
                return;
            } else if (i10 != 3) {
                throw new Error();
            }
        } else if (byteBuf.isReadable()) {
            byteBuf2 = byteBuf.retain();
            list.add(byteBuf2);
        }
        byteBuf2 = Unpooled.EMPTY_BUFFER;
        list.add(byteBuf2);
    }

    private void encodeByteBufContent(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        try {
            if (!bypassEncoderIfEmpty(byteBuf, list)) {
                encodeByteBufAndTrailers(this.state, channelHandlerContext, list, byteBuf, (HttpHeaders) null);
                byteBuf.release();
            }
        } finally {
            byteBuf.release();
        }
    }

    private void encodeByteBufHttpContent(int i10, ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2, HttpHeaders httpHeaders, List<Object> list) {
        if (i10 != 1) {
            if (i10 == 2) {
                list.add(byteBuf);
                encodeChunkedHttpContent(channelHandlerContext, byteBuf2, httpHeaders, list);
                return;
            } else if (i10 != 3) {
                throw new Error();
            }
        } else if (encodeContentNonChunk(list, byteBuf, byteBuf2)) {
            return;
        }
        list.add(byteBuf);
    }

    private void encodeChunkedHttpContent(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, HttpHeaders httpHeaders, List<Object> list) {
        int readableBytes = byteBuf.readableBytes();
        if (readableBytes > 0) {
            addEncodedLengthHex(channelHandlerContext, (long) readableBytes, list);
            list.add(byteBuf.retain());
            list.add(CRLF_BUF.duplicate());
        }
        if (httpHeaders != null) {
            encodeTrailingHeaders(channelHandlerContext, httpHeaders, list);
        } else if (readableBytes == 0) {
            list.add(byteBuf.retain());
        }
    }

    private static boolean encodeContentNonChunk(List<Object> list, ByteBuf byteBuf, ByteBuf byteBuf2) {
        int readableBytes = byteBuf2.readableBytes();
        if (readableBytes <= 0) {
            return false;
        }
        if (byteBuf.maxFastWritableBytes() >= readableBytes) {
            byteBuf.writeBytes(byteBuf2);
        } else {
            list.add(byteBuf);
            byteBuf = byteBuf2.retain();
        }
        list.add(byteBuf);
        return true;
    }

    private static int encodeEmptyLastHttpContent(int i10, List<Object> list) {
        ByteBuf byteBuf;
        if (i10 != 1) {
            if (i10 == 2) {
                byteBuf = ZERO_CRLF_CRLF_BUF.duplicate();
                list.add(byteBuf);
                return 0;
            } else if (i10 != 3) {
                throw new Error();
            }
        }
        byteBuf = Unpooled.EMPTY_BUFFER;
        list.add(byteBuf);
        return 0;
    }

    private void encodeFileRegionContent(ChannelHandlerContext channelHandlerContext, FileRegion fileRegion, List<Object> list) {
        Object obj;
        try {
            int i10 = this.state;
            if (i10 == 1) {
                if (fileRegion.count() > 0) {
                    obj = fileRegion.retain();
                }
                obj = Unpooled.EMPTY_BUFFER;
            } else if (i10 == 2) {
                encodedChunkedFileRegionContent(channelHandlerContext, fileRegion, list);
            } else if (i10 == 3) {
                obj = Unpooled.EMPTY_BUFFER;
            } else {
                throw new Error();
            }
            list.add(obj);
        } finally {
            fileRegion.release();
        }
    }

    private void encodeFullHttpMessage(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
        FullHttpMessage fullHttpMessage = (FullHttpMessage) obj;
        try {
            int i10 = this.state;
            if (i10 != 0) {
                throwUnexpectedMessageTypeEx(obj, i10);
            }
            HttpMessage httpMessage = (HttpMessage) obj;
            boolean z10 = true;
            int i11 = isContentAlwaysEmpty(httpMessage) ? 3 : HttpUtil.isTransferEncodingChunked(httpMessage) ? 2 : 1;
            ByteBuf content = fullHttpMessage.content();
            ByteBuf buffer = channelHandlerContext.alloc().buffer(((int) this.headersEncodedSizeAccumulator) + (content.readableBytes() > 0 && i11 == 1 && content.readableBytes() <= Math.max(128, ((int) this.headersEncodedSizeAccumulator) / 8) ? content.readableBytes() : 0));
            encodeInitialLine(buffer, httpMessage);
            if (i11 != 3) {
                z10 = false;
            }
            sanitizeHeadersBeforeEncode(httpMessage, z10);
            encodeHeaders(httpMessage.headers(), buffer);
            ByteBufUtil.writeShortBE(buffer, CRLF_SHORT);
            this.headersEncodedSizeAccumulator = (((float) padSizeForAccumulation(buffer.readableBytes())) * 0.2f) + (this.headersEncodedSizeAccumulator * 0.8f);
            encodeByteBufHttpContent(i11, channelHandlerContext, buffer, content, fullHttpMessage.trailingHeaders(), list);
        } finally {
            fullHttpMessage.release();
        }
    }

    private void encodeHttpContent(ChannelHandlerContext channelHandlerContext, HttpContent httpContent, List<Object> list) {
        try {
            encodeByteBufAndTrailers(this.state, channelHandlerContext, list, httpContent.content(), (HttpHeaders) null);
        } finally {
            httpContent.release();
        }
    }

    private void encodeHttpMessageLastContent(ChannelHandlerContext channelHandlerContext, H h10, List<Object> list) throws Exception {
        LastHttpContent lastHttpContent = (LastHttpContent) h10;
        try {
            int i10 = this.state;
            if (i10 != 0) {
                throwUnexpectedMessageTypeEx(h10, i10);
            }
            ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
            encodeByteBufHttpContent(this.state, channelHandlerContext2, encodeInitHttpMessage(channelHandlerContext, h10), lastHttpContent.content(), lastHttpContent.trailingHeaders(), list);
            this.state = 0;
        } finally {
            lastHttpContent.release();
        }
    }

    private void encodeHttpMessageNotLastContent(ChannelHandlerContext channelHandlerContext, H h10, List<Object> list) throws Exception {
        HttpContent httpContent = (HttpContent) h10;
        try {
            int i10 = this.state;
            if (i10 != 0) {
                throwUnexpectedMessageTypeEx(h10, i10);
            }
            ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
            encodeByteBufHttpContent(this.state, channelHandlerContext2, encodeInitHttpMessage(channelHandlerContext, h10), httpContent.content(), (HttpHeaders) null, list);
        } finally {
            httpContent.release();
        }
    }

    private ByteBuf encodeInitHttpMessage(ChannelHandlerContext channelHandlerContext, H h10) throws Exception {
        ByteBuf buffer = channelHandlerContext.alloc().buffer((int) this.headersEncodedSizeAccumulator);
        encodeInitialLine(buffer, h10);
        boolean z10 = true;
        int i10 = isContentAlwaysEmpty(h10) ? 3 : HttpUtil.isTransferEncodingChunked(h10) ? 2 : 1;
        this.state = i10;
        if (i10 != 3) {
            z10 = false;
        }
        sanitizeHeadersBeforeEncode(h10, z10);
        encodeHeaders(h10.headers(), buffer);
        ByteBufUtil.writeShortBE(buffer, CRLF_SHORT);
        this.headersEncodedSizeAccumulator = (((float) padSizeForAccumulation(buffer.readableBytes())) * 0.2f) + (this.headersEncodedSizeAccumulator * 0.8f);
        return buffer;
    }

    private void encodeJustHttpMessage(ChannelHandlerContext channelHandlerContext, H h10, List<Object> list) throws Exception {
        try {
            int i10 = this.state;
            if (i10 != 0) {
                throwUnexpectedMessageTypeEx(h10, i10);
            }
            list.add(encodeInitHttpMessage(channelHandlerContext, h10));
        } finally {
            ReferenceCountUtil.release(h10);
        }
    }

    private void encodeLastHttpContent(ChannelHandlerContext channelHandlerContext, LastHttpContent lastHttpContent, List<Object> list) {
        try {
            encodeByteBufAndTrailers(this.state, channelHandlerContext, list, lastHttpContent.content(), lastHttpContent.trailingHeaders());
            this.state = 0;
        } finally {
            lastHttpContent.release();
        }
    }

    private void encodeNotHttpMessageContentTypes(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) {
        if (this.state == 0) {
            try {
                if (!(obj instanceof ByteBuf) || !bypassEncoderIfEmpty((ByteBuf) obj, list)) {
                    throwUnexpectedMessageTypeEx(obj, 0);
                    ReferenceCountUtil.release(obj);
                } else {
                    return;
                }
            } finally {
                ReferenceCountUtil.release(obj);
            }
        }
        if (obj == LastHttpContent.EMPTY_LAST_CONTENT) {
            this.state = encodeEmptyLastHttpContent(this.state, list);
        } else if (obj instanceof LastHttpContent) {
            encodeLastHttpContent(channelHandlerContext, (LastHttpContent) obj, list);
        } else if (obj instanceof HttpContent) {
            encodeHttpContent(channelHandlerContext, (HttpContent) obj, list);
        } else if (obj instanceof ByteBuf) {
            encodeByteBufContent(channelHandlerContext, (ByteBuf) obj, list);
        } else if (obj instanceof FileRegion) {
            encodeFileRegionContent(channelHandlerContext, (FileRegion) obj, list);
        } else {
            try {
                throwUnexpectedMessageTypeEx(obj, this.state);
            } finally {
                ReferenceCountUtil.release(obj);
            }
        }
    }

    private void encodeTrailingHeaders(ChannelHandlerContext channelHandlerContext, HttpHeaders httpHeaders, List<Object> list) {
        ByteBuf byteBuf;
        if (httpHeaders.isEmpty()) {
            byteBuf = ZERO_CRLF_CRLF_BUF.duplicate();
        } else {
            byteBuf = channelHandlerContext.alloc().buffer((int) this.trailersEncodedSizeAccumulator);
            ByteBufUtil.writeMediumBE(byteBuf, ZERO_CRLF_MEDIUM);
            encodeHeaders(httpHeaders, byteBuf);
            ByteBufUtil.writeShortBE(byteBuf, CRLF_SHORT);
            this.trailersEncodedSizeAccumulator = (((float) padSizeForAccumulation(byteBuf.readableBytes())) * 0.2f) + (this.trailersEncodedSizeAccumulator * 0.8f);
        }
        list.add(byteBuf);
    }

    private static void encodedChunkedFileRegionContent(ChannelHandlerContext channelHandlerContext, FileRegion fileRegion, List<Object> list) {
        Object retain;
        long count = fileRegion.count();
        int i10 = (count > 0 ? 1 : (count == 0 ? 0 : -1));
        if (i10 > 0) {
            addEncodedLengthHex(channelHandlerContext, count, list);
            list.add(fileRegion.retain());
            retain = CRLF_BUF.duplicate();
        } else if (i10 == 0) {
            retain = fileRegion.retain();
        } else {
            return;
        }
        list.add(retain);
    }

    private static int padSizeForAccumulation(int i10) {
        return (i10 << 2) / 3;
    }

    private static void throwUnexpectedMessageTypeEx(Object obj, int i10) {
        throw new IllegalStateException("unexpected message type: " + StringUtil.simpleClassName(obj) + ", state: " + i10);
    }

    private static void writeOutList(ChannelHandlerContext channelHandlerContext, List<Object> list, ChannelPromise channelPromise) {
        int size = list.size();
        if (size == 1) {
            try {
                channelHandlerContext.write(list.get(0), channelPromise);
            } finally {
                list.clear();
            }
        } else if (size > 1) {
            if (channelPromise == channelHandlerContext.voidPromise()) {
                writeVoidPromise(channelHandlerContext, list);
            } else {
                writePromiseCombiner(channelHandlerContext, list, channelPromise);
            }
        }
    }

    private static void writePromiseCombiner(ChannelHandlerContext channelHandlerContext, List<Object> list, ChannelPromise channelPromise) {
        PromiseCombiner promiseCombiner = new PromiseCombiner(channelHandlerContext.executor());
        for (int i10 = 0; i10 < list.size(); i10++) {
            promiseCombiner.add((Future) channelHandlerContext.write(list.get(i10)));
        }
        promiseCombiner.finish(channelPromise);
    }

    private static void writeVoidPromise(ChannelHandlerContext channelHandlerContext, List<Object> list) {
        ChannelPromise voidPromise = channelHandlerContext.voidPromise();
        for (int i10 = 0; i10 < list.size(); i10++) {
            channelHandlerContext.write(list.get(i10), voidPromise);
        }
    }

    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return obj == Unpooled.EMPTY_BUFFER || obj == LastHttpContent.EMPTY_LAST_CONTENT || (obj instanceof FullHttpMessage) || (obj instanceof HttpMessage) || (obj instanceof LastHttpContent) || (obj instanceof HttpContent) || (obj instanceof ByteBuf) || (obj instanceof FileRegion);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
        ByteBuf byteBuf = Unpooled.EMPTY_BUFFER;
        if (obj == byteBuf) {
            list.add(byteBuf);
        } else if (obj instanceof FullHttpMessage) {
            encodeFullHttpMessage(channelHandlerContext, obj, list);
        } else if (obj instanceof HttpMessage) {
            try {
                HttpMessage httpMessage = (HttpMessage) obj;
                if (httpMessage instanceof LastHttpContent) {
                    encodeHttpMessageLastContent(channelHandlerContext, httpMessage, list);
                } else if (httpMessage instanceof HttpContent) {
                    encodeHttpMessageNotLastContent(channelHandlerContext, httpMessage, list);
                } else {
                    encodeJustHttpMessage(channelHandlerContext, httpMessage, list);
                }
            } catch (Exception e10) {
                ReferenceCountUtil.release(obj);
                throw e10;
            }
        } else {
            encodeNotHttpMessageContentTypes(channelHandlerContext, obj, list);
        }
    }

    /* access modifiers changed from: protected */
    public void encodeHeaders(HttpHeaders httpHeaders, ByteBuf byteBuf) {
        Iterator<Map.Entry<CharSequence, CharSequence>> iteratorCharSequence = httpHeaders.iteratorCharSequence();
        while (iteratorCharSequence.hasNext()) {
            Map.Entry next = iteratorCharSequence.next();
            HttpHeadersEncoder.encoderHeader((CharSequence) next.getKey(), (CharSequence) next.getValue(), byteBuf);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void encodeInitialLine(ByteBuf byteBuf, H h10) throws Exception;

    /* access modifiers changed from: protected */
    public boolean isContentAlwaysEmpty(H h10) {
        return false;
    }

    /* access modifiers changed from: protected */
    public void sanitizeHeadersBeforeEncode(H h10, boolean z10) {
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        try {
            if (acceptOutboundMessage(obj)) {
                encode(channelHandlerContext, obj, this.out);
                if (this.out.isEmpty()) {
                    throw new EncoderException(StringUtil.simpleClassName((Object) this) + " must produce at least one message.");
                }
            } else {
                channelHandlerContext.write(obj, channelPromise);
            }
            writeOutList(channelHandlerContext, this.out, channelPromise);
        } catch (EncoderException e10) {
            throw e10;
        } catch (Throwable th2) {
            writeOutList(channelHandlerContext, this.out, channelPromise);
            throw th2;
        }
    }
}
