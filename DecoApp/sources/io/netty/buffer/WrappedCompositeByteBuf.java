package io.netty.buffer;

import io.netty.util.ByteProcessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

class WrappedCompositeByteBuf extends CompositeByteBuf {
    private final CompositeByteBuf wrapped;

    WrappedCompositeByteBuf(CompositeByteBuf compositeByteBuf) {
        super(compositeByteBuf.alloc());
        this.wrapped = compositeByteBuf;
    }

    /* access modifiers changed from: protected */
    public final byte _getByte(int i10) {
        return this.wrapped._getByte(i10);
    }

    /* access modifiers changed from: protected */
    public final int _getInt(int i10) {
        return this.wrapped._getInt(i10);
    }

    /* access modifiers changed from: protected */
    public final int _getIntLE(int i10) {
        return this.wrapped._getIntLE(i10);
    }

    /* access modifiers changed from: protected */
    public final long _getLong(int i10) {
        return this.wrapped._getLong(i10);
    }

    /* access modifiers changed from: protected */
    public final long _getLongLE(int i10) {
        return this.wrapped._getLongLE(i10);
    }

    /* access modifiers changed from: protected */
    public final short _getShort(int i10) {
        return this.wrapped._getShort(i10);
    }

    /* access modifiers changed from: protected */
    public final short _getShortLE(int i10) {
        return this.wrapped._getShortLE(i10);
    }

    /* access modifiers changed from: protected */
    public final int _getUnsignedMedium(int i10) {
        return this.wrapped._getUnsignedMedium(i10);
    }

    /* access modifiers changed from: protected */
    public final int _getUnsignedMediumLE(int i10) {
        return this.wrapped._getUnsignedMediumLE(i10);
    }

    /* access modifiers changed from: protected */
    public final void _setByte(int i10, int i11) {
        this.wrapped._setByte(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setInt(int i10, int i11) {
        this.wrapped._setInt(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setIntLE(int i10, int i11) {
        this.wrapped._setIntLE(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setLong(int i10, long j10) {
        this.wrapped._setLong(i10, j10);
    }

    /* access modifiers changed from: protected */
    public final void _setLongLE(int i10, long j10) {
        this.wrapped._setLongLE(i10, j10);
    }

    /* access modifiers changed from: protected */
    public final void _setMedium(int i10, int i11) {
        this.wrapped._setMedium(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setMediumLE(int i10, int i11) {
        this.wrapped._setMediumLE(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setShort(int i10, int i11) {
        this.wrapped._setShort(i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void _setShortLE(int i10, int i11) {
        this.wrapped._setShortLE(i10, i11);
    }

    public CompositeByteBuf addComponent(int i10, ByteBuf byteBuf) {
        this.wrapped.addComponent(i10, byteBuf);
        return this;
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        this.wrapped.addComponent(byteBuf);
        return this;
    }

    public CompositeByteBuf addComponent(boolean z10, int i10, ByteBuf byteBuf) {
        this.wrapped.addComponent(z10, i10, byteBuf);
        return this;
    }

    public CompositeByteBuf addComponent(boolean z10, ByteBuf byteBuf) {
        this.wrapped.addComponent(z10, byteBuf);
        return this;
    }

    public CompositeByteBuf addComponents(int i10, Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(i10, iterable);
        return this;
    }

    public CompositeByteBuf addComponents(int i10, ByteBuf... byteBufArr) {
        this.wrapped.addComponents(i10, byteBufArr);
        return this;
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(iterable);
        return this;
    }

    public CompositeByteBuf addComponents(boolean z10, Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(z10, iterable);
        return this;
    }

    public CompositeByteBuf addComponents(boolean z10, ByteBuf... byteBufArr) {
        this.wrapped.addComponents(z10, byteBufArr);
        return this;
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        this.wrapped.addComponents(byteBufArr);
        return this;
    }

    public CompositeByteBuf addFlattenedComponents(boolean z10, ByteBuf byteBuf) {
        this.wrapped.addFlattenedComponents(z10, byteBuf);
        return this;
    }

    public final ByteBufAllocator alloc() {
        return this.wrapped.alloc();
    }

    public final byte[] array() {
        return this.wrapped.array();
    }

    public final int arrayOffset() {
        return this.wrapped.arrayOffset();
    }

    public ByteBuf asReadOnly() {
        return this.wrapped.asReadOnly();
    }

    public int bytesBefore(byte b10) {
        return this.wrapped.bytesBefore(b10);
    }

    public int bytesBefore(int i10, byte b10) {
        return this.wrapped.bytesBefore(i10, b10);
    }

    public int bytesBefore(int i10, int i11, byte b10) {
        return this.wrapped.bytesBefore(i10, i11, b10);
    }

    public final int capacity() {
        return this.wrapped.capacity();
    }

    public CompositeByteBuf capacity(int i10) {
        this.wrapped.capacity(i10);
        return this;
    }

    public final CompositeByteBuf clear() {
        this.wrapped.clear();
        return this;
    }

    public final int compareTo(ByteBuf byteBuf) {
        return this.wrapped.compareTo(byteBuf);
    }

    public final ByteBuf component(int i10) {
        return this.wrapped.component(i10);
    }

    public final ByteBuf componentAtOffset(int i10) {
        return this.wrapped.componentAtOffset(i10);
    }

    public CompositeByteBuf consolidate() {
        this.wrapped.consolidate();
        return this;
    }

    public CompositeByteBuf consolidate(int i10, int i11) {
        this.wrapped.consolidate(i10, i11);
        return this;
    }

    public ByteBuf copy() {
        return this.wrapped.copy();
    }

    public ByteBuf copy(int i10, int i11) {
        return this.wrapped.copy(i10, i11);
    }

    public final void deallocate() {
        this.wrapped.deallocate();
    }

    public List<ByteBuf> decompose(int i10, int i11) {
        return this.wrapped.decompose(i10, i11);
    }

    public CompositeByteBuf discardReadBytes() {
        this.wrapped.discardReadBytes();
        return this;
    }

    public CompositeByteBuf discardReadComponents() {
        this.wrapped.discardReadComponents();
        return this;
    }

    public CompositeByteBuf discardSomeReadBytes() {
        this.wrapped.discardSomeReadBytes();
        return this;
    }

    public ByteBuf duplicate() {
        return this.wrapped.duplicate();
    }

    public int ensureWritable(int i10, boolean z10) {
        return this.wrapped.ensureWritable(i10, z10);
    }

    public CompositeByteBuf ensureWritable(int i10) {
        this.wrapped.ensureWritable(i10);
        return this;
    }

    public final boolean equals(Object obj) {
        return this.wrapped.equals(obj);
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        return this.wrapped.forEachByte(i10, i11, byteProcessor);
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        return this.wrapped.forEachByte(byteProcessor);
    }

    /* access modifiers changed from: protected */
    public int forEachByteAsc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        return this.wrapped.forEachByteAsc0(i10, i11, byteProcessor);
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        return this.wrapped.forEachByteDesc(i10, i11, byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        return this.wrapped.forEachByteDesc(byteProcessor);
    }

    /* access modifiers changed from: protected */
    public int forEachByteDesc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        return this.wrapped.forEachByteDesc0(i10, i11, byteProcessor);
    }

    public boolean getBoolean(int i10) {
        return this.wrapped.getBoolean(i10);
    }

    public byte getByte(int i10) {
        return this.wrapped.getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return this.wrapped.getBytes(i10, fileChannel, j10, i11);
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return this.wrapped.getBytes(i10, gatheringByteChannel, i11);
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf) {
        this.wrapped.getBytes(i10, byteBuf);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        this.wrapped.getBytes(i10, byteBuf, i11);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        this.wrapped.getBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        this.wrapped.getBytes(i10, outputStream, i11);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        this.wrapped.getBytes(i10, byteBuffer);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, byte[] bArr) {
        this.wrapped.getBytes(i10, bArr);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        this.wrapped.getBytes(i10, bArr, i11, i12);
        return this;
    }

    public char getChar(int i10) {
        return this.wrapped.getChar(i10);
    }

    public CharSequence getCharSequence(int i10, int i11, Charset charset) {
        return this.wrapped.getCharSequence(i10, i11, charset);
    }

    public double getDouble(int i10) {
        return this.wrapped.getDouble(i10);
    }

    public float getFloat(int i10) {
        return this.wrapped.getFloat(i10);
    }

    public int getInt(int i10) {
        return this.wrapped.getInt(i10);
    }

    public int getIntLE(int i10) {
        return this.wrapped.getIntLE(i10);
    }

    public long getLong(int i10) {
        return this.wrapped.getLong(i10);
    }

    public long getLongLE(int i10) {
        return this.wrapped.getLongLE(i10);
    }

    public int getMedium(int i10) {
        return this.wrapped.getMedium(i10);
    }

    public int getMediumLE(int i10) {
        return this.wrapped.getMediumLE(i10);
    }

    public short getShort(int i10) {
        return this.wrapped.getShort(i10);
    }

    public short getShortLE(int i10) {
        return this.wrapped.getShortLE(i10);
    }

    public short getUnsignedByte(int i10) {
        return this.wrapped.getUnsignedByte(i10);
    }

    public long getUnsignedInt(int i10) {
        return this.wrapped.getUnsignedInt(i10);
    }

    public long getUnsignedIntLE(int i10) {
        return this.wrapped.getUnsignedIntLE(i10);
    }

    public int getUnsignedMedium(int i10) {
        return this.wrapped.getUnsignedMedium(i10);
    }

    public int getUnsignedMediumLE(int i10) {
        return this.wrapped.getUnsignedMediumLE(i10);
    }

    public int getUnsignedShort(int i10) {
        return this.wrapped.getUnsignedShort(i10);
    }

    public int getUnsignedShortLE(int i10) {
        return this.wrapped.getUnsignedShortLE(i10);
    }

    public final boolean hasArray() {
        return this.wrapped.hasArray();
    }

    public final boolean hasMemoryAddress() {
        return this.wrapped.hasMemoryAddress();
    }

    public final int hashCode() {
        return this.wrapped.hashCode();
    }

    public int indexOf(int i10, int i11, byte b10) {
        return this.wrapped.indexOf(i10, i11, b10);
    }

    public final ByteBuf internalComponent(int i10) {
        return this.wrapped.internalComponent(i10);
    }

    public final ByteBuf internalComponentAtOffset(int i10) {
        return this.wrapped.internalComponentAtOffset(i10);
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return this.wrapped.internalNioBuffer(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final boolean isAccessible() {
        return this.wrapped.isAccessible();
    }

    public final boolean isDirect() {
        return this.wrapped.isDirect();
    }

    public boolean isReadOnly() {
        return this.wrapped.isReadOnly();
    }

    public final boolean isReadable() {
        return this.wrapped.isReadable();
    }

    public final boolean isReadable(int i10) {
        return this.wrapped.isReadable(i10);
    }

    public final boolean isWritable() {
        return this.wrapped.isWritable();
    }

    public final boolean isWritable(int i10) {
        return this.wrapped.isWritable(i10);
    }

    public Iterator<ByteBuf> iterator() {
        return this.wrapped.iterator();
    }

    public final CompositeByteBuf markReaderIndex() {
        this.wrapped.markReaderIndex();
        return this;
    }

    public final CompositeByteBuf markWriterIndex() {
        this.wrapped.markWriterIndex();
        return this;
    }

    public final int maxCapacity() {
        return this.wrapped.maxCapacity();
    }

    public int maxFastWritableBytes() {
        return this.wrapped.maxFastWritableBytes();
    }

    public final int maxNumComponents() {
        return this.wrapped.maxNumComponents();
    }

    public final int maxWritableBytes() {
        return this.wrapped.maxWritableBytes();
    }

    public final long memoryAddress() {
        return this.wrapped.memoryAddress();
    }

    /* access modifiers changed from: protected */
    public SwappedByteBuf newSwappedByteBuf() {
        return this.wrapped.newSwappedByteBuf();
    }

    public ByteBuffer nioBuffer() {
        return this.wrapped.nioBuffer();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        return this.wrapped.nioBuffer(i10, i11);
    }

    public int nioBufferCount() {
        return this.wrapped.nioBufferCount();
    }

    public ByteBuffer[] nioBuffers() {
        return this.wrapped.nioBuffers();
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        return this.wrapped.nioBuffers(i10, i11);
    }

    public final int numComponents() {
        return this.wrapped.numComponents();
    }

    public ByteBuf order(ByteOrder byteOrder) {
        return this.wrapped.order(byteOrder);
    }

    public final ByteOrder order() {
        return this.wrapped.order();
    }

    public boolean readBoolean() {
        return this.wrapped.readBoolean();
    }

    public byte readByte() {
        return this.wrapped.readByte();
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        return this.wrapped.readBytes(fileChannel, j10, i10);
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return this.wrapped.readBytes(gatheringByteChannel, i10);
    }

    public ByteBuf readBytes(int i10) {
        return this.wrapped.readBytes(i10);
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        this.wrapped.readBytes(byteBuf);
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i10) {
        this.wrapped.readBytes(byteBuf, i10);
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        this.wrapped.readBytes(byteBuf, i10, i11);
        return this;
    }

    public CompositeByteBuf readBytes(OutputStream outputStream, int i10) throws IOException {
        this.wrapped.readBytes(outputStream, i10);
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        this.wrapped.readBytes(byteBuffer);
        return this;
    }

    public CompositeByteBuf readBytes(byte[] bArr) {
        this.wrapped.readBytes(bArr);
        return this;
    }

    public CompositeByteBuf readBytes(byte[] bArr, int i10, int i11) {
        this.wrapped.readBytes(bArr, i10, i11);
        return this;
    }

    public char readChar() {
        return this.wrapped.readChar();
    }

    public CharSequence readCharSequence(int i10, Charset charset) {
        return this.wrapped.readCharSequence(i10, charset);
    }

    public double readDouble() {
        return this.wrapped.readDouble();
    }

    public float readFloat() {
        return this.wrapped.readFloat();
    }

    public int readInt() {
        return this.wrapped.readInt();
    }

    public int readIntLE() {
        return this.wrapped.readIntLE();
    }

    public long readLong() {
        return this.wrapped.readLong();
    }

    public long readLongLE() {
        return this.wrapped.readLongLE();
    }

    public int readMedium() {
        return this.wrapped.readMedium();
    }

    public int readMediumLE() {
        return this.wrapped.readMediumLE();
    }

    public ByteBuf readRetainedSlice(int i10) {
        return this.wrapped.readRetainedSlice(i10);
    }

    public short readShort() {
        return this.wrapped.readShort();
    }

    public short readShortLE() {
        return this.wrapped.readShortLE();
    }

    public ByteBuf readSlice(int i10) {
        return this.wrapped.readSlice(i10);
    }

    public short readUnsignedByte() {
        return this.wrapped.readUnsignedByte();
    }

    public long readUnsignedInt() {
        return this.wrapped.readUnsignedInt();
    }

    public long readUnsignedIntLE() {
        return this.wrapped.readUnsignedIntLE();
    }

    public int readUnsignedMedium() {
        return this.wrapped.readUnsignedMedium();
    }

    public int readUnsignedMediumLE() {
        return this.wrapped.readUnsignedMediumLE();
    }

    public int readUnsignedShort() {
        return this.wrapped.readUnsignedShort();
    }

    public int readUnsignedShortLE() {
        return this.wrapped.readUnsignedShortLE();
    }

    public final int readableBytes() {
        return this.wrapped.readableBytes();
    }

    public final int readerIndex() {
        return this.wrapped.readerIndex();
    }

    public final CompositeByteBuf readerIndex(int i10) {
        this.wrapped.readerIndex(i10);
        return this;
    }

    public final int refCnt() {
        return this.wrapped.refCnt();
    }

    public boolean release() {
        return this.wrapped.release();
    }

    public boolean release(int i10) {
        return this.wrapped.release(i10);
    }

    public CompositeByteBuf removeComponent(int i10) {
        this.wrapped.removeComponent(i10);
        return this;
    }

    public CompositeByteBuf removeComponents(int i10, int i11) {
        this.wrapped.removeComponents(i10, i11);
        return this;
    }

    public final CompositeByteBuf resetReaderIndex() {
        this.wrapped.resetReaderIndex();
        return this;
    }

    public final CompositeByteBuf resetWriterIndex() {
        this.wrapped.resetWriterIndex();
        return this;
    }

    public CompositeByteBuf retain() {
        this.wrapped.retain();
        return this;
    }

    public CompositeByteBuf retain(int i10) {
        this.wrapped.retain(i10);
        return this;
    }

    public ByteBuf retainedDuplicate() {
        return this.wrapped.retainedDuplicate();
    }

    public ByteBuf retainedSlice() {
        return this.wrapped.retainedSlice();
    }

    public ByteBuf retainedSlice(int i10, int i11) {
        return this.wrapped.retainedSlice(i10, i11);
    }

    public CompositeByteBuf setBoolean(int i10, boolean z10) {
        this.wrapped.setBoolean(i10, z10);
        return this;
    }

    public CompositeByteBuf setByte(int i10, int i11) {
        this.wrapped.setByte(i10, i11);
        return this;
    }

    public int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
        return this.wrapped.setBytes(i10, inputStream, i11);
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return this.wrapped.setBytes(i10, fileChannel, j10, i11);
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        return this.wrapped.setBytes(i10, scatteringByteChannel, i11);
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf) {
        this.wrapped.setBytes(i10, byteBuf);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        this.wrapped.setBytes(i10, byteBuf, i11);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        this.wrapped.setBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        this.wrapped.setBytes(i10, byteBuffer);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, byte[] bArr) {
        this.wrapped.setBytes(i10, bArr);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        this.wrapped.setBytes(i10, bArr, i11, i12);
        return this;
    }

    public CompositeByteBuf setChar(int i10, int i11) {
        this.wrapped.setChar(i10, i11);
        return this;
    }

    public int setCharSequence(int i10, CharSequence charSequence, Charset charset) {
        return this.wrapped.setCharSequence(i10, charSequence, charset);
    }

    public CompositeByteBuf setDouble(int i10, double d10) {
        this.wrapped.setDouble(i10, d10);
        return this;
    }

    public CompositeByteBuf setFloat(int i10, float f10) {
        this.wrapped.setFloat(i10, f10);
        return this;
    }

    public final CompositeByteBuf setIndex(int i10, int i11) {
        this.wrapped.setIndex(i10, i11);
        return this;
    }

    public CompositeByteBuf setInt(int i10, int i11) {
        this.wrapped.setInt(i10, i11);
        return this;
    }

    public ByteBuf setIntLE(int i10, int i11) {
        return this.wrapped.setIntLE(i10, i11);
    }

    public CompositeByteBuf setLong(int i10, long j10) {
        this.wrapped.setLong(i10, j10);
        return this;
    }

    public ByteBuf setLongLE(int i10, long j10) {
        return this.wrapped.setLongLE(i10, j10);
    }

    public CompositeByteBuf setMedium(int i10, int i11) {
        this.wrapped.setMedium(i10, i11);
        return this;
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        return this.wrapped.setMediumLE(i10, i11);
    }

    public CompositeByteBuf setShort(int i10, int i11) {
        this.wrapped.setShort(i10, i11);
        return this;
    }

    public ByteBuf setShortLE(int i10, int i11) {
        return this.wrapped.setShortLE(i10, i11);
    }

    public CompositeByteBuf setZero(int i10, int i11) {
        this.wrapped.setZero(i10, i11);
        return this;
    }

    public CompositeByteBuf skipBytes(int i10) {
        this.wrapped.skipBytes(i10);
        return this;
    }

    public ByteBuf slice() {
        return this.wrapped.slice();
    }

    public ByteBuf slice(int i10, int i11) {
        return this.wrapped.slice(i10, i11);
    }

    public final int toByteIndex(int i10) {
        return this.wrapped.toByteIndex(i10);
    }

    public final int toComponentIndex(int i10) {
        return this.wrapped.toComponentIndex(i10);
    }

    public final String toString() {
        return this.wrapped.toString();
    }

    public String toString(int i10, int i11, Charset charset) {
        return this.wrapped.toString(i10, i11, charset);
    }

    public String toString(Charset charset) {
        return this.wrapped.toString(charset);
    }

    public CompositeByteBuf touch() {
        this.wrapped.touch();
        return this;
    }

    public CompositeByteBuf touch(Object obj) {
        this.wrapped.touch(obj);
        return this;
    }

    public final ByteBuf unwrap() {
        return this.wrapped;
    }

    public final int writableBytes() {
        return this.wrapped.writableBytes();
    }

    public CompositeByteBuf writeBoolean(boolean z10) {
        this.wrapped.writeBoolean(z10);
        return this;
    }

    public CompositeByteBuf writeByte(int i10) {
        this.wrapped.writeByte(i10);
        return this;
    }

    public int writeBytes(InputStream inputStream, int i10) throws IOException {
        return this.wrapped.writeBytes(inputStream, i10);
    }

    public int writeBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        return this.wrapped.writeBytes(fileChannel, j10, i10);
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        return this.wrapped.writeBytes(scatteringByteChannel, i10);
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        this.wrapped.writeBytes(byteBuf);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        this.wrapped.writeBytes(byteBuf, i10);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        this.wrapped.writeBytes(byteBuf, i10, i11);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        this.wrapped.writeBytes(byteBuffer);
        return this;
    }

    public CompositeByteBuf writeBytes(byte[] bArr) {
        this.wrapped.writeBytes(bArr);
        return this;
    }

    public CompositeByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        this.wrapped.writeBytes(bArr, i10, i11);
        return this;
    }

    public CompositeByteBuf writeChar(int i10) {
        this.wrapped.writeChar(i10);
        return this;
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        return this.wrapped.writeCharSequence(charSequence, charset);
    }

    public CompositeByteBuf writeDouble(double d10) {
        this.wrapped.writeDouble(d10);
        return this;
    }

    public CompositeByteBuf writeFloat(float f10) {
        this.wrapped.writeFloat(f10);
        return this;
    }

    public CompositeByteBuf writeInt(int i10) {
        this.wrapped.writeInt(i10);
        return this;
    }

    public ByteBuf writeIntLE(int i10) {
        return this.wrapped.writeIntLE(i10);
    }

    public CompositeByteBuf writeLong(long j10) {
        this.wrapped.writeLong(j10);
        return this;
    }

    public ByteBuf writeLongLE(long j10) {
        return this.wrapped.writeLongLE(j10);
    }

    public CompositeByteBuf writeMedium(int i10) {
        this.wrapped.writeMedium(i10);
        return this;
    }

    public ByteBuf writeMediumLE(int i10) {
        return this.wrapped.writeMediumLE(i10);
    }

    public CompositeByteBuf writeShort(int i10) {
        this.wrapped.writeShort(i10);
        return this;
    }

    public ByteBuf writeShortLE(int i10) {
        return this.wrapped.writeShortLE(i10);
    }

    public CompositeByteBuf writeZero(int i10) {
        this.wrapped.writeZero(i10);
        return this;
    }

    public final int writerIndex() {
        return this.wrapped.writerIndex();
    }

    public final CompositeByteBuf writerIndex(int i10) {
        this.wrapped.writerIndex(i10);
        return this;
    }
}
