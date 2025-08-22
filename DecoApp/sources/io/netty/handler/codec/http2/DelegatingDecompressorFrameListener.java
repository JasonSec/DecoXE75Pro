package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.Brotli;
import io.netty.handler.codec.compression.BrotliDecoder;
import io.netty.handler.codec.compression.SnappyFrameDecoder;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.compression.Zstd;
import io.netty.handler.codec.compression.ZstdDecoder;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http2.Http2Connection;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;

public class DelegatingDecompressorFrameListener extends Http2FrameListenerDecorator {
    private final Http2Connection connection;
    private boolean flowControllerInitialized;
    private final Http2Connection.a propertyKey;
    private final boolean strict;

    private final class ConsumedBytesConverter implements Http2LocalFlowController {
        private final Http2LocalFlowController flowController;

        ConsumedBytesConverter(Http2LocalFlowController http2LocalFlowController) {
            this.flowController = (Http2LocalFlowController) ObjectUtil.checkNotNull(http2LocalFlowController, "flowController");
        }

        public void channelHandlerContext(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
            this.flowController.channelHandlerContext(channelHandlerContext);
        }

        public boolean consumeBytes(Http2Stream http2Stream, int i10) throws Http2Exception {
            Http2Decompressor decompressor = DelegatingDecompressorFrameListener.this.decompressor(http2Stream);
            if (decompressor != null) {
                i10 = decompressor.consumeBytes(http2Stream.id(), i10);
            }
            try {
                return this.flowController.consumeBytes(http2Stream, i10);
            } catch (Http2Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                throw Http2Exception.streamError(http2Stream.id(), Http2Error.INTERNAL_ERROR, th2, "Error while returning bytes to flow control window", new Object[0]);
            }
        }

        public Http2LocalFlowController frameWriter(Http2FrameWriter http2FrameWriter) {
            return this.flowController.frameWriter(http2FrameWriter);
        }

        public void incrementWindowSize(Http2Stream http2Stream, int i10) throws Http2Exception {
            this.flowController.incrementWindowSize(http2Stream, i10);
        }

        public int initialWindowSize() {
            return this.flowController.initialWindowSize();
        }

        public int initialWindowSize(Http2Stream http2Stream) {
            return this.flowController.initialWindowSize(http2Stream);
        }

        public void initialWindowSize(int i10) throws Http2Exception {
            this.flowController.initialWindowSize(i10);
        }

        public void receiveFlowControlledFrame(Http2Stream http2Stream, ByteBuf byteBuf, int i10, boolean z10) throws Http2Exception {
            this.flowController.receiveFlowControlledFrame(http2Stream, byteBuf, i10, z10);
        }

        public int unconsumedBytes(Http2Stream http2Stream) {
            return this.flowController.unconsumedBytes(http2Stream);
        }

        public int windowSize(Http2Stream http2Stream) {
            return this.flowController.windowSize(http2Stream);
        }
    }

    private static final class Http2Decompressor {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int compressed;
        private int decompressed;
        private final EmbeddedChannel decompressor;

        Http2Decompressor(EmbeddedChannel embeddedChannel) {
            this.decompressor = embeddedChannel;
        }

        /* access modifiers changed from: package-private */
        public int consumeBytes(int i10, int i11) throws Http2Exception {
            ObjectUtil.checkPositiveOrZero(i11, "decompressedBytes");
            int i12 = this.decompressed;
            if (i12 - i11 >= 0) {
                double d10 = ((double) i11) / ((double) i12);
                int i13 = this.compressed;
                int min = Math.min(i13, (int) Math.ceil(((double) i13) * d10));
                int i14 = this.compressed;
                if (i14 - min >= 0) {
                    this.decompressed -= i11;
                    this.compressed = i14 - min;
                    return min;
                }
                throw Http2Exception.streamError(i10, Http2Error.INTERNAL_ERROR, "overflow when converting decompressed bytes to compressed bytes for stream %d.decompressedBytes: %d decompressed: %d compressed: %d consumedCompressed: %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(this.decompressed), Integer.valueOf(this.compressed), Integer.valueOf(min));
            }
            throw Http2Exception.streamError(i10, Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d. decompressed: %d decompressedBytes: %d", Integer.valueOf(i10), Integer.valueOf(this.decompressed), Integer.valueOf(i11));
        }

        /* access modifiers changed from: package-private */
        public EmbeddedChannel decompressor() {
            return this.decompressor;
        }

        /* access modifiers changed from: package-private */
        public void incrementCompressedBytes(int i10) {
            this.compressed += i10;
        }

        /* access modifiers changed from: package-private */
        public void incrementDecompressedBytes(int i10) {
            this.decompressed += i10;
        }
    }

    public DelegatingDecompressorFrameListener(Http2Connection http2Connection, Http2FrameListener http2FrameListener) {
        this(http2Connection, http2FrameListener, true);
    }

    public DelegatingDecompressorFrameListener(Http2Connection http2Connection, Http2FrameListener http2FrameListener, boolean z10) {
        super(http2FrameListener);
        this.connection = http2Connection;
        this.strict = z10;
        this.propertyKey = http2Connection.newKey();
        http2Connection.addListener(new Http2ConnectionAdapter() {
            public void onStreamRemoved(Http2Stream http2Stream) {
                Http2Decompressor decompressor = DelegatingDecompressorFrameListener.this.decompressor(http2Stream);
                if (decompressor != null) {
                    DelegatingDecompressorFrameListener.cleanup(decompressor);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public static void cleanup(Http2Decompressor http2Decompressor) {
        http2Decompressor.decompressor().finishAndReleaseAll();
    }

    private void initDecompressor(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        Http2Stream stream = this.connection.stream(i10);
        if (stream != null) {
            Http2Decompressor decompressor = decompressor(stream);
            if (decompressor == null && !z10) {
                AsciiString asciiString = HttpHeaderNames.CONTENT_ENCODING;
                CharSequence charSequence = (CharSequence) http2Headers.get(asciiString);
                if (charSequence == null) {
                    charSequence = HttpHeaderValues.IDENTITY;
                }
                EmbeddedChannel newContentDecompressor = newContentDecompressor(channelHandlerContext, charSequence);
                if (newContentDecompressor != null) {
                    decompressor = new Http2Decompressor(newContentDecompressor);
                    stream.setProperty(this.propertyKey, decompressor);
                    CharSequence targetContentEncoding = getTargetContentEncoding(charSequence);
                    if (HttpHeaderValues.IDENTITY.contentEqualsIgnoreCase(targetContentEncoding)) {
                        http2Headers.remove(asciiString);
                    } else {
                        http2Headers.set(asciiString, targetContentEncoding);
                    }
                }
            }
            if (decompressor != null) {
                http2Headers.remove(HttpHeaderNames.CONTENT_LENGTH);
                if (!this.flowControllerInitialized) {
                    this.flowControllerInitialized = true;
                    this.connection.local().flowController(new ConsumedBytesConverter(this.connection.local().flowController()));
                }
            }
        }
    }

    private static ByteBuf nextReadableBuf(EmbeddedChannel embeddedChannel) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) embeddedChannel.readInbound();
            if (byteBuf == null) {
                return null;
            }
            if (byteBuf.isReadable()) {
                return byteBuf;
            }
            byteBuf.release();
        }
    }

    /* access modifiers changed from: package-private */
    public Http2Decompressor decompressor(Http2Stream http2Stream) {
        if (http2Stream == null) {
            return null;
        }
        return (Http2Decompressor) http2Stream.getProperty(this.propertyKey);
    }

    /* access modifiers changed from: protected */
    public CharSequence getTargetContentEncoding(CharSequence charSequence) throws Http2Exception {
        return HttpHeaderValues.IDENTITY;
    }

    /* access modifiers changed from: protected */
    public EmbeddedChannel newContentDecompressor(ChannelHandlerContext channelHandlerContext, CharSequence charSequence) throws Http2Exception {
        if (HttpHeaderValues.GZIP.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_GZIP.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), ZlibCodecFactory.newZlibDecoder(ZlibWrapper.GZIP));
        } else if (HttpHeaderValues.DEFLATE.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_DEFLATE.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), ZlibCodecFactory.newZlibDecoder(this.strict ? ZlibWrapper.ZLIB : ZlibWrapper.ZLIB_OR_NONE));
        } else if (Brotli.isAvailable() && HttpHeaderValues.BR.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new BrotliDecoder());
        } else if (HttpHeaderValues.SNAPPY.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new SnappyFrameDecoder());
        } else if (!Zstd.isAvailable() || !HttpHeaderValues.ZSTD.contentEqualsIgnoreCase(charSequence)) {
            return null;
        } else {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new ZstdDecoder());
        }
    }

    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i10, ByteBuf byteBuf, int i11, boolean z10) throws Http2Exception {
        int i12 = i11;
        Http2Stream stream = this.connection.stream(i10);
        Http2Decompressor decompressor = decompressor(stream);
        if (decompressor == null) {
            return this.listener.onDataRead(channelHandlerContext, i10, byteBuf, i11, z10);
        }
        EmbeddedChannel decompressor2 = decompressor.decompressor();
        int readableBytes = byteBuf.readableBytes() + i12;
        decompressor.incrementCompressedBytes(readableBytes);
        try {
            decompressor2.writeInbound(byteBuf.retain());
            ByteBuf nextReadableBuf = nextReadableBuf(decompressor2);
            if (nextReadableBuf == null && z10 && decompressor2.finish()) {
                nextReadableBuf = nextReadableBuf(decompressor2);
            }
            if (nextReadableBuf == null) {
                if (z10) {
                    this.listener.onDataRead(channelHandlerContext, i10, Unpooled.EMPTY_BUFFER, i11, true);
                }
                decompressor.incrementDecompressedBytes(readableBytes);
                return readableBytes;
            }
            try {
                Http2LocalFlowController flowController = this.connection.local().flowController();
                decompressor.incrementDecompressedBytes(i12);
                int i13 = i12;
                ByteBuf byteBuf2 = nextReadableBuf;
                while (true) {
                    try {
                        ByteBuf nextReadableBuf2 = nextReadableBuf(decompressor2);
                        boolean z11 = nextReadableBuf2 == null && z10;
                        if (z11 && decompressor2.finish()) {
                            nextReadableBuf2 = nextReadableBuf(decompressor2);
                            z11 = nextReadableBuf2 == null;
                        }
                        decompressor.incrementDecompressedBytes(byteBuf2.readableBytes());
                        flowController.consumeBytes(stream, this.listener.onDataRead(channelHandlerContext, i10, byteBuf2, i13, z11));
                        if (nextReadableBuf2 == null) {
                            byteBuf2.release();
                            return 0;
                        }
                        byteBuf2.release();
                        byteBuf2 = nextReadableBuf2;
                        i13 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        nextReadableBuf = byteBuf2;
                        nextReadableBuf.release();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                nextReadableBuf.release();
                throw th;
            }
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th4) {
            throw Http2Exception.streamError(stream.id(), Http2Error.INTERNAL_ERROR, th4, "Decompressor error detected while delegating data read on streamId %d", Integer.valueOf(stream.id()));
        }
    }

    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, short s10, boolean z10, int i12, boolean z11) throws Http2Exception {
        boolean z12 = z11;
        initDecompressor(channelHandlerContext, i10, http2Headers, z12);
        this.listener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z12);
    }

    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, boolean z10) throws Http2Exception {
        initDecompressor(channelHandlerContext, i10, http2Headers, z10);
        this.listener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, z10);
    }
}
