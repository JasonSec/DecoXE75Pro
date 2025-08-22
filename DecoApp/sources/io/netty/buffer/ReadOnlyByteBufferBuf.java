package io.netty.buffer;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

class ReadOnlyByteBufferBuf extends AbstractReferenceCountedByteBuf {
    private final ByteBufAllocator allocator;
    protected final ByteBuffer buffer;
    private ByteBuffer tmpNioBuf;

    private static final class ReadOnlyDuplicatedByteBuf extends DuplicatedByteBuf {
        ReadOnlyDuplicatedByteBuf(ByteBuf byteBuf) {
            super(byteBuf);
        }

        public ByteBuf asReadOnly() {
            return this;
        }

        public ByteBuf duplicate() {
            return new ReadOnlyDuplicatedByteBuf(this);
        }

        public int ensureWritable(int i10, boolean z10) {
            return 1;
        }

        public boolean isWritable() {
            return false;
        }

        public boolean isWritable(int i10) {
            return false;
        }

        public ByteBuf slice(int i10, int i11) {
            return new ReadOnlySlicedByteBuf(this, i10, i11);
        }
    }

    private static final class ReadOnlySlicedByteBuf extends SlicedByteBuf {
        ReadOnlySlicedByteBuf(ByteBuf byteBuf, int i10, int i11) {
            super(byteBuf, i10, i11);
        }

        public ByteBuf asReadOnly() {
            return this;
        }

        public ByteBuf duplicate() {
            return slice(0, capacity()).setIndex(readerIndex(), writerIndex());
        }

        public int ensureWritable(int i10, boolean z10) {
            return 1;
        }

        public boolean isWritable() {
            return false;
        }

        public boolean isWritable(int i10) {
            return false;
        }

        public ByteBuf slice(int i10, int i11) {
            return new ReadOnlySlicedByteBuf(this, i10, i11);
        }
    }

    ReadOnlyByteBufferBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer) {
        super(byteBuffer.remaining());
        if (byteBuffer.isReadOnly()) {
            this.allocator = byteBufAllocator;
            ByteBuffer order = byteBuffer.slice().order(ByteOrder.BIG_ENDIAN);
            this.buffer = order;
            writerIndex(order.limit());
            return;
        }
        throw new IllegalArgumentException("must be a readonly buffer: " + StringUtil.simpleClassName((Object) byteBuffer));
    }

    private int getBytes(int i10, FileChannel fileChannel, long j10, int i11, boolean z10) throws IOException {
        ensureAccessible();
        if (i11 == 0) {
            return 0;
        }
        ByteBuffer nioBuffer = nioBuffer(z10);
        nioBuffer.clear().position(i10).limit(i10 + i11);
        return fileChannel.write(nioBuffer, j10);
    }

    private int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11, boolean z10) throws IOException {
        ensureAccessible();
        if (i11 == 0) {
            return 0;
        }
        ByteBuffer nioBuffer = nioBuffer(z10);
        nioBuffer.clear().position(i10).limit(i10 + i11);
        return gatheringByteChannel.write(nioBuffer);
    }

    private ByteBuf getBytes(int i10, OutputStream outputStream, int i11, boolean z10) throws IOException {
        ensureAccessible();
        if (i11 == 0) {
            return this;
        }
        if (this.buffer.hasArray()) {
            outputStream.write(this.buffer.array(), i10 + this.buffer.arrayOffset(), i11);
        } else {
            byte[] threadLocalTempArray = ByteBufUtil.threadLocalTempArray(i11);
            ByteBuffer nioBuffer = nioBuffer(z10);
            nioBuffer.clear().position(i10);
            nioBuffer.get(threadLocalTempArray, 0, i11);
            outputStream.write(threadLocalTempArray, 0, i11);
        }
        return this;
    }

    private ByteBuf getBytes(int i10, ByteBuffer byteBuffer, boolean z10) {
        checkIndex(i10, byteBuffer.remaining());
        ByteBuffer nioBuffer = nioBuffer(z10);
        nioBuffer.clear().position(i10).limit(i10 + byteBuffer.remaining());
        byteBuffer.put(nioBuffer);
        return this;
    }

    private ByteBuffer nioBuffer(boolean z10) {
        return z10 ? internalNioBuffer() : this.buffer.duplicate();
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return this.buffer.get(i10);
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return this.buffer.getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return ByteBufUtil.swapInt(this.buffer.getInt(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return this.buffer.getLong(i10);
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return ByteBufUtil.swapLong(this.buffer.getLong(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return this.buffer.getShort(i10);
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return ByteBufUtil.swapShort(this.buffer.getShort(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return (getByte(i10 + 2) & 255) | ((getByte(i10) & 255) << 16) | ((getByte(i10 + 1) & 255) << 8);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        return ((getByte(i10 + 2) & 255) << 16) | (getByte(i10) & 255) | ((getByte(i10 + 1) & 255) << 8);
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    public byte[] array() {
        return this.buffer.array();
    }

    public int arrayOffset() {
        return this.buffer.arrayOffset();
    }

    public ByteBuf asReadOnly() {
        return this;
    }

    public int capacity() {
        return maxCapacity();
    }

    public ByteBuf capacity(int i10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf copy(int i10, int i11) {
        ensureAccessible();
        try {
            ByteBuffer byteBuffer = (ByteBuffer) this.buffer.duplicate().clear().position(i10).limit(i10 + i11);
            ByteBuf directBuffer = byteBuffer.isDirect() ? alloc().directBuffer(i11) : alloc().heapBuffer(i11);
            directBuffer.writeBytes(byteBuffer);
            return directBuffer;
        } catch (IllegalArgumentException unused) {
            throw new IndexOutOfBoundsException("Too many bytes to read - Need " + (i10 + i11));
        }
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
    }

    public ByteBuf duplicate() {
        return new ReadOnlyDuplicatedByteBuf(this);
    }

    public int ensureWritable(int i10, boolean z10) {
        return 1;
    }

    public ByteBuf ensureWritable(int i10) {
        throw new ReadOnlyBufferException();
    }

    public byte getByte(int i10) {
        ensureAccessible();
        return _getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return getBytes(i10, fileChannel, j10, i11, false);
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return getBytes(i10, gatheringByteChannel, i11, false);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        return getBytes(i10, byteBuf, i11, i12, false);
    }

    /* access modifiers changed from: protected */
    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12, boolean z10) {
        checkDstIndex(i10, i12, i11, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            getBytes(i10, byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
        } else if (byteBuf.nioBufferCount() > 0) {
            for (ByteBuffer byteBuffer : byteBuf.nioBuffers(i11, i12)) {
                int remaining = byteBuffer.remaining();
                getBytes(i10, byteBuffer, z10);
                i10 += remaining;
            }
        } else {
            byteBuf.setBytes(i11, (ByteBuf) this, i10, i12);
        }
        return this;
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        return getBytes(i10, outputStream, i11, false);
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        return getBytes(i10, byteBuffer, false);
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        return getBytes(i10, bArr, i11, i12, false);
    }

    /* access modifiers changed from: protected */
    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12, boolean z10) {
        checkDstIndex(i10, i12, i11, bArr.length);
        ByteBuffer nioBuffer = nioBuffer(z10);
        nioBuffer.clear().position(i10).limit(i10 + i12);
        nioBuffer.get(bArr, i11, i12);
        return this;
    }

    public int getInt(int i10) {
        ensureAccessible();
        return _getInt(i10);
    }

    public int getIntLE(int i10) {
        ensureAccessible();
        return _getIntLE(i10);
    }

    public long getLong(int i10) {
        ensureAccessible();
        return _getLong(i10);
    }

    public long getLongLE(int i10) {
        ensureAccessible();
        return _getLongLE(i10);
    }

    public short getShort(int i10) {
        ensureAccessible();
        return _getShort(i10);
    }

    public short getShortLE(int i10) {
        ensureAccessible();
        return _getShortLE(i10);
    }

    public int getUnsignedMedium(int i10) {
        ensureAccessible();
        return _getUnsignedMedium(i10);
    }

    public int getUnsignedMediumLE(int i10) {
        ensureAccessible();
        return _getUnsignedMediumLE(i10);
    }

    public boolean hasArray() {
        return this.buffer.hasArray();
    }

    public boolean hasMemoryAddress() {
        return false;
    }

    /* access modifiers changed from: protected */
    public final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer duplicate = this.buffer.duplicate();
        this.tmpNioBuf = duplicate;
        return duplicate;
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        ensureAccessible();
        return (ByteBuffer) internalNioBuffer().clear().position(i10).limit(i10 + i11);
    }

    public final boolean isContiguous() {
        return true;
    }

    public boolean isDirect() {
        return this.buffer.isDirect();
    }

    public boolean isReadOnly() {
        return this.buffer.isReadOnly();
    }

    public boolean isWritable() {
        return false;
    }

    public boolean isWritable(int i10) {
        return false;
    }

    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return (ByteBuffer) this.buffer.duplicate().position(i10).limit(i10 + i11);
    }

    public int nioBufferCount() {
        return 1;
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return new ByteBuffer[]{nioBuffer(i10, i11)};
    }

    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        checkReadableBytes(i10);
        int bytes = getBytes(this.readerIndex, fileChannel, j10, i10, true);
        this.readerIndex += bytes;
        return bytes;
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        checkReadableBytes(i10);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i10, true);
        this.readerIndex += bytes;
        return bytes;
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, byteBuf, i10, i11, true);
        this.readerIndex += i11;
        return this;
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
        getBytes(this.readerIndex, byteBuffer, true);
        this.readerIndex += remaining;
        return this;
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, bArr, i10, i11, true);
        this.readerIndex += i11;
        return this;
    }

    public ByteBuf setByte(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setInt(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setIntLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setLong(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setLongLE(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMedium(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShort(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShortLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf slice(int i10, int i11) {
        return new ReadOnlySlicedByteBuf(this, i10, i11);
    }

    public ByteBuf unwrap() {
        return null;
    }
}
