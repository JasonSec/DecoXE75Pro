package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.DefaultHttpHeadersFactory;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeadersFactory;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.spdy.SpdyHeaders;
import io.netty.util.AsciiString;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Map;

public class SpdyHttpDecoder extends MessageToMessageDecoder<a> {
    private final HttpHeadersFactory headersFactory;
    private final int maxContentLength;
    private final Map<Integer, FullHttpMessage> messageMap;
    private final int spdyVersion;
    private final HttpHeadersFactory trailersFactory;

    public SpdyHttpDecoder(SpdyVersion spdyVersion2, int i10) {
        this(spdyVersion2, i10, new HashMap(), DefaultHttpHeadersFactory.headersFactory(), DefaultHttpHeadersFactory.trailersFactory());
    }

    protected SpdyHttpDecoder(SpdyVersion spdyVersion2, int i10, Map<Integer, FullHttpMessage> map) {
        this(spdyVersion2, i10, map, DefaultHttpHeadersFactory.headersFactory(), DefaultHttpHeadersFactory.trailersFactory());
    }

    protected SpdyHttpDecoder(SpdyVersion spdyVersion2, int i10, Map<Integer, FullHttpMessage> map, HttpHeadersFactory httpHeadersFactory, HttpHeadersFactory httpHeadersFactory2) {
        this.spdyVersion = ((SpdyVersion) ObjectUtil.checkNotNull(spdyVersion2, "version")).getVersion();
        this.maxContentLength = ObjectUtil.checkPositive(i10, "maxContentLength");
        this.messageMap = map;
        this.headersFactory = httpHeadersFactory;
        this.trailersFactory = httpHeadersFactory2;
    }

    @Deprecated
    protected SpdyHttpDecoder(SpdyVersion spdyVersion2, int i10, Map<Integer, FullHttpMessage> map, boolean z10) {
        this(spdyVersion2, i10, map, DefaultHttpHeadersFactory.headersFactory().withValidation(z10), DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    @Deprecated
    public SpdyHttpDecoder(SpdyVersion spdyVersion2, int i10, boolean z10) {
        this(spdyVersion2, i10, new HashMap(), z10);
    }

    private static FullHttpRequest createHttpRequest(SpdyHeadersFrame spdyHeadersFrame, ByteBufAllocator byteBufAllocator) throws Exception {
        SpdyHeaders headers = spdyHeadersFrame.headers();
        AsciiString asciiString = SpdyHeaders.HttpNames.METHOD;
        HttpMethod valueOf = HttpMethod.valueOf(headers.getAsString(asciiString));
        AsciiString asciiString2 = SpdyHeaders.HttpNames.PATH;
        String asString = headers.getAsString(asciiString2);
        AsciiString asciiString3 = SpdyHeaders.HttpNames.VERSION;
        HttpVersion valueOf2 = HttpVersion.valueOf(headers.getAsString(asciiString3));
        headers.remove(asciiString);
        headers.remove(asciiString2);
        headers.remove(asciiString3);
        ByteBuf buffer = byteBufAllocator.buffer();
        try {
            DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(valueOf2, valueOf, asString, buffer);
            headers.remove(SpdyHeaders.HttpNames.SCHEME);
            AsciiString asciiString4 = SpdyHeaders.HttpNames.HOST;
            headers.remove(asciiString4);
            defaultFullHttpRequest.headers().set((CharSequence) HttpHeaderNames.HOST, (Object) (CharSequence) headers.get(asciiString4));
            for (Map.Entry entry : spdyHeadersFrame.headers()) {
                defaultFullHttpRequest.headers().add((CharSequence) entry.getKey(), entry.getValue());
            }
            HttpUtil.setKeepAlive(defaultFullHttpRequest, true);
            defaultFullHttpRequest.headers().remove((CharSequence) HttpHeaderNames.TRANSFER_ENCODING);
            return defaultFullHttpRequest;
        } catch (Throwable th2) {
            buffer.release();
            throw th2;
        }
    }

    private FullHttpResponse createHttpResponse(SpdyHeadersFrame spdyHeadersFrame, ByteBufAllocator byteBufAllocator) throws Exception {
        SpdyHeaders headers = spdyHeadersFrame.headers();
        AsciiString asciiString = SpdyHeaders.HttpNames.STATUS;
        HttpResponseStatus parseLine = HttpResponseStatus.parseLine((CharSequence) headers.get(asciiString));
        AsciiString asciiString2 = SpdyHeaders.HttpNames.VERSION;
        HttpVersion valueOf = HttpVersion.valueOf(headers.getAsString(asciiString2));
        headers.remove(asciiString);
        headers.remove(asciiString2);
        ByteBuf buffer = byteBufAllocator.buffer();
        try {
            DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(valueOf, parseLine, buffer, this.headersFactory, this.trailersFactory);
            for (Map.Entry entry : spdyHeadersFrame.headers()) {
                defaultFullHttpResponse.headers().add((CharSequence) entry.getKey(), entry.getValue());
            }
            HttpUtil.setKeepAlive(defaultFullHttpResponse, true);
            defaultFullHttpResponse.headers().remove((CharSequence) HttpHeaderNames.TRANSFER_ENCODING);
            defaultFullHttpResponse.headers().remove((CharSequence) HttpHeaderNames.TRAILER);
            return defaultFullHttpResponse;
        } catch (Throwable th2) {
            buffer.release();
            throw th2;
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        for (Map.Entry<Integer, FullHttpMessage> value : this.messageMap.entrySet()) {
            ReferenceCountUtil.safeRelease(value.getValue());
        }
        this.messageMap.clear();
        super.channelInactive(channelHandlerContext);
    }

    /* JADX WARNING: type inference failed for: r8v18, types: [io.netty.handler.codec.spdy.SpdyHeadersFrame, io.netty.handler.codec.spdy.SpdySynReplyFrame, io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame] */
    /* JADX WARNING: type inference failed for: r8v20, types: [io.netty.handler.codec.spdy.SpdyHeadersFrame, io.netty.handler.codec.spdy.SpdySynReplyFrame, io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r7, io.netty.handler.codec.spdy.a r8, java.util.List<java.lang.Object> r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdySynStreamFrame
            if (r0 == 0) goto L_0x00db
            io.netty.handler.codec.spdy.SpdySynStreamFrame r8 = (io.netty.handler.codec.spdy.SpdySynStreamFrame) r8
            int r0 = r8.streamId()
            boolean r1 = io.netty.handler.codec.spdy.SpdyCodecUtil.isServerId(r0)
            if (r1 == 0) goto L_0x0075
            int r1 = r8.associatedStreamId()
            if (r1 != 0) goto L_0x0021
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
        L_0x001d:
            r7.writeAndFlush(r8)
            return
        L_0x0021:
            boolean r2 = r8.isLast()
            if (r2 == 0) goto L_0x002f
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            goto L_0x001d
        L_0x002f:
            boolean r2 = r8.isTruncated()
            if (r2 == 0) goto L_0x003d
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INTERNAL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            goto L_0x001d
        L_0x003d:
            io.netty.buffer.ByteBufAllocator r2 = r7.alloc()     // Catch:{ all -> 0x0069 }
            io.netty.handler.codec.http.FullHttpRequest r2 = createHttpRequest(r8, r2)     // Catch:{ all -> 0x0069 }
            io.netty.handler.codec.http.HttpHeaders r3 = r2.headers()     // Catch:{ all -> 0x0069 }
            io.netty.util.AsciiString r4 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.STREAM_ID     // Catch:{ all -> 0x0069 }
            r3.setInt(r4, r0)     // Catch:{ all -> 0x0069 }
            io.netty.handler.codec.http.HttpHeaders r3 = r2.headers()     // Catch:{ all -> 0x0069 }
            io.netty.util.AsciiString r4 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.ASSOCIATED_TO_STREAM_ID     // Catch:{ all -> 0x0069 }
            r3.setInt(r4, r1)     // Catch:{ all -> 0x0069 }
            io.netty.handler.codec.http.HttpHeaders r1 = r2.headers()     // Catch:{ all -> 0x0069 }
            io.netty.util.AsciiString r3 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.PRIORITY     // Catch:{ all -> 0x0069 }
            byte r8 = r8.priority()     // Catch:{ all -> 0x0069 }
            r1.setInt(r3, r8)     // Catch:{ all -> 0x0069 }
            r9.add(r2)     // Catch:{ all -> 0x0069 }
            goto L_0x0233
        L_0x0069:
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
        L_0x0070:
            r7.writeAndFlush(r8)
            goto L_0x0233
        L_0x0075:
            boolean r1 = r8.isTruncated()
            r2 = 1
            if (r1 == 0) goto L_0x009b
            io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame
            r8.<init>(r0)
            r8.setLast(r2)
            io.netty.handler.codec.spdy.SpdyHeaders r9 = r8.headers()
            io.netty.util.AsciiString r0 = io.netty.handler.codec.spdy.SpdyHeaders.HttpNames.STATUS
            io.netty.handler.codec.http.HttpResponseStatus r1 = io.netty.handler.codec.http.HttpResponseStatus.REQUEST_HEADER_FIELDS_TOO_LARGE
            int r1 = r1.code()
            r9.setInt(r0, r1)
            io.netty.util.AsciiString r0 = io.netty.handler.codec.spdy.SpdyHeaders.HttpNames.VERSION
            io.netty.handler.codec.http.HttpVersion r1 = io.netty.handler.codec.http.HttpVersion.HTTP_1_0
            r9.setObject(r0, (java.lang.Object) r1)
            goto L_0x001d
        L_0x009b:
            io.netty.buffer.ByteBufAllocator r1 = r7.alloc()     // Catch:{ all -> 0x00bc }
            io.netty.handler.codec.http.FullHttpRequest r1 = createHttpRequest(r8, r1)     // Catch:{ all -> 0x00bc }
            io.netty.handler.codec.http.HttpHeaders r3 = r1.headers()     // Catch:{ all -> 0x00bc }
            io.netty.util.AsciiString r4 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.STREAM_ID     // Catch:{ all -> 0x00bc }
            r3.setInt(r4, r0)     // Catch:{ all -> 0x00bc }
            boolean r8 = r8.isLast()     // Catch:{ all -> 0x00bc }
            if (r8 == 0) goto L_0x00b7
            r9.add(r1)     // Catch:{ all -> 0x00bc }
            goto L_0x0233
        L_0x00b7:
            r6.putMessage(r0, r1)     // Catch:{ all -> 0x00bc }
            goto L_0x0233
        L_0x00bc:
            io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame
            r8.<init>(r0)
            r8.setLast(r2)
            io.netty.handler.codec.spdy.SpdyHeaders r9 = r8.headers()
            io.netty.util.AsciiString r0 = io.netty.handler.codec.spdy.SpdyHeaders.HttpNames.STATUS
            io.netty.handler.codec.http.HttpResponseStatus r1 = io.netty.handler.codec.http.HttpResponseStatus.BAD_REQUEST
            int r1 = r1.code()
            r9.setInt(r0, r1)
            io.netty.util.AsciiString r0 = io.netty.handler.codec.spdy.SpdyHeaders.HttpNames.VERSION
            io.netty.handler.codec.http.HttpVersion r1 = io.netty.handler.codec.http.HttpVersion.HTTP_1_0
            r9.setObject(r0, (java.lang.Object) r1)
            goto L_0x0070
        L_0x00db:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdySynReplyFrame
            r1 = 0
            if (r0 == 0) goto L_0x0123
            io.netty.handler.codec.spdy.SpdySynReplyFrame r8 = (io.netty.handler.codec.spdy.SpdySynReplyFrame) r8
            int r0 = r8.streamId()
            boolean r3 = r8.isTruncated()
            if (r3 == 0) goto L_0x00f6
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INTERNAL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            goto L_0x001d
        L_0x00f6:
            io.netty.buffer.ByteBufAllocator r3 = r7.alloc()     // Catch:{ all -> 0x011a }
            io.netty.handler.codec.http.FullHttpResponse r3 = r6.createHttpResponse(r8, r3)     // Catch:{ all -> 0x011a }
            io.netty.handler.codec.http.HttpHeaders r4 = r3.headers()     // Catch:{ all -> 0x011a }
            io.netty.util.AsciiString r5 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.STREAM_ID     // Catch:{ all -> 0x011a }
            r4.setInt(r5, r0)     // Catch:{ all -> 0x011a }
            boolean r8 = r8.isLast()     // Catch:{ all -> 0x011a }
            if (r8 == 0) goto L_0x0115
            io.netty.handler.codec.http.HttpUtil.setContentLength(r3, r1)     // Catch:{ all -> 0x011a }
            r9.add(r3)     // Catch:{ all -> 0x011a }
            goto L_0x0233
        L_0x0115:
            r6.putMessage(r0, r3)     // Catch:{ all -> 0x011a }
            goto L_0x0233
        L_0x011a:
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            goto L_0x0070
        L_0x0123:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyHeadersFrame
            if (r0 == 0) goto L_0x01bb
            io.netty.handler.codec.spdy.SpdyHeadersFrame r8 = (io.netty.handler.codec.spdy.SpdyHeadersFrame) r8
            int r0 = r8.streamId()
            io.netty.handler.codec.http.FullHttpMessage r3 = r6.getMessage(r0)
            if (r3 != 0) goto L_0x0175
            boolean r3 = io.netty.handler.codec.spdy.SpdyCodecUtil.isServerId(r0)
            if (r3 == 0) goto L_0x0174
            boolean r3 = r8.isTruncated()
            if (r3 == 0) goto L_0x0148
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INTERNAL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            goto L_0x001d
        L_0x0148:
            io.netty.buffer.ByteBufAllocator r3 = r7.alloc()     // Catch:{ all -> 0x016a }
            io.netty.handler.codec.http.FullHttpResponse r3 = r6.createHttpResponse(r8, r3)     // Catch:{ all -> 0x016a }
            io.netty.handler.codec.http.HttpHeaders r4 = r3.headers()     // Catch:{ all -> 0x016a }
            io.netty.util.AsciiString r5 = io.netty.handler.codec.spdy.SpdyHttpHeaders.Names.STREAM_ID     // Catch:{ all -> 0x016a }
            r4.setInt(r5, r0)     // Catch:{ all -> 0x016a }
            boolean r8 = r8.isLast()     // Catch:{ all -> 0x016a }
            if (r8 == 0) goto L_0x0166
            io.netty.handler.codec.http.HttpUtil.setContentLength(r3, r1)     // Catch:{ all -> 0x016a }
            r9.add(r3)     // Catch:{ all -> 0x016a }
            goto L_0x0174
        L_0x0166:
            r6.putMessage(r0, r3)     // Catch:{ all -> 0x016a }
            goto L_0x0174
        L_0x016a:
            io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r8.<init>((int) r0, (io.netty.handler.codec.spdy.SpdyStreamStatus) r9)
            r7.writeAndFlush(r8)
        L_0x0174:
            return
        L_0x0175:
            boolean r7 = r8.isTruncated()
            if (r7 != 0) goto L_0x01a1
            io.netty.handler.codec.spdy.SpdyHeaders r7 = r8.headers()
            java.util.Iterator r7 = r7.iterator()
        L_0x0183:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x01a1
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            io.netty.handler.codec.http.HttpHeaders r2 = r3.headers()
            java.lang.Object r4 = r1.getKey()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r1 = r1.getValue()
            r2.add((java.lang.CharSequence) r4, (java.lang.Object) r1)
            goto L_0x0183
        L_0x01a1:
            boolean r7 = r8.isLast()
            if (r7 == 0) goto L_0x0233
            io.netty.buffer.ByteBuf r7 = r3.content()
            int r7 = r7.readableBytes()
            long r7 = (long) r7
            io.netty.handler.codec.http.HttpUtil.setContentLength(r3, r7)
            r6.removeMessage(r0)
            r9.add(r3)
            goto L_0x0233
        L_0x01bb:
            boolean r7 = r8 instanceof io.netty.handler.codec.spdy.SpdyDataFrame
            if (r7 == 0) goto L_0x0226
            io.netty.handler.codec.spdy.SpdyDataFrame r8 = (io.netty.handler.codec.spdy.SpdyDataFrame) r8
            int r7 = r8.streamId()
            io.netty.handler.codec.http.FullHttpMessage r0 = r6.getMessage(r7)
            if (r0 != 0) goto L_0x01cc
            return
        L_0x01cc:
            io.netty.buffer.ByteBuf r1 = r0.content()
            int r2 = r1.readableBytes()
            int r3 = r6.maxContentLength
            io.netty.buffer.ByteBuf r4 = r8.content()
            int r4 = r4.readableBytes()
            int r3 = r3 - r4
            if (r2 > r3) goto L_0x0205
            io.netty.buffer.ByteBuf r2 = r8.content()
            int r3 = r2.readableBytes()
            int r4 = r2.readerIndex()
            r1.writeBytes((io.netty.buffer.ByteBuf) r2, (int) r4, (int) r3)
            boolean r8 = r8.isLast()
            if (r8 == 0) goto L_0x0233
            int r8 = r1.readableBytes()
            long r1 = (long) r8
            io.netty.handler.codec.http.HttpUtil.setContentLength(r0, r1)
            r6.removeMessage(r7)
            r9.add(r0)
            goto L_0x0233
        L_0x0205:
            r6.removeMessage(r7)
            io.netty.handler.codec.TooLongFrameException r7 = new io.netty.handler.codec.TooLongFrameException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "HTTP content length exceeded "
            r8.append(r9)
            int r9 = r6.maxContentLength
            r8.append(r9)
            java.lang.String r9 = " bytes."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>((java.lang.String) r8)
            throw r7
        L_0x0226:
            boolean r7 = r8 instanceof io.netty.handler.codec.spdy.SpdyRstStreamFrame
            if (r7 == 0) goto L_0x0233
            io.netty.handler.codec.spdy.SpdyRstStreamFrame r8 = (io.netty.handler.codec.spdy.SpdyRstStreamFrame) r8
            int r7 = r8.streamId()
            r6.removeMessage(r7)
        L_0x0233:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdyHttpDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.handler.codec.spdy.a, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public FullHttpMessage getMessage(int i10) {
        return this.messageMap.get(Integer.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    public FullHttpMessage putMessage(int i10, FullHttpMessage fullHttpMessage) {
        return this.messageMap.put(Integer.valueOf(i10), fullHttpMessage);
    }

    /* access modifiers changed from: protected */
    public FullHttpMessage removeMessage(int i10) {
        return this.messageMap.remove(Integer.valueOf(i10));
    }
}
