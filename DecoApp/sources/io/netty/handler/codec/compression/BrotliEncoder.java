package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.BrotliEncoderChannel;
import com.aayushatharva.brotli4j.encoder.Encoder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.AttributeKey;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;

@ChannelHandler.Sharable
public final class BrotliEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final AttributeKey<Writer> ATTR = AttributeKey.valueOf("BrotliEncoderWriter");
    private final boolean isSharable;
    private final Encoder.Parameters parameters;
    private Writer writer;

    private static final class Writer implements WritableByteChannel {
        private final BrotliEncoderChannel brotliEncoderChannel;
        private final ChannelHandlerContext ctx;
        private boolean isClosed;
        /* access modifiers changed from: private */
        public ByteBuf writableBuffer;

        private Writer(Encoder.Parameters parameters, ChannelHandlerContext channelHandlerContext) throws IOException {
            this.brotliEncoderChannel = new BrotliEncoderChannel(this, parameters);
            this.ctx = channelHandlerContext;
        }

        private void allocate(boolean z10) {
            this.writableBuffer = z10 ? this.ctx.alloc().ioBuffer() : this.ctx.alloc().buffer();
        }

        /* access modifiers changed from: private */
        public void encode(ByteBuf byteBuf, boolean z10) throws Exception {
            try {
                allocate(z10);
                ByteBuffer safeReadableNioBuffer = CompressionUtil.safeReadableNioBuffer(byteBuf);
                int position = safeReadableNioBuffer.position();
                this.brotliEncoderChannel.write(safeReadableNioBuffer);
                byteBuf.skipBytes(safeReadableNioBuffer.position() - position);
                this.brotliEncoderChannel.flush();
            } catch (Exception e10) {
                ReferenceCountUtil.release(byteBuf);
                throw e10;
            }
        }

        public void close() {
            final ChannelPromise newPromise = this.ctx.newPromise();
            this.ctx.executor().execute(new Runnable() {
                public void run() {
                    try {
                        Writer.this.finish(newPromise);
                    } catch (IOException e10) {
                        newPromise.setFailure(new IllegalStateException("Failed to finish encoding", e10));
                    }
                }
            });
        }

        public void finish(ChannelPromise channelPromise) throws IOException {
            if (!this.isClosed) {
                allocate(true);
                try {
                    this.brotliEncoderChannel.close();
                    this.isClosed = true;
                    this.ctx.writeAndFlush(this.writableBuffer, channelPromise);
                } catch (Exception e10) {
                    channelPromise.setFailure(e10);
                    ReferenceCountUtil.release(this.writableBuffer);
                }
            }
        }

        public boolean isOpen() {
            return !this.isClosed;
        }

        public int write(ByteBuffer byteBuffer) throws IOException {
            if (isOpen()) {
                return this.writableBuffer.writeBytes(byteBuffer).readableBytes();
            }
            throw new ClosedChannelException();
        }
    }

    public BrotliEncoder() {
        this(BrotliOptions.DEFAULT);
    }

    public BrotliEncoder(Encoder.Parameters parameters2) {
        this(parameters2, true);
    }

    public BrotliEncoder(Encoder.Parameters parameters2, boolean z10) {
        this.parameters = (Encoder.Parameters) ObjectUtil.checkNotNull(parameters2, "Parameters");
        this.isSharable = z10;
    }

    public BrotliEncoder(BrotliOptions brotliOptions) {
        this(brotliOptions.parameters());
    }

    private ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws IOException {
        Writer andSet = this.isSharable ? channelHandlerContext.channel().attr(ATTR).getAndSet(null) : this.writer;
        if (andSet != null) {
            andSet.close();
            this.writer = null;
        }
        return channelPromise;
    }

    /* access modifiers changed from: protected */
    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z10) throws Exception {
        if (!byteBuf.isReadable()) {
            return Unpooled.EMPTY_BUFFER;
        }
        Writer writer2 = this.isSharable ? channelHandlerContext.channel().attr(ATTR).get() : this.writer;
        if (writer2 == null) {
            return Unpooled.EMPTY_BUFFER;
        }
        writer2.encode(byteBuf, z10);
        return writer2.writableBuffer;
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        EncoderUtil.closeAfterFinishEncode(channelHandlerContext, finishEncode(channelHandlerContext, channelHandlerContext.newPromise()), channelPromise);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
    }

    public void finish(ChannelHandlerContext channelHandlerContext) throws IOException {
        finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        Writer writer2 = new Writer(this.parameters, channelHandlerContext);
        if (this.isSharable) {
            channelHandlerContext.channel().attr(ATTR).set(writer2);
        } else {
            this.writer = writer2;
        }
        super.handlerAdded(channelHandlerContext);
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        finish(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    public boolean isSharable() {
        return this.isSharable;
    }
}
