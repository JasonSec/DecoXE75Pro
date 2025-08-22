package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;

public class ChunkedNioFile implements ChunkedInput<ByteBuf> {
    private final int chunkSize;
    private final long endOffset;

    /* renamed from: in  reason: collision with root package name */
    private final FileChannel f87908in;
    private long offset;
    private final long startOffset;

    public ChunkedNioFile(File file) throws IOException {
        this(new RandomAccessFile(file, "r").getChannel());
    }

    public ChunkedNioFile(File file, int i10) throws IOException {
        this(new RandomAccessFile(file, "r").getChannel(), i10);
    }

    public ChunkedNioFile(FileChannel fileChannel) throws IOException {
        this(fileChannel, 8192);
    }

    public ChunkedNioFile(FileChannel fileChannel, int i10) throws IOException {
        this(fileChannel, 0, fileChannel.size(), i10);
    }

    public ChunkedNioFile(FileChannel fileChannel, long j10, long j11, int i10) throws IOException {
        ObjectUtil.checkNotNull(fileChannel, "in");
        ObjectUtil.checkPositiveOrZero(j10, "offset");
        ObjectUtil.checkPositiveOrZero(j11, "length");
        ObjectUtil.checkPositive(i10, "chunkSize");
        if (fileChannel.isOpen()) {
            this.f87908in = fileChannel;
            this.chunkSize = i10;
            this.startOffset = j10;
            this.offset = j10;
            this.endOffset = j10 + j11;
            return;
        }
        throw new ClosedChannelException();
    }

    public void close() throws Exception {
        this.f87908in.close();
    }

    public long currentOffset() {
        return this.offset;
    }

    public long endOffset() {
        return this.endOffset;
    }

    public boolean isEndOfInput() throws Exception {
        return this.offset >= this.endOffset || !this.f87908in.isOpen();
    }

    public long length() {
        return this.endOffset - this.startOffset;
    }

    public long progress() {
        return this.offset - this.startOffset;
    }

    public ByteBuf readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        long j10 = this.offset;
        long j11 = this.endOffset;
        if (j10 >= j11) {
            return null;
        }
        int min = (int) Math.min((long) this.chunkSize, j11 - j10);
        ByteBuf buffer = byteBufAllocator.buffer(min);
        int i10 = 0;
        while (true) {
            try {
                int writeBytes = buffer.writeBytes(this.f87908in, ((long) i10) + j10, min - i10);
                if (writeBytes >= 0) {
                    i10 += writeBytes;
                    if (i10 == min) {
                        break;
                    }
                } else {
                    break;
                }
            } catch (Throwable th2) {
                buffer.release();
                throw th2;
            }
        }
        this.offset += (long) i10;
        return buffer;
    }

    @Deprecated
    public ByteBuf readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    public long startOffset() {
        return this.startOffset;
    }
}
