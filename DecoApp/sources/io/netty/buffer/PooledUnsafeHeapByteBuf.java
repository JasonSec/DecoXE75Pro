package io.netty.buffer;

import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.PlatformDependent;

final class PooledUnsafeHeapByteBuf extends PooledHeapByteBuf {
    private static final ObjectPool<PooledUnsafeHeapByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<PooledUnsafeHeapByteBuf>() {
        public PooledUnsafeHeapByteBuf newObject(ObjectPool.Handle<PooledUnsafeHeapByteBuf> handle) {
            return new PooledUnsafeHeapByteBuf(handle, 0);
        }
    });

    private PooledUnsafeHeapByteBuf(ObjectPool.Handle<PooledUnsafeHeapByteBuf> handle, int i10) {
        super(handle, i10);
    }

    static PooledUnsafeHeapByteBuf newUnsafeInstance(int i10) {
        PooledUnsafeHeapByteBuf pooledUnsafeHeapByteBuf = RECYCLER.get();
        pooledUnsafeHeapByteBuf.reuse(i10);
        return pooledUnsafeHeapByteBuf;
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return UnsafeByteBufUtil.getByte((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return UnsafeByteBufUtil.getInt((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return UnsafeByteBufUtil.getIntLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return UnsafeByteBufUtil.getLong((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return UnsafeByteBufUtil.getLongLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return UnsafeByteBufUtil.getShort((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return UnsafeByteBufUtil.getShortLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return UnsafeByteBufUtil.getUnsignedMedium((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        return UnsafeByteBufUtil.getUnsignedMediumLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        UnsafeByteBufUtil.setByte((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        UnsafeByteBufUtil.setInt((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        UnsafeByteBufUtil.setIntLE((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        UnsafeByteBufUtil.setLong((byte[]) this.memory, idx(i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        UnsafeByteBufUtil.setLongLE((byte[]) this.memory, idx(i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        UnsafeByteBufUtil.setMedium((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        UnsafeByteBufUtil.setMediumLE((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        UnsafeByteBufUtil.setShort((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        UnsafeByteBufUtil.setShortLE((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public SwappedByteBuf newSwappedByteBuf() {
        return PlatformDependent.isUnaligned() ? new UnsafeHeapSwappedByteBuf(this) : super.newSwappedByteBuf();
    }

    public ByteBuf setZero(int i10, int i11) {
        if (PlatformDependent.javaVersion() < 7) {
            return super.setZero(i10, i11);
        }
        checkIndex(i10, i11);
        UnsafeByteBufUtil.setZero((byte[]) this.memory, idx(i10), i11);
        return this;
    }

    public ByteBuf writeZero(int i10) {
        if (PlatformDependent.javaVersion() < 7) {
            return super.writeZero(i10);
        }
        ensureWritable(i10);
        int i11 = this.writerIndex;
        UnsafeByteBufUtil.setZero((byte[]) this.memory, idx(i11), i10);
        this.writerIndex = i11 + i10;
        return this;
    }
}
