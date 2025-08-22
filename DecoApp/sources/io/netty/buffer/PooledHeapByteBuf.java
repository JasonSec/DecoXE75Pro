package io.netty.buffer;

import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

class PooledHeapByteBuf extends PooledByteBuf<byte[]> {
    private static final ObjectPool<PooledHeapByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<PooledHeapByteBuf>() {
        public PooledHeapByteBuf newObject(ObjectPool.Handle<PooledHeapByteBuf> handle) {
            return new PooledHeapByteBuf(handle, 0);
        }
    });

    PooledHeapByteBuf(ObjectPool.Handle<? extends PooledHeapByteBuf> handle, int i10) {
        super(handle, i10);
    }

    static PooledHeapByteBuf newInstance(int i10) {
        PooledHeapByteBuf pooledHeapByteBuf = RECYCLER.get();
        pooledHeapByteBuf.reuse(i10);
        return pooledHeapByteBuf;
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return HeapByteBufUtil.getByte((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return HeapByteBufUtil.getInt((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return HeapByteBufUtil.getIntLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return HeapByteBufUtil.getLong((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return HeapByteBufUtil.getLongLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return HeapByteBufUtil.getShort((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return HeapByteBufUtil.getShortLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return HeapByteBufUtil.getUnsignedMedium((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        return HeapByteBufUtil.getUnsignedMediumLE((byte[]) this.memory, idx(i10));
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        HeapByteBufUtil.setByte((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        HeapByteBufUtil.setInt((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        HeapByteBufUtil.setIntLE((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        HeapByteBufUtil.setLong((byte[]) this.memory, idx(i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        HeapByteBufUtil.setLongLE((byte[]) this.memory, idx(i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        HeapByteBufUtil.setMedium((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        HeapByteBufUtil.setMediumLE((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        HeapByteBufUtil.setShort((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        HeapByteBufUtil.setShortLE((byte[]) this.memory, idx(i10), i11);
    }

    public final byte[] array() {
        ensureAccessible();
        return (byte[]) this.memory;
    }

    public final int arrayOffset() {
        return this.offset;
    }

    public final ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        return alloc().heapBuffer(i11, maxCapacity()).writeBytes((byte[]) this.memory, idx(i10), i11);
    }

    /* access modifiers changed from: package-private */
    public final ByteBuffer duplicateInternalNioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return ByteBuffer.wrap((byte[]) this.memory, idx(i10), i11).slice();
    }

    public final ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkDstIndex(i10, i12, i11, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory((byte[]) this.memory, idx(i10), ((long) i11) + byteBuf.memoryAddress(), (long) i12);
        } else if (byteBuf.hasArray()) {
            getBytes(i10, byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
        } else {
            byteBuf.setBytes(i11, (byte[]) this.memory, idx(i10), i12);
        }
        return this;
    }

    public final ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        checkIndex(i10, i11);
        outputStream.write((byte[]) this.memory, idx(i10), i11);
        return this;
    }

    public final ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        byteBuffer.put((byte[]) this.memory, idx(i10), remaining);
        return this;
    }

    public final ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkDstIndex(i10, i12, i11, bArr.length);
        System.arraycopy(this.memory, idx(i10), bArr, i11, i12);
        return this;
    }

    public final boolean hasArray() {
        return true;
    }

    public final boolean hasMemoryAddress() {
        return false;
    }

    public final boolean isDirect() {
        return false;
    }

    public final long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public final ByteBuffer newInternalNioBuffer(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    public final int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        checkIndex(i10, i11);
        return inputStream.read((byte[]) this.memory, idx(i10), i11);
    }

    public final ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i11), (byte[]) this.memory, idx(i10), (long) i12);
        } else if (byteBuf.hasArray()) {
            setBytes(i10, byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
        } else {
            byteBuf.getBytes(i11, (byte[]) this.memory, idx(i10), i12);
        }
        return this;
    }

    public final ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        byteBuffer.get((byte[]) this.memory, idx(i10), remaining);
        return this;
    }

    public final ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, bArr.length);
        System.arraycopy(bArr, i11, this.memory, idx(i10), i12);
        return this;
    }
}
