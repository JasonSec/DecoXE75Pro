package io.netty.buffer;

import io.netty.util.internal.ObjectPool;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

final class PooledDirectByteBuf extends PooledByteBuf<ByteBuffer> {
    private static final ObjectPool<PooledDirectByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<PooledDirectByteBuf>() {
        public PooledDirectByteBuf newObject(ObjectPool.Handle<PooledDirectByteBuf> handle) {
            return new PooledDirectByteBuf(handle, 0);
        }
    });

    private PooledDirectByteBuf(ObjectPool.Handle<PooledDirectByteBuf> handle, int i10) {
        super(handle, i10);
    }

    private void getBytes(int i10, OutputStream outputStream, int i11, boolean z10) throws IOException {
        checkIndex(i10, i11);
        if (i11 != 0) {
            ByteBufUtil.readBytes(alloc(), z10 ? internalNioBuffer() : ((ByteBuffer) this.memory).duplicate(), idx(i10), i11, outputStream);
        }
    }

    static PooledDirectByteBuf newInstance(int i10) {
        PooledDirectByteBuf pooledDirectByteBuf = RECYCLER.get();
        pooledDirectByteBuf.reuse(i10);
        return pooledDirectByteBuf;
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return ((ByteBuffer) this.memory).get(idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return ((ByteBuffer) this.memory).getInt(idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return ByteBufUtil.swapInt(_getInt(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return ((ByteBuffer) this.memory).getLong(idx(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return ByteBufUtil.swapLong(_getLong(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return ((ByteBuffer) this.memory).getShort(idx(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return ByteBufUtil.swapShort(_getShort(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        int idx = idx(i10);
        return (((ByteBuffer) this.memory).get(idx + 2) & 255) | ((((ByteBuffer) this.memory).get(idx) & 255) << 16) | ((((ByteBuffer) this.memory).get(idx + 1) & 255) << 8);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        int idx = idx(i10);
        return ((((ByteBuffer) this.memory).get(idx + 2) & 255) << 16) | (((ByteBuffer) this.memory).get(idx) & 255) | ((((ByteBuffer) this.memory).get(idx + 1) & 255) << 8);
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        ((ByteBuffer) this.memory).put(idx(i10), (byte) i11);
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        ((ByteBuffer) this.memory).putInt(idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        _setInt(i10, ByteBufUtil.swapInt(i11));
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        ((ByteBuffer) this.memory).putLong(idx(i10), j10);
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        _setLong(i10, ByteBufUtil.swapLong(j10));
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        int idx = idx(i10);
        ((ByteBuffer) this.memory).put(idx, (byte) (i11 >>> 16));
        ((ByteBuffer) this.memory).put(idx + 1, (byte) (i11 >>> 8));
        ((ByteBuffer) this.memory).put(idx + 2, (byte) i11);
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        int idx = idx(i10);
        ((ByteBuffer) this.memory).put(idx, (byte) i11);
        ((ByteBuffer) this.memory).put(idx + 1, (byte) (i11 >>> 8));
        ((ByteBuffer) this.memory).put(idx + 2, (byte) (i11 >>> 16));
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        ((ByteBuffer) this.memory).putShort(idx(i10), (short) i11);
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        _setShort(i10, ByteBufUtil.swapShort((short) i11));
    }

    public byte[] array() {
        throw new UnsupportedOperationException("direct buffer");
    }

    public int arrayOffset() {
        throw new UnsupportedOperationException("direct buffer");
    }

    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        return alloc().directBuffer(i11, maxCapacity()).writeBytes((ByteBuf) this, i10, i11);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkDstIndex(i10, i12, i11, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            getBytes(i10, byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
        } else if (byteBuf.nioBufferCount() > 0) {
            for (ByteBuffer byteBuffer : byteBuf.nioBuffers(i11, i12)) {
                int remaining = byteBuffer.remaining();
                getBytes(i10, byteBuffer);
                i10 += remaining;
            }
        } else {
            byteBuf.setBytes(i11, (ByteBuf) this, i10, i12);
        }
        return this;
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        getBytes(i10, outputStream, i11, false);
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        byteBuffer.put(duplicateInternalNioBuffer(i10, byteBuffer.remaining()));
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkDstIndex(i10, i12, i11, bArr.length);
        _internalNioBuffer(i10, i12, true).get(bArr, i11, i12);
        return this;
    }

    public boolean hasArray() {
        return false;
    }

    public boolean hasMemoryAddress() {
        return false;
    }

    public boolean isDirect() {
        return true;
    }

    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public ByteBuffer newInternalNioBuffer(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    public ByteBuf readBytes(OutputStream outputStream, int i10) throws IOException {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, outputStream, i10, true);
        this.readerIndex += i10;
        return this;
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        checkReadableBytes(remaining);
        byteBuffer.put(_internalNioBuffer(this.readerIndex, remaining, false));
        this.readerIndex += remaining;
        return this;
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        checkDstIndex(i11, i10, bArr.length);
        _internalNioBuffer(this.readerIndex, i11, false).get(bArr, i10, i11);
        this.readerIndex += i11;
        return this;
    }

    public int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        checkIndex(i10, i11);
        byte[] threadLocalTempArray = ByteBufUtil.threadLocalTempArray(i11);
        int read = inputStream.read(threadLocalTempArray, 0, i11);
        if (read <= 0) {
            return read;
        }
        ByteBuffer internalNioBuffer = internalNioBuffer();
        internalNioBuffer.position(idx(i10));
        internalNioBuffer.put(threadLocalTempArray, 0, read);
        return read;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            setBytes(i10, byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
        } else if (byteBuf.nioBufferCount() > 0) {
            for (ByteBuffer byteBuffer : byteBuf.nioBuffers(i11, i12)) {
                int remaining = byteBuffer.remaining();
                setBytes(i10, byteBuffer);
                i10 += remaining;
            }
        } else {
            byteBuf.getBytes(i11, (ByteBuf) this, i10, i12);
        }
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        ByteBuffer internalNioBuffer = internalNioBuffer();
        if (byteBuffer == internalNioBuffer) {
            byteBuffer = byteBuffer.duplicate();
        }
        int idx = idx(i10);
        internalNioBuffer.limit(remaining + idx).position(idx);
        internalNioBuffer.put(byteBuffer);
        return this;
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, bArr.length);
        _internalNioBuffer(i10, i12, false).put(bArr, i11, i12);
        return this;
    }
}
