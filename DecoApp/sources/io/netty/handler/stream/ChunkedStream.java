package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.io.InputStream;
import java.io.PushbackInputStream;

public class ChunkedStream implements ChunkedInput<ByteBuf> {
    static final int DEFAULT_CHUNK_SIZE = 8192;
    private final int chunkSize;
    private boolean closed;

    /* renamed from: in  reason: collision with root package name */
    private final PushbackInputStream f87910in;
    private long offset;

    public ChunkedStream(InputStream inputStream) {
        this(inputStream, 8192);
    }

    public ChunkedStream(InputStream inputStream, int i10) {
        ObjectUtil.checkNotNull(inputStream, "in");
        ObjectUtil.checkPositive(i10, "chunkSize");
        if (inputStream instanceof PushbackInputStream) {
            this.f87910in = (PushbackInputStream) inputStream;
        } else {
            this.f87910in = new PushbackInputStream(inputStream);
        }
        this.chunkSize = i10;
    }

    public void close() throws Exception {
        this.closed = true;
        this.f87910in.close();
    }

    public boolean isEndOfInput() throws Exception {
        if (this.closed) {
            return true;
        }
        if (this.f87910in.available() > 0) {
            return false;
        }
        int read = this.f87910in.read();
        if (read < 0) {
            return true;
        }
        this.f87910in.unread(read);
        return false;
    }

    public long length() {
        return -1;
    }

    public long progress() {
        return this.offset;
    }

    public ByteBuf readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        if (isEndOfInput()) {
            return null;
        }
        int min = this.f87910in.available() <= 0 ? this.chunkSize : Math.min(this.chunkSize, this.f87910in.available());
        ByteBuf buffer = byteBufAllocator.buffer(min);
        try {
            int writeBytes = buffer.writeBytes((InputStream) this.f87910in, min);
            if (writeBytes < 0) {
                return null;
            }
            this.offset += (long) writeBytes;
            return buffer;
        } finally {
            buffer.release();
        }
    }

    @Deprecated
    public ByteBuf readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    public long transferredBytes() {
        return this.offset;
    }
}
