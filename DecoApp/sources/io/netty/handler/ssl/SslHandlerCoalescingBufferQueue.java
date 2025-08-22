package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.AbstractCoalescingBufferQueue;
import io.netty.channel.Channel;
import io.netty.util.internal.PlatformDependent;

abstract class SslHandlerCoalescingBufferQueue extends AbstractCoalescingBufferQueue {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean wantsDirectBuffer;

    SslHandlerCoalescingBufferQueue(Channel channel, int i10, boolean z10) {
        super(channel, i10);
        this.wantsDirectBuffer = z10;
    }

    private static boolean attemptCopyToCumulation(ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        int readableBytes = byteBuf2.readableBytes();
        if (readableBytes == 0) {
            byteBuf2.release();
            return true;
        }
        int capacity = byteBuf.capacity();
        if (i10 - byteBuf.readableBytes() < readableBytes || ((!byteBuf.isWritable(readableBytes) || capacity < i10) && (capacity >= i10 || !ByteBufUtil.ensureWritableSuccess(byteBuf.ensureWritable(readableBytes, false))))) {
            return false;
        }
        byteBuf.writeBytes(byteBuf2);
        byteBuf2.release();
        return true;
    }

    /* access modifiers changed from: protected */
    public ByteBuf compose(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        return attemptCopyToCumulation(byteBuf, byteBuf2, wrapDataSize()) ? byteBuf : copyAndCompose(byteBufAllocator, byteBuf, byteBuf2);
    }

    /* access modifiers changed from: protected */
    public ByteBuf composeFirst(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, int i10) {
        ByteBuf directBuffer = this.wantsDirectBuffer ? byteBufAllocator.directBuffer(i10) : byteBufAllocator.heapBuffer(i10);
        try {
            directBuffer.writeBytes(byteBuf);
        } catch (Throwable th2) {
            directBuffer.release();
            PlatformDependent.throwException(th2);
        }
        byteBuf.release();
        return directBuffer;
    }

    /* access modifiers changed from: protected */
    public ByteBuf removeEmptyValue() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract int wrapDataSize();
}
