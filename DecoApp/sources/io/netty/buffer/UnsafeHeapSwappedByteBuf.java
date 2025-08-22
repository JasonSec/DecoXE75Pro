package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;

final class UnsafeHeapSwappedByteBuf extends AbstractUnsafeSwappedByteBuf {
    UnsafeHeapSwappedByteBuf(AbstractByteBuf abstractByteBuf) {
        super(abstractByteBuf);
    }

    private static int idx(ByteBuf byteBuf, int i10) {
        return byteBuf.arrayOffset() + i10;
    }

    /* access modifiers changed from: protected */
    public int _getInt(AbstractByteBuf abstractByteBuf, int i10) {
        return PlatformDependent.getInt(abstractByteBuf.array(), idx(abstractByteBuf, i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(AbstractByteBuf abstractByteBuf, int i10) {
        return PlatformDependent.getLong(abstractByteBuf.array(), idx(abstractByteBuf, i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(AbstractByteBuf abstractByteBuf, int i10) {
        return PlatformDependent.getShort(abstractByteBuf.array(), idx(abstractByteBuf, i10));
    }

    /* access modifiers changed from: protected */
    public void _setInt(AbstractByteBuf abstractByteBuf, int i10, int i11) {
        PlatformDependent.putInt(abstractByteBuf.array(), idx(abstractByteBuf, i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setLong(AbstractByteBuf abstractByteBuf, int i10, long j10) {
        PlatformDependent.putLong(abstractByteBuf.array(), idx(abstractByteBuf, i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setShort(AbstractByteBuf abstractByteBuf, int i10, short s10) {
        PlatformDependent.putShort(abstractByteBuf.array(), idx(abstractByteBuf, i10), s10);
    }
}
