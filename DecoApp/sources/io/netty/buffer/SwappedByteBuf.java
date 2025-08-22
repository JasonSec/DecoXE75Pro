package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import kotlin.z0;

@Deprecated
public class SwappedByteBuf extends ByteBuf {
    private final ByteBuf buf;
    private final ByteOrder order;

    public SwappedByteBuf(ByteBuf byteBuf) {
        this.buf = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "buf");
        ByteOrder order2 = byteBuf.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        if (order2 == byteOrder) {
            this.order = ByteOrder.LITTLE_ENDIAN;
        } else {
            this.order = byteOrder;
        }
    }

    public ByteBufAllocator alloc() {
        return this.buf.alloc();
    }

    public byte[] array() {
        return this.buf.array();
    }

    public int arrayOffset() {
        return this.buf.arrayOffset();
    }

    public ByteBuf asReadOnly() {
        return Unpooled.unmodifiableBuffer((ByteBuf) this);
    }

    public int bytesBefore(byte b10) {
        return this.buf.bytesBefore(b10);
    }

    public int bytesBefore(int i10, byte b10) {
        return this.buf.bytesBefore(i10, b10);
    }

    public int bytesBefore(int i10, int i11, byte b10) {
        return this.buf.bytesBefore(i10, i11, b10);
    }

    public int capacity() {
        return this.buf.capacity();
    }

    public ByteBuf capacity(int i10) {
        this.buf.capacity(i10);
        return this;
    }

    public ByteBuf clear() {
        this.buf.clear();
        return this;
    }

    public int compareTo(ByteBuf byteBuf) {
        return ByteBufUtil.compare(this, byteBuf);
    }

    public ByteBuf copy() {
        return this.buf.copy().order(this.order);
    }

    public ByteBuf copy(int i10, int i11) {
        return this.buf.copy(i10, i11).order(this.order);
    }

    public ByteBuf discardReadBytes() {
        this.buf.discardReadBytes();
        return this;
    }

    public ByteBuf discardSomeReadBytes() {
        this.buf.discardSomeReadBytes();
        return this;
    }

    public ByteBuf duplicate() {
        return this.buf.duplicate().order(this.order);
    }

    public int ensureWritable(int i10, boolean z10) {
        return this.buf.ensureWritable(i10, z10);
    }

    public ByteBuf ensureWritable(int i10) {
        this.buf.ensureWritable(i10);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ByteBuf) {
            return ByteBufUtil.equals(this, (ByteBuf) obj);
        }
        return false;
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        return this.buf.forEachByte(i10, i11, byteProcessor);
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        return this.buf.forEachByte(byteProcessor);
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        return this.buf.forEachByteDesc(i10, i11, byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        return this.buf.forEachByteDesc(byteProcessor);
    }

    public boolean getBoolean(int i10) {
        return this.buf.getBoolean(i10);
    }

    public byte getByte(int i10) {
        return this.buf.getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return this.buf.getBytes(i10, fileChannel, j10, i11);
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return this.buf.getBytes(i10, gatheringByteChannel, i11);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf) {
        this.buf.getBytes(i10, byteBuf);
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        this.buf.getBytes(i10, byteBuf, i11);
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        this.buf.getBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        this.buf.getBytes(i10, outputStream, i11);
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        this.buf.getBytes(i10, byteBuffer);
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr) {
        this.buf.getBytes(i10, bArr);
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        this.buf.getBytes(i10, bArr, i11, i12);
        return this;
    }

    public char getChar(int i10) {
        return (char) getShort(i10);
    }

    public CharSequence getCharSequence(int i10, int i11, Charset charset) {
        return this.buf.getCharSequence(i10, i11, charset);
    }

    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    public int getInt(int i10) {
        return ByteBufUtil.swapInt(this.buf.getInt(i10));
    }

    public int getIntLE(int i10) {
        return this.buf.getIntLE(i10);
    }

    public long getLong(int i10) {
        return ByteBufUtil.swapLong(this.buf.getLong(i10));
    }

    public long getLongLE(int i10) {
        return this.buf.getLongLE(i10);
    }

    public int getMedium(int i10) {
        return ByteBufUtil.swapMedium(this.buf.getMedium(i10));
    }

    public int getMediumLE(int i10) {
        return this.buf.getMediumLE(i10);
    }

    public short getShort(int i10) {
        return ByteBufUtil.swapShort(this.buf.getShort(i10));
    }

    public short getShortLE(int i10) {
        return this.buf.getShortLE(i10);
    }

    public short getUnsignedByte(int i10) {
        return this.buf.getUnsignedByte(i10);
    }

    public long getUnsignedInt(int i10) {
        return ((long) getInt(i10)) & 4294967295L;
    }

    public long getUnsignedIntLE(int i10) {
        return ((long) getIntLE(i10)) & 4294967295L;
    }

    public int getUnsignedMedium(int i10) {
        return getMedium(i10) & 16777215;
    }

    public int getUnsignedMediumLE(int i10) {
        return getMediumLE(i10) & 16777215;
    }

    public int getUnsignedShort(int i10) {
        return getShort(i10) & z0.f92958d;
    }

    public int getUnsignedShortLE(int i10) {
        return getShortLE(i10) & z0.f92958d;
    }

    public boolean hasArray() {
        return this.buf.hasArray();
    }

    public boolean hasMemoryAddress() {
        return this.buf.hasMemoryAddress();
    }

    public int hashCode() {
        return this.buf.hashCode();
    }

    public int indexOf(int i10, int i11, byte b10) {
        return this.buf.indexOf(i10, i11, b10);
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final boolean isAccessible() {
        return this.buf.isAccessible();
    }

    public boolean isContiguous() {
        return this.buf.isContiguous();
    }

    public boolean isDirect() {
        return this.buf.isDirect();
    }

    public boolean isReadOnly() {
        return this.buf.isReadOnly();
    }

    public boolean isReadable() {
        return this.buf.isReadable();
    }

    public boolean isReadable(int i10) {
        return this.buf.isReadable(i10);
    }

    public boolean isWritable() {
        return this.buf.isWritable();
    }

    public boolean isWritable(int i10) {
        return this.buf.isWritable(i10);
    }

    public ByteBuf markReaderIndex() {
        this.buf.markReaderIndex();
        return this;
    }

    public ByteBuf markWriterIndex() {
        this.buf.markWriterIndex();
        return this;
    }

    public int maxCapacity() {
        return this.buf.maxCapacity();
    }

    public int maxFastWritableBytes() {
        return this.buf.maxFastWritableBytes();
    }

    public int maxWritableBytes() {
        return this.buf.maxWritableBytes();
    }

    public long memoryAddress() {
        return this.buf.memoryAddress();
    }

    public ByteBuffer nioBuffer() {
        return this.buf.nioBuffer().order(this.order);
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        return this.buf.nioBuffer(i10, i11).order(this.order);
    }

    public int nioBufferCount() {
        return this.buf.nioBufferCount();
    }

    public ByteBuffer[] nioBuffers() {
        ByteBuffer[] nioBuffers = this.buf.nioBuffers();
        for (int i10 = 0; i10 < nioBuffers.length; i10++) {
            nioBuffers[i10] = nioBuffers[i10].order(this.order);
        }
        return nioBuffers;
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        ByteBuffer[] nioBuffers = this.buf.nioBuffers(i10, i11);
        for (int i12 = 0; i12 < nioBuffers.length; i12++) {
            nioBuffers[i12] = nioBuffers[i12].order(this.order);
        }
        return nioBuffers;
    }

    public ByteBuf order(ByteOrder byteOrder) {
        return ObjectUtil.checkNotNull(byteOrder, "endianness") == this.order ? this : this.buf;
    }

    public ByteOrder order() {
        return this.order;
    }

    public boolean readBoolean() {
        return this.buf.readBoolean();
    }

    public byte readByte() {
        return this.buf.readByte();
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        return this.buf.readBytes(fileChannel, j10, i10);
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return this.buf.readBytes(gatheringByteChannel, i10);
    }

    public ByteBuf readBytes(int i10) {
        return this.buf.readBytes(i10).order(order());
    }

    public ByteBuf readBytes(ByteBuf byteBuf) {
        this.buf.readBytes(byteBuf);
        return this;
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10) {
        this.buf.readBytes(byteBuf, i10);
        return this;
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        this.buf.readBytes(byteBuf, i10, i11);
        return this;
    }

    public ByteBuf readBytes(OutputStream outputStream, int i10) throws IOException {
        this.buf.readBytes(outputStream, i10);
        return this;
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        this.buf.readBytes(byteBuffer);
        return this;
    }

    public ByteBuf readBytes(byte[] bArr) {
        this.buf.readBytes(bArr);
        return this;
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        this.buf.readBytes(bArr, i10, i11);
        return this;
    }

    public char readChar() {
        return (char) readShort();
    }

    public CharSequence readCharSequence(int i10, Charset charset) {
        return this.buf.readCharSequence(i10, charset);
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        return ByteBufUtil.swapInt(this.buf.readInt());
    }

    public int readIntLE() {
        return this.buf.readIntLE();
    }

    public long readLong() {
        return ByteBufUtil.swapLong(this.buf.readLong());
    }

    public long readLongLE() {
        return this.buf.readLongLE();
    }

    public int readMedium() {
        return ByteBufUtil.swapMedium(this.buf.readMedium());
    }

    public int readMediumLE() {
        return this.buf.readMediumLE();
    }

    public ByteBuf readRetainedSlice(int i10) {
        return this.buf.readRetainedSlice(i10).order(this.order);
    }

    public short readShort() {
        return ByteBufUtil.swapShort(this.buf.readShort());
    }

    public short readShortLE() {
        return this.buf.readShortLE();
    }

    public ByteBuf readSlice(int i10) {
        return this.buf.readSlice(i10).order(this.order);
    }

    public short readUnsignedByte() {
        return this.buf.readUnsignedByte();
    }

    public long readUnsignedInt() {
        return ((long) readInt()) & 4294967295L;
    }

    public long readUnsignedIntLE() {
        return ((long) readIntLE()) & 4294967295L;
    }

    public int readUnsignedMedium() {
        return readMedium() & 16777215;
    }

    public int readUnsignedMediumLE() {
        return readMediumLE() & 16777215;
    }

    public int readUnsignedShort() {
        return readShort() & z0.f92958d;
    }

    public int readUnsignedShortLE() {
        return readShortLE() & z0.f92958d;
    }

    public int readableBytes() {
        return this.buf.readableBytes();
    }

    public int readerIndex() {
        return this.buf.readerIndex();
    }

    public ByteBuf readerIndex(int i10) {
        this.buf.readerIndex(i10);
        return this;
    }

    public int refCnt() {
        return this.buf.refCnt();
    }

    public boolean release() {
        return this.buf.release();
    }

    public boolean release(int i10) {
        return this.buf.release(i10);
    }

    public ByteBuf resetReaderIndex() {
        this.buf.resetReaderIndex();
        return this;
    }

    public ByteBuf resetWriterIndex() {
        this.buf.resetWriterIndex();
        return this;
    }

    public ByteBuf retain() {
        this.buf.retain();
        return this;
    }

    public ByteBuf retain(int i10) {
        this.buf.retain(i10);
        return this;
    }

    public ByteBuf retainedDuplicate() {
        return this.buf.retainedDuplicate().order(this.order);
    }

    public ByteBuf retainedSlice() {
        return this.buf.retainedSlice().order(this.order);
    }

    public ByteBuf retainedSlice(int i10, int i11) {
        return this.buf.retainedSlice(i10, i11).order(this.order);
    }

    public ByteBuf setBoolean(int i10, boolean z10) {
        this.buf.setBoolean(i10, z10);
        return this;
    }

    public ByteBuf setByte(int i10, int i11) {
        this.buf.setByte(i10, i11);
        return this;
    }

    public int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        return this.buf.setBytes(i10, inputStream, i11);
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return this.buf.setBytes(i10, fileChannel, j10, i11);
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        return this.buf.setBytes(i10, scatteringByteChannel, i11);
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf) {
        this.buf.setBytes(i10, byteBuf);
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        this.buf.setBytes(i10, byteBuf, i11);
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        this.buf.setBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        this.buf.setBytes(i10, byteBuffer);
        return this;
    }

    public ByteBuf setBytes(int i10, byte[] bArr) {
        this.buf.setBytes(i10, bArr);
        return this;
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        this.buf.setBytes(i10, bArr, i11, i12);
        return this;
    }

    public ByteBuf setChar(int i10, int i11) {
        setShort(i10, i11);
        return this;
    }

    public int setCharSequence(int i10, CharSequence charSequence, Charset charset) {
        return this.buf.setCharSequence(i10, charSequence, charset);
    }

    public ByteBuf setDouble(int i10, double d10) {
        setLong(i10, Double.doubleToRawLongBits(d10));
        return this;
    }

    public ByteBuf setFloat(int i10, float f10) {
        setInt(i10, Float.floatToRawIntBits(f10));
        return this;
    }

    public ByteBuf setIndex(int i10, int i11) {
        this.buf.setIndex(i10, i11);
        return this;
    }

    public ByteBuf setInt(int i10, int i11) {
        this.buf.setInt(i10, ByteBufUtil.swapInt(i11));
        return this;
    }

    public ByteBuf setIntLE(int i10, int i11) {
        this.buf.setIntLE(i10, i11);
        return this;
    }

    public ByteBuf setLong(int i10, long j10) {
        this.buf.setLong(i10, ByteBufUtil.swapLong(j10));
        return this;
    }

    public ByteBuf setLongLE(int i10, long j10) {
        this.buf.setLongLE(i10, j10);
        return this;
    }

    public ByteBuf setMedium(int i10, int i11) {
        this.buf.setMedium(i10, ByteBufUtil.swapMedium(i11));
        return this;
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        this.buf.setMediumLE(i10, i11);
        return this;
    }

    public ByteBuf setShort(int i10, int i11) {
        this.buf.setShort(i10, ByteBufUtil.swapShort((short) i11));
        return this;
    }

    public ByteBuf setShortLE(int i10, int i11) {
        this.buf.setShortLE(i10, (short) i11);
        return this;
    }

    public ByteBuf setZero(int i10, int i11) {
        this.buf.setZero(i10, i11);
        return this;
    }

    public ByteBuf skipBytes(int i10) {
        this.buf.skipBytes(i10);
        return this;
    }

    public ByteBuf slice() {
        return this.buf.slice().order(this.order);
    }

    public ByteBuf slice(int i10, int i11) {
        return this.buf.slice(i10, i11).order(this.order);
    }

    public String toString() {
        return "Swapped(" + this.buf + ')';
    }

    public String toString(int i10, int i11, Charset charset) {
        return this.buf.toString(i10, i11, charset);
    }

    public String toString(Charset charset) {
        return this.buf.toString(charset);
    }

    public ByteBuf touch() {
        this.buf.touch();
        return this;
    }

    public ByteBuf touch(Object obj) {
        this.buf.touch(obj);
        return this;
    }

    public ByteBuf unwrap() {
        return this.buf;
    }

    public int writableBytes() {
        return this.buf.writableBytes();
    }

    public ByteBuf writeBoolean(boolean z10) {
        this.buf.writeBoolean(z10);
        return this;
    }

    public ByteBuf writeByte(int i10) {
        this.buf.writeByte(i10);
        return this;
    }

    public int writeBytes(InputStream inputStream, int i10) throws IOException {
        return this.buf.writeBytes(inputStream, i10);
    }

    public int writeBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        return this.buf.writeBytes(fileChannel, j10, i10);
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        return this.buf.writeBytes(scatteringByteChannel, i10);
    }

    public ByteBuf writeBytes(ByteBuf byteBuf) {
        this.buf.writeBytes(byteBuf);
        return this;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        this.buf.writeBytes(byteBuf, i10);
        return this;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        this.buf.writeBytes(byteBuf, i10, i11);
        return this;
    }

    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        this.buf.writeBytes(byteBuffer);
        return this;
    }

    public ByteBuf writeBytes(byte[] bArr) {
        this.buf.writeBytes(bArr);
        return this;
    }

    public ByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        this.buf.writeBytes(bArr, i10, i11);
        return this;
    }

    public ByteBuf writeChar(int i10) {
        writeShort(i10);
        return this;
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        return this.buf.writeCharSequence(charSequence, charset);
    }

    public ByteBuf writeDouble(double d10) {
        writeLong(Double.doubleToRawLongBits(d10));
        return this;
    }

    public ByteBuf writeFloat(float f10) {
        writeInt(Float.floatToRawIntBits(f10));
        return this;
    }

    public ByteBuf writeInt(int i10) {
        this.buf.writeInt(ByteBufUtil.swapInt(i10));
        return this;
    }

    public ByteBuf writeIntLE(int i10) {
        this.buf.writeIntLE(i10);
        return this;
    }

    public ByteBuf writeLong(long j10) {
        this.buf.writeLong(ByteBufUtil.swapLong(j10));
        return this;
    }

    public ByteBuf writeLongLE(long j10) {
        this.buf.writeLongLE(j10);
        return this;
    }

    public ByteBuf writeMedium(int i10) {
        this.buf.writeMedium(ByteBufUtil.swapMedium(i10));
        return this;
    }

    public ByteBuf writeMediumLE(int i10) {
        this.buf.writeMediumLE(i10);
        return this;
    }

    public ByteBuf writeShort(int i10) {
        this.buf.writeShort(ByteBufUtil.swapShort((short) i10));
        return this;
    }

    public ByteBuf writeShortLE(int i10) {
        this.buf.writeShortLE((short) i10);
        return this;
    }

    public ByteBuf writeZero(int i10) {
        this.buf.writeZero(i10);
        return this;
    }

    public int writerIndex() {
        return this.buf.writerIndex();
    }

    public ByteBuf writerIndex(int i10) {
        this.buf.writerIndex(i10);
        return this;
    }
}
