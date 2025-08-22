package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

class UnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    UnpooledUnsafeNoCleanerDirectByteBuf(ByteBufAllocator byteBufAllocator, int i10, int i11) {
        super(byteBufAllocator, i10, i11);
    }

    /* access modifiers changed from: protected */
    public ByteBuffer allocateDirect(int i10) {
        return PlatformDependent.allocateDirectNoCleaner(i10);
    }

    public ByteBuf capacity(int i10) {
        checkNewCapacity(i10);
        if (i10 == capacity()) {
            return this;
        }
        trimIndicesToCapacity(i10);
        setByteBuffer(reallocateDirect(this.buffer, i10), false);
        return this;
    }

    /* access modifiers changed from: protected */
    public void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectNoCleaner(byteBuffer);
    }

    /* access modifiers changed from: package-private */
    public ByteBuffer reallocateDirect(ByteBuffer byteBuffer, int i10) {
        return PlatformDependent.reallocateDirectNoCleaner(byteBuffer, i10);
    }
}
