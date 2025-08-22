package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2FrameReader;
import io.netty.handler.codec.http2.Http2HeadersDecoder;
import io.netty.util.internal.PlatformDependent;
import org.xbill.DNS.TTL;

public class DefaultHttp2FrameReader implements Http2FrameReader, Http2FrameSizePolicy, Http2FrameReader.Configuration {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Http2Flags flags;
    private byte frameType;
    /* access modifiers changed from: private */
    public HeadersContinuation headersContinuation;
    /* access modifiers changed from: private */
    public final Http2HeadersDecoder headersDecoder;
    private int maxFrameSize;
    private int payloadLength;
    private boolean readError;
    private boolean readingHeaders;
    /* access modifiers changed from: private */
    public int streamId;

    protected class HeadersBlockBuilder {
        private ByteBuf headerBlock;

        protected HeadersBlockBuilder() {
        }

        private void headerSizeExceeded() throws Http2Exception {
            close();
            Http2CodecUtil.headerListSizeExceeded(DefaultHttp2FrameReader.this.headersDecoder.configuration().maxHeaderListSizeGoAway());
        }

        /* access modifiers changed from: package-private */
        public final void addFragment(ByteBuf byteBuf, int i10, ByteBufAllocator byteBufAllocator, boolean z10) throws Http2Exception {
            if (this.headerBlock == null) {
                if (((long) i10) > DefaultHttp2FrameReader.this.headersDecoder.configuration().maxHeaderListSizeGoAway()) {
                    headerSizeExceeded();
                }
                this.headerBlock = z10 ? byteBuf.readRetainedSlice(i10) : byteBufAllocator.buffer(i10).writeBytes(byteBuf, i10);
                return;
            }
            if (DefaultHttp2FrameReader.this.headersDecoder.configuration().maxHeaderListSizeGoAway() - ((long) i10) < ((long) this.headerBlock.readableBytes())) {
                headerSizeExceeded();
            }
            if (this.headerBlock.isWritable(i10)) {
                this.headerBlock.writeBytes(byteBuf, i10);
                return;
            }
            ByteBuf buffer = byteBufAllocator.buffer(this.headerBlock.readableBytes() + i10);
            buffer.writeBytes(this.headerBlock).writeBytes(byteBuf, i10);
            this.headerBlock.release();
            this.headerBlock = buffer;
        }

        /* access modifiers changed from: package-private */
        public void close() {
            ByteBuf byteBuf = this.headerBlock;
            if (byteBuf != null) {
                byteBuf.release();
                this.headerBlock = null;
            }
            HeadersContinuation unused = DefaultHttp2FrameReader.this.headersContinuation = null;
        }

        /* access modifiers changed from: package-private */
        public Http2Headers headers() throws Http2Exception {
            try {
                return DefaultHttp2FrameReader.this.headersDecoder.decodeHeaders(DefaultHttp2FrameReader.this.streamId, this.headerBlock);
            } finally {
                close();
            }
        }
    }

    private abstract class HeadersContinuation {
        private final HeadersBlockBuilder builder;

        private HeadersContinuation() {
            this.builder = new HeadersBlockBuilder();
        }

        /* access modifiers changed from: package-private */
        public final void close() {
            this.builder.close();
        }

        /* access modifiers changed from: package-private */
        public abstract int getStreamId();

        /* access modifiers changed from: package-private */
        public final HeadersBlockBuilder headersBlockBuilder() {
            return this.builder;
        }

        /* access modifiers changed from: package-private */
        public abstract void processFragment(boolean z10, ByteBuf byteBuf, int i10, Http2FrameListener http2FrameListener) throws Http2Exception;
    }

    public DefaultHttp2FrameReader() {
        this(true);
    }

    public DefaultHttp2FrameReader(Http2HeadersDecoder http2HeadersDecoder) {
        this.readingHeaders = true;
        this.headersDecoder = http2HeadersDecoder;
        this.maxFrameSize = 16384;
    }

    public DefaultHttp2FrameReader(boolean z10) {
        this((Http2HeadersDecoder) new DefaultHttp2HeadersDecoder(z10));
    }

    private void closeHeadersContinuation() {
        HeadersContinuation headersContinuation2 = this.headersContinuation;
        if (headersContinuation2 != null) {
            headersContinuation2.close();
            this.headersContinuation = null;
        }
    }

    private static int lengthWithoutTrailingPadding(int i10, int i11) {
        return i11 == 0 ? i10 : i10 - (i11 - 1);
    }

    private boolean preProcessFrame(ByteBuf byteBuf) throws Http2Exception {
        if (byteBuf.readableBytes() < 9) {
            return false;
        }
        int readUnsignedMedium = byteBuf.readUnsignedMedium();
        this.payloadLength = readUnsignedMedium;
        if (readUnsignedMedium <= this.maxFrameSize) {
            this.frameType = byteBuf.readByte();
            this.flags = new Http2Flags(byteBuf.readUnsignedByte());
            this.streamId = Http2CodecUtil.readUnsignedInt(byteBuf);
            this.readingHeaders = false;
            return true;
        }
        throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length: %d exceeds maximum: %d", Integer.valueOf(readUnsignedMedium), Integer.valueOf(this.maxFrameSize));
    }

    private void processPayloadState(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        switch (this.frameType) {
            case 0:
                readDataFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 1:
                readHeadersFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 2:
                readPriorityFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 3:
                readRstStreamFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 4:
                readSettingsFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 5:
                readPushPromiseFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 6:
                readPingFrame(channelHandlerContext, byteBuf.readLong(), http2FrameListener);
                return;
            case 7:
                readGoAwayFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 8:
                readWindowUpdateFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
            case 9:
                readContinuationFrame(byteBuf, http2FrameListener);
                return;
            default:
                readUnknownFrame(channelHandlerContext, byteBuf, http2FrameListener);
                return;
        }
    }

    private void readContinuationFrame(ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        this.headersContinuation.processFragment(this.flags.endOfHeaders(), byteBuf, this.payloadLength, http2FrameListener);
        resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
    }

    private void readDataFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        int readPadding = readPadding(byteBuf);
        verifyPadding(readPadding);
        byteBuf.writerIndex(byteBuf.readerIndex() + lengthWithoutTrailingPadding(byteBuf.readableBytes(), readPadding));
        http2FrameListener.onDataRead(channelHandlerContext, this.streamId, byteBuf, readPadding, this.flags.endOfStream());
    }

    private void readGoAwayFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        http2FrameListener.onGoAwayRead(channelHandlerContext, Http2CodecUtil.readUnsignedInt(byteBuf), byteBuf.readUnsignedInt(), byteBuf);
    }

    private void readHeadersFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        final int i10 = this.streamId;
        final Http2Flags http2Flags = this.flags;
        final int readPadding = readPadding(byteBuf);
        verifyPadding(readPadding);
        if (this.flags.priorityPresent()) {
            long readUnsignedInt = byteBuf.readUnsignedInt();
            final boolean z10 = (2147483648L & readUnsignedInt) != 0;
            int i11 = (int) (readUnsignedInt & TTL.MAX_VALUE);
            int i12 = this.streamId;
            if (i11 != i12) {
                final short readUnsignedByte = (short) (byteBuf.readUnsignedByte() + 1);
                int lengthWithoutTrailingPadding = lengthWithoutTrailingPadding(byteBuf.readableBytes(), readPadding);
                final ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
                final int i13 = i11;
                AnonymousClass1 r02 = new HeadersContinuation() {
                    public int getStreamId() {
                        return i10;
                    }

                    public void processFragment(boolean z10, ByteBuf byteBuf, int i10, Http2FrameListener http2FrameListener) throws Http2Exception {
                        HeadersBlockBuilder headersBlockBuilder = headersBlockBuilder();
                        headersBlockBuilder.addFragment(byteBuf, i10, channelHandlerContext2.alloc(), z10);
                        if (z10) {
                            http2FrameListener.onHeadersRead(channelHandlerContext2, i10, headersBlockBuilder.headers(), i13, readUnsignedByte, z10, readPadding, http2Flags.endOfStream());
                        }
                    }
                };
                this.headersContinuation = r02;
                r02.processFragment(this.flags.endOfHeaders(), byteBuf, lengthWithoutTrailingPadding, http2FrameListener);
            } else {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HEADERS frame for stream %d cannot depend on itself.", Integer.valueOf(i12));
            }
        } else {
            final ChannelHandlerContext channelHandlerContext3 = channelHandlerContext;
            final int i14 = readPadding;
            final Http2Flags http2Flags2 = http2Flags;
            this.headersContinuation = new HeadersContinuation() {
                public int getStreamId() {
                    return i10;
                }

                public void processFragment(boolean z10, ByteBuf byteBuf, int i10, Http2FrameListener http2FrameListener) throws Http2Exception {
                    HeadersBlockBuilder headersBlockBuilder = headersBlockBuilder();
                    headersBlockBuilder.addFragment(byteBuf, i10, channelHandlerContext3.alloc(), z10);
                    if (z10) {
                        http2FrameListener.onHeadersRead(channelHandlerContext3, i10, headersBlockBuilder.headers(), i14, http2Flags2.endOfStream());
                    }
                }
            };
            this.headersContinuation.processFragment(this.flags.endOfHeaders(), byteBuf, lengthWithoutTrailingPadding(byteBuf.readableBytes(), readPadding), http2FrameListener);
        }
        resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
    }

    private int readPadding(ByteBuf byteBuf) {
        if (!this.flags.paddingPresent()) {
            return 0;
        }
        return byteBuf.readUnsignedByte() + 1;
    }

    private void readPingFrame(ChannelHandlerContext channelHandlerContext, long j10, Http2FrameListener http2FrameListener) throws Http2Exception {
        if (this.flags.ack()) {
            http2FrameListener.onPingAckRead(channelHandlerContext, j10);
        } else {
            http2FrameListener.onPingRead(channelHandlerContext, j10);
        }
    }

    private void readPriorityFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        long readUnsignedInt = byteBuf.readUnsignedInt();
        boolean z10 = (2147483648L & readUnsignedInt) != 0;
        int i10 = (int) (readUnsignedInt & TTL.MAX_VALUE);
        int i11 = this.streamId;
        if (i10 != i11) {
            http2FrameListener.onPriorityRead(channelHandlerContext, this.streamId, i10, (short) (byteBuf.readUnsignedByte() + 1), z10);
            return;
        }
        throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "A stream cannot depend on itself.", new Object[0]);
    }

    private void readPushPromiseFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        final int i10 = this.streamId;
        int readPadding = readPadding(byteBuf);
        verifyPadding(readPadding);
        final int readUnsignedInt = Http2CodecUtil.readUnsignedInt(byteBuf);
        final ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
        final int i11 = readPadding;
        this.headersContinuation = new HeadersContinuation() {
            public int getStreamId() {
                return i10;
            }

            public void processFragment(boolean z10, ByteBuf byteBuf, int i10, Http2FrameListener http2FrameListener) throws Http2Exception {
                headersBlockBuilder().addFragment(byteBuf, i10, channelHandlerContext2.alloc(), z10);
                if (z10) {
                    http2FrameListener.onPushPromiseRead(channelHandlerContext2, i10, readUnsignedInt, headersBlockBuilder().headers(), i11);
                }
            }
        };
        this.headersContinuation.processFragment(this.flags.endOfHeaders(), byteBuf, lengthWithoutTrailingPadding(byteBuf.readableBytes(), readPadding), http2FrameListener);
        resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
    }

    private void readRstStreamFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        http2FrameListener.onRstStreamRead(channelHandlerContext, this.streamId, byteBuf.readUnsignedInt());
    }

    private void readSettingsFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        if (this.flags.ack()) {
            http2FrameListener.onSettingsAckRead(channelHandlerContext);
            return;
        }
        int i10 = this.payloadLength / 6;
        Http2Settings http2Settings = new Http2Settings();
        int i11 = 0;
        while (i11 < i10) {
            char readUnsignedShort = (char) byteBuf.readUnsignedShort();
            try {
                http2Settings.put(readUnsignedShort, Long.valueOf(byteBuf.readUnsignedInt()));
                i11++;
            } catch (IllegalArgumentException e10) {
                if (readUnsignedShort == 4) {
                    throw Http2Exception.connectionError(Http2Error.FLOW_CONTROL_ERROR, e10, "Failed setting initial window size: %s", e10.getMessage());
                }
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, e10, "Protocol error: %s", e10.getMessage());
            }
        }
        http2FrameListener.onSettingsRead(channelHandlerContext, http2Settings);
    }

    private void readUnknownFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        http2FrameListener.onUnknownFrame(channelHandlerContext, this.frameType, this.streamId, this.flags, byteBuf);
    }

    private void readWindowUpdateFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        int readUnsignedInt = Http2CodecUtil.readUnsignedInt(byteBuf);
        if (readUnsignedInt == 0) {
            int i10 = this.streamId;
            if (i10 == 0) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received WINDOW_UPDATE with delta 0 for connection stream", new Object[0]);
            }
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Received WINDOW_UPDATE with delta 0 for stream: %d", Integer.valueOf(i10));
        }
        http2FrameListener.onWindowUpdateRead(channelHandlerContext, this.streamId, readUnsignedInt);
    }

    private void resetHeadersContinuationIfEnd(boolean z10) {
        if (z10) {
            closeHeadersContinuation();
        }
    }

    private void verifyAssociatedWithAStream() throws Http2Exception {
        if (this.streamId == 0) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Frame of type %s must be associated with a stream.", Byte.valueOf(this.frameType));
        }
    }

    private void verifyContinuationFrame() throws Http2Exception {
        verifyAssociatedWithAStream();
        HeadersContinuation headersContinuation2 = this.headersContinuation;
        if (headersContinuation2 == null) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received %s frame but not currently processing headers.", Byte.valueOf(this.frameType));
        } else if (this.streamId != headersContinuation2.getStreamId()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Continuation stream ID does not match pending headers. Expected %d, but received %d.", Integer.valueOf(this.headersContinuation.getStreamId()), Integer.valueOf(this.streamId));
        }
    }

    private void verifyDataFrame() throws Http2Exception {
        verifyAssociatedWithAStream();
        verifyNotProcessingHeaders();
        if (this.payloadLength < this.flags.getPaddingPresenceFieldLength()) {
            throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small.", Integer.valueOf(this.payloadLength));
        }
    }

    private void verifyFrameState() throws Http2Exception {
        switch (this.frameType) {
            case 0:
                verifyDataFrame();
                return;
            case 1:
                verifyHeadersFrame();
                return;
            case 2:
                verifyPriorityFrame();
                return;
            case 3:
                verifyRstStreamFrame();
                return;
            case 4:
                verifySettingsFrame();
                return;
            case 5:
                verifyPushPromiseFrame();
                return;
            case 6:
                verifyPingFrame();
                return;
            case 7:
                verifyGoAwayFrame();
                return;
            case 8:
                verifyWindowUpdateFrame();
                return;
            case 9:
                verifyContinuationFrame();
                return;
            default:
                verifyUnknownFrame();
                return;
        }
    }

    private void verifyGoAwayFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
        if (this.streamId == 0) {
            int i10 = this.payloadLength;
            if (i10 < 8) {
                throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small.", Integer.valueOf(i10));
            }
            return;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.", new Object[0]);
    }

    private void verifyHeadersFrame() throws Http2Exception {
        verifyAssociatedWithAStream();
        verifyNotProcessingHeaders();
        int paddingPresenceFieldLength = this.flags.getPaddingPresenceFieldLength() + this.flags.getNumPriorityBytes();
        int i10 = this.payloadLength;
        if (i10 < paddingPresenceFieldLength) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small for HEADERS frame with stream %d.", Integer.valueOf(i10), Integer.valueOf(this.streamId));
        }
    }

    private void verifyNotProcessingHeaders() throws Http2Exception {
        if (this.headersContinuation != null) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received frame of type %s while processing headers on stream %d.", Byte.valueOf(this.frameType), Integer.valueOf(this.headersContinuation.getStreamId()));
        }
    }

    private void verifyPadding(int i10) throws Http2Exception {
        if (lengthWithoutTrailingPadding(this.payloadLength, i10) < 0) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Frame payload too small for padding.", new Object[0]);
        }
    }

    private void verifyPingFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
        if (this.streamId == 0) {
            int i10 = this.payloadLength;
            if (i10 != 8) {
                throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d incorrect size for ping.", Integer.valueOf(i10));
            }
            return;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.", new Object[0]);
    }

    private void verifyPriorityFrame() throws Http2Exception {
        verifyAssociatedWithAStream();
        verifyNotProcessingHeaders();
        int i10 = this.payloadLength;
        if (i10 != 5) {
            throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", Integer.valueOf(i10));
        }
    }

    private void verifyPushPromiseFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
        int paddingPresenceFieldLength = this.flags.getPaddingPresenceFieldLength() + 4;
        int i10 = this.payloadLength;
        if (i10 < paddingPresenceFieldLength) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small for PUSH_PROMISE frame with stream id %d.", Integer.valueOf(i10), Integer.valueOf(this.streamId));
        }
    }

    private void verifyRstStreamFrame() throws Http2Exception {
        verifyAssociatedWithAStream();
        verifyNotProcessingHeaders();
        int i10 = this.payloadLength;
        if (i10 != 4) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", Integer.valueOf(i10));
        }
    }

    private void verifySettingsFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
        if (this.streamId != 0) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.", new Object[0]);
        } else if (!this.flags.ack() || this.payloadLength <= 0) {
            int i10 = this.payloadLength;
            if (i10 % 6 > 0) {
                throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d invalid.", Integer.valueOf(i10));
            }
        } else {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Ack settings frame must have an empty payload.", new Object[0]);
        }
    }

    private static void verifyStreamOrConnectionId(int i10, String str) throws Http2Exception {
        if (i10 < 0) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "%s must be >= 0", str);
        }
    }

    private void verifyUnknownFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
    }

    private void verifyWindowUpdateFrame() throws Http2Exception {
        verifyNotProcessingHeaders();
        verifyStreamOrConnectionId(this.streamId, "Stream ID");
        int i10 = this.payloadLength;
        if (i10 != 4) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", Integer.valueOf(i10));
        }
    }

    public void close() {
        closeHeadersContinuation();
    }

    public Http2FrameReader.Configuration configuration() {
        return this;
    }

    public Http2FrameSizePolicy frameSizePolicy() {
        return this;
    }

    public Http2HeadersDecoder.Configuration headersConfiguration() {
        return this.headersDecoder.configuration();
    }

    public int maxFrameSize() {
        return this.maxFrameSize;
    }

    public void maxFrameSize(int i10) throws Http2Exception {
        if (Http2CodecUtil.isMaxFrameSizeValid(i10)) {
            this.maxFrameSize = i10;
            return;
        }
        throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", Integer.valueOf(i10));
    }

    public void readFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, Http2FrameListener http2FrameListener) throws Http2Exception {
        int i10;
        if (this.readError) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        do {
            try {
                if ((!this.readingHeaders || preProcessFrame(byteBuf)) && byteBuf.readableBytes() >= (i10 = this.payloadLength)) {
                    ByteBuf readSlice = byteBuf.readSlice(i10);
                    this.readingHeaders = true;
                    verifyFrameState();
                    processPayloadState(channelHandlerContext, readSlice, http2FrameListener);
                } else {
                    return;
                }
            } catch (Http2Exception e10) {
                this.readError = !Http2Exception.isStreamError(e10);
                throw e10;
            } catch (RuntimeException e11) {
                this.readError = true;
                throw e11;
            } catch (Throwable th2) {
                this.readError = true;
                PlatformDependent.throwException(th2);
                return;
            }
        } while (byteBuf.isReadable());
    }
}
