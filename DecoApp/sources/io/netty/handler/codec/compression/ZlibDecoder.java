package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.internal.ObjectUtil;

public abstract class ZlibDecoder extends ByteToMessageDecoder {
    protected final int maxAllocation;

    public ZlibDecoder() {
        this(0);
    }

    public ZlibDecoder(int i10) {
        this.maxAllocation = ObjectUtil.checkPositiveOrZero(i10, "maxAllocation");
    }

    /* access modifiers changed from: protected */
    public void decompressionBufferExhausted(ByteBuf byteBuf) {
    }

    public abstract boolean isClosed();

    /* access modifiers changed from: protected */
    public ByteBuf prepareDecompressBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i10) {
        if (byteBuf == null) {
            int i11 = this.maxAllocation;
            ByteBufAllocator alloc = channelHandlerContext.alloc();
            return i11 == 0 ? alloc.heapBuffer(i10) : alloc.heapBuffer(Math.min(i10, this.maxAllocation), this.maxAllocation);
        } else if (byteBuf.ensureWritable(i10, true) != 1) {
            return byteBuf;
        } else {
            decompressionBufferExhausted(byteBuf.duplicate());
            byteBuf.skipBytes(byteBuf.readableBytes());
            throw new DecompressionException("Decompression buffer has reached maximum size: " + byteBuf.maxCapacity());
        }
    }
}
