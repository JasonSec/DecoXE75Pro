package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public abstract class SocketWritableByteChannel implements WritableByteChannel {

    /* renamed from: fd  reason: collision with root package name */
    protected final FileDescriptor f33218fd;

    protected SocketWritableByteChannel(FileDescriptor fileDescriptor) {
        this.f33218fd = (FileDescriptor) ObjectUtil.checkNotNull(fileDescriptor, "fd");
    }

    /* access modifiers changed from: protected */
    public abstract ByteBufAllocator alloc();

    public final void close() throws IOException {
        this.f33218fd.close();
    }

    public final boolean isOpen() {
        return this.f33218fd.isOpen();
    }

    public final int write(ByteBuffer byteBuffer) throws IOException {
        int i10;
        ByteBuf byteBuf;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            i10 = write(byteBuffer, position, byteBuffer.limit());
        } else {
            int i11 = limit - position;
            ReferenceCounted referenceCounted = null;
            if (i11 == 0) {
                try {
                    byteBuf = Unpooled.EMPTY_BUFFER;
                } catch (Throwable th2) {
                    if (referenceCounted != null) {
                        referenceCounted.release();
                    }
                    throw th2;
                }
            } else {
                ByteBufAllocator alloc = alloc();
                if (alloc.isDirectBufferPooled()) {
                    byteBuf = alloc.directBuffer(i11);
                } else {
                    byteBuf = ByteBufUtil.threadLocalDirectBuffer();
                    if (byteBuf == null) {
                        byteBuf = Unpooled.directBuffer(i11);
                    }
                }
            }
            byteBuf.writeBytes(byteBuffer.duplicate());
            ByteBuffer internalNioBuffer = byteBuf.internalNioBuffer(byteBuf.readerIndex(), i11);
            i10 = write(internalNioBuffer, internalNioBuffer.position(), internalNioBuffer.limit());
            byteBuf.release();
        }
        if (i10 > 0) {
            byteBuffer.position(position + i10);
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public int write(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        return this.f33218fd.write(byteBuffer, i10, i11);
    }
}
