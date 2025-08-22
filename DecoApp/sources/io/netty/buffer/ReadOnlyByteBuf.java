package io.netty.buffer;

import io.netty.util.ByteProcessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

@Deprecated
public class ReadOnlyByteBuf extends AbstractDerivedByteBuf {
    private final ByteBuf buffer;

    public ReadOnlyByteBuf(ByteBuf byteBuf) {
        super(byteBuf.maxCapacity());
        if ((byteBuf instanceof ReadOnlyByteBuf) || (byteBuf instanceof DuplicatedByteBuf)) {
            this.buffer = byteBuf.unwrap();
        } else {
            this.buffer = byteBuf;
        }
        setIndex(byteBuf.readerIndex(), byteBuf.writerIndex());
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return unwrap().getByte(i10);
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return unwrap().getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        return unwrap().getIntLE(i10);
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return unwrap().getLong(i10);
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        return unwrap().getLongLE(i10);
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return unwrap().getShort(i10);
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        return unwrap().getShortLE(i10);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return unwrap().getUnsignedMedium(i10);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        return unwrap().getUnsignedMediumLE(i10);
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
        return unwrap().alloc();
    }

    public byte[] array() {
        throw new ReadOnlyBufferException();
    }

    public int arrayOffset() {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf asReadOnly() {
        return this;
    }

    public int capacity() {
        return unwrap().capacity();
    }

    public ByteBuf capacity(int i10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf copy(int i10, int i11) {
        return unwrap().copy(i10, i11);
    }

    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf duplicate() {
        return new ReadOnlyByteBuf(this);
    }

    public int ensureWritable(int i10, boolean z10) {
        return 1;
    }

    public ByteBuf ensureWritable(int i10) {
        throw new ReadOnlyBufferException();
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        return unwrap().forEachByte(i10, i11, byteProcessor);
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        return unwrap().forEachByteDesc(i10, i11, byteProcessor);
    }

    public byte getByte(int i10) {
        return unwrap().getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return unwrap().getBytes(i10, fileChannel, j10, i11);
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return unwrap().getBytes(i10, gatheringByteChannel, i11);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        unwrap().getBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        unwrap().getBytes(i10, outputStream, i11);
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        unwrap().getBytes(i10, byteBuffer);
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        unwrap().getBytes(i10, bArr, i11, i12);
        return this;
    }

    public int getInt(int i10) {
        return unwrap().getInt(i10);
    }

    public int getIntLE(int i10) {
        return unwrap().getIntLE(i10);
    }

    public long getLong(int i10) {
        return unwrap().getLong(i10);
    }

    public long getLongLE(int i10) {
        return unwrap().getLongLE(i10);
    }

    public short getShort(int i10) {
        return unwrap().getShort(i10);
    }

    public short getShortLE(int i10) {
        return unwrap().getShortLE(i10);
    }

    public int getUnsignedMedium(int i10) {
        return unwrap().getUnsignedMedium(i10);
    }

    public int getUnsignedMediumLE(int i10) {
        return unwrap().getUnsignedMediumLE(i10);
    }

    public boolean hasArray() {
        return false;
    }

    public boolean hasMemoryAddress() {
        return unwrap().hasMemoryAddress();
    }

    public boolean isDirect() {
        return unwrap().isDirect();
    }

    public boolean isReadOnly() {
        return true;
    }

    public boolean isWritable() {
        return false;
    }

    public boolean isWritable(int i10) {
        return false;
    }

    public long memoryAddress() {
        return unwrap().memoryAddress();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        return unwrap().nioBuffer(i10, i11).asReadOnlyBuffer();
    }

    public int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        ByteBuffer[] nioBuffers = unwrap().nioBuffers(i10, i11);
        for (int i12 = 0; i12 < nioBuffers.length; i12++) {
            ByteBuffer byteBuffer = nioBuffers[i12];
            if (!byteBuffer.isReadOnly()) {
                nioBuffers[i12] = byteBuffer.asReadOnlyBuffer();
            }
        }
        return nioBuffers;
    }

    @Deprecated
    public ByteOrder order() {
        return unwrap().order();
    }

    public ByteBuf setByte(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, InputStream inputStream, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) {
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
        return new ReadOnlyByteBuf(unwrap().slice(i10, i11));
    }

    public ByteBuf unwrap() {
        return this.buffer;
    }
}
