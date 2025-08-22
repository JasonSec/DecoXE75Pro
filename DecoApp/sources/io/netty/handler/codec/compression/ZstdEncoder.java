package io.netty.handler.codec.compression;

import com.github.luben.zstd.Zstd;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteBuffer;

public final class ZstdEncoder extends MessageToByteEncoder<ByteBuf> {
    private final int blockSize;
    private ByteBuf buffer;
    private final int compressionLevel;
    private final int maxEncodeSize;

    public ZstdEncoder() {
        this(ZstdConstants.DEFAULT_COMPRESSION_LEVEL, 65536, ZstdConstants.MAX_BLOCK_SIZE);
    }

    public ZstdEncoder(int i10) {
        this(i10, 65536, ZstdConstants.MAX_BLOCK_SIZE);
    }

    public ZstdEncoder(int i10, int i11) {
        this(ZstdConstants.DEFAULT_COMPRESSION_LEVEL, i10, i11);
    }

    public ZstdEncoder(int i10, int i11, int i12) {
        super(true);
        try {
            Zstd.ensureAvailability();
            this.compressionLevel = ObjectUtil.checkInRange(i10, ZstdConstants.MIN_COMPRESSION_LEVEL, ZstdConstants.MAX_COMPRESSION_LEVEL, "compressionLevel");
            this.blockSize = ObjectUtil.checkPositive(i11, "blockSize");
            this.maxEncodeSize = ObjectUtil.checkPositive(i12, "maxEncodeSize");
        } catch (Throwable th2) {
            throw new ExceptionInInitializerError(th2);
        }
    }

    private void flushBufferedData(ByteBuf byteBuf) {
        int readableBytes = this.buffer.readableBytes();
        if (readableBytes != 0) {
            byteBuf.ensureWritable((int) Zstd.compressBound((long) readableBytes));
            int writerIndex = byteBuf.writerIndex();
            try {
                ByteBuffer internalNioBuffer = byteBuf.internalNioBuffer(writerIndex, byteBuf.writableBytes());
                ByteBuf byteBuf2 = this.buffer;
                byteBuf.writerIndex(writerIndex + Zstd.compress(internalNioBuffer, byteBuf2.internalNioBuffer(byteBuf2.readerIndex(), readableBytes), this.compressionLevel));
                this.buffer.clear();
            } catch (Exception e10) {
                throw new CompressionException((Throwable) e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z10) {
        if (this.buffer != null) {
            int readableBytes = byteBuf.readableBytes() + this.buffer.readableBytes();
            if (readableBytes >= 0) {
                long j10 = 0;
                while (readableBytes > 0) {
                    int min = Math.min(this.blockSize, readableBytes);
                    readableBytes -= min;
                    j10 += Zstd.compressBound((long) min);
                }
                if (j10 <= ((long) this.maxEncodeSize) && 0 <= j10) {
                    return channelHandlerContext.alloc().directBuffer((int) j10);
                }
                throw new EncoderException("requested encode buffer size (" + j10 + " bytes) exceeds the maximum allowable size (" + this.maxEncodeSize + " bytes)");
            }
            throw new EncoderException("too much data to allocate a buffer for compression");
        }
        throw new IllegalStateException("not added to a pipeline,or has been removed,buffer is null");
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) {
        ByteBuf byteBuf3 = this.buffer;
        if (byteBuf3 != null) {
            while (true) {
                int readableBytes = byteBuf.readableBytes();
                if (readableBytes > 0) {
                    byteBuf.readBytes(byteBuf3, Math.min(readableBytes, byteBuf3.writableBytes()));
                    if (!byteBuf3.isWritable()) {
                        flushBufferedData(byteBuf2);
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("not added to a pipeline,or has been removed,buffer is null");
        }
    }

    public void flush(ChannelHandlerContext channelHandlerContext) {
        ByteBuf byteBuf = this.buffer;
        if (byteBuf != null && byteBuf.isReadable()) {
            ByteBuf allocateBuffer = allocateBuffer(channelHandlerContext, Unpooled.EMPTY_BUFFER, isPreferDirect());
            flushBufferedData(allocateBuffer);
            channelHandlerContext.write(allocateBuffer);
        }
        channelHandlerContext.flush();
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
        ByteBuf directBuffer = channelHandlerContext.alloc().directBuffer(this.blockSize);
        this.buffer = directBuffer;
        directBuffer.clear();
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerRemoved(channelHandlerContext);
        ByteBuf byteBuf = this.buffer;
        if (byteBuf != null) {
            byteBuf.release();
            this.buffer = null;
        }
    }
}
