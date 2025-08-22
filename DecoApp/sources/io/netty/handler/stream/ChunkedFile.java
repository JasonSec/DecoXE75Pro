package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class ChunkedFile implements ChunkedInput<ByteBuf> {
    private final int chunkSize;
    private final long endOffset;
    private final RandomAccessFile file;
    private long offset;
    private final long startOffset;

    public ChunkedFile(File file2) throws IOException {
        this(file2, 8192);
    }

    public ChunkedFile(File file2, int i10) throws IOException {
        this(new RandomAccessFile(file2, "r"), i10);
    }

    public ChunkedFile(RandomAccessFile randomAccessFile) throws IOException {
        this(randomAccessFile, 8192);
    }

    public ChunkedFile(RandomAccessFile randomAccessFile, int i10) throws IOException {
        this(randomAccessFile, 0, randomAccessFile.length(), i10);
    }

    public ChunkedFile(RandomAccessFile randomAccessFile, long j10, long j11, int i10) throws IOException {
        ObjectUtil.checkNotNull(randomAccessFile, "file");
        ObjectUtil.checkPositiveOrZero(j10, "offset");
        ObjectUtil.checkPositiveOrZero(j11, "length");
        ObjectUtil.checkPositive(i10, "chunkSize");
        this.file = randomAccessFile;
        this.startOffset = j10;
        this.offset = j10;
        this.endOffset = j11 + j10;
        this.chunkSize = i10;
        randomAccessFile.seek(j10);
    }

    public void close() throws Exception {
        this.file.close();
    }

    public long currentOffset() {
        return this.offset;
    }

    public long endOffset() {
        return this.endOffset;
    }

    public boolean isEndOfInput() throws Exception {
        return this.offset >= this.endOffset || !this.file.getChannel().isOpen();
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
        ByteBuf heapBuffer = byteBufAllocator.heapBuffer(min);
        try {
            this.file.readFully(heapBuffer.array(), heapBuffer.arrayOffset(), min);
            heapBuffer.writerIndex(min);
            this.offset = j10 + ((long) min);
            return heapBuffer;
        } catch (Throwable th2) {
            heapBuffer.release();
            throw th2;
        }
    }

    @Deprecated
    public ByteBuf readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    public long startOffset() {
        return this.startOffset;
    }
}
