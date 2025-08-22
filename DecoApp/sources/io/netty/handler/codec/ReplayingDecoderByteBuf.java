package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.SwappedByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.ByteProcessor;
import io.netty.util.Signal;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

final class ReplayingDecoderByteBuf extends ByteBuf {
    static final ReplayingDecoderByteBuf EMPTY_BUFFER;
    private static final Signal REPLAY = ReplayingDecoder.REPLAY;
    private ByteBuf buffer;
    private SwappedByteBuf swapped;
    private boolean terminated;

    static {
        ReplayingDecoderByteBuf replayingDecoderByteBuf = new ReplayingDecoderByteBuf(Unpooled.EMPTY_BUFFER);
        EMPTY_BUFFER = replayingDecoderByteBuf;
        replayingDecoderByteBuf.terminate();
    }

    ReplayingDecoderByteBuf() {
    }

    ReplayingDecoderByteBuf(ByteBuf byteBuf) {
        setCumulation(byteBuf);
    }

    private void checkIndex(int i10, int i11) {
        if (i10 + i11 > this.buffer.writerIndex()) {
            throw REPLAY;
        }
    }

    private void checkReadableBytes(int i10) {
        if (this.buffer.readableBytes() < i10) {
            throw REPLAY;
        }
    }

    private static UnsupportedOperationException reject() {
        return new UnsupportedOperationException("not a replayable operation");
    }

    public ByteBufAllocator alloc() {
        return this.buffer.alloc();
    }

    public byte[] array() {
        throw new UnsupportedOperationException();
    }

    public int arrayOffset() {
        throw new UnsupportedOperationException();
    }

    public ByteBuf asReadOnly() {
        return Unpooled.unmodifiableBuffer((ByteBuf) this);
    }

    public int bytesBefore(byte b10) {
        int bytesBefore = this.buffer.bytesBefore(b10);
        if (bytesBefore >= 0) {
            return bytesBefore;
        }
        throw REPLAY;
    }

    public int bytesBefore(int i10, byte b10) {
        return bytesBefore(this.buffer.readerIndex(), i10, b10);
    }

    public int bytesBefore(int i10, int i11, byte b10) {
        int writerIndex = this.buffer.writerIndex();
        if (i10 >= writerIndex) {
            throw REPLAY;
        } else if (i10 <= writerIndex - i11) {
            return this.buffer.bytesBefore(i10, i11, b10);
        } else {
            int bytesBefore = this.buffer.bytesBefore(i10, writerIndex - i10, b10);
            if (bytesBefore >= 0) {
                return bytesBefore;
            }
            throw REPLAY;
        }
    }

    public int capacity() {
        if (this.terminated) {
            return this.buffer.capacity();
        }
        return Integer.MAX_VALUE;
    }

    public ByteBuf capacity(int i10) {
        throw reject();
    }

    public ByteBuf clear() {
        throw reject();
    }

    public int compareTo(ByteBuf byteBuf) {
        throw reject();
    }

    public ByteBuf copy() {
        throw reject();
    }

    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.copy(i10, i11);
    }

    public ByteBuf discardReadBytes() {
        throw reject();
    }

    public ByteBuf discardSomeReadBytes() {
        throw reject();
    }

    public ByteBuf duplicate() {
        throw reject();
    }

    public int ensureWritable(int i10, boolean z10) {
        throw reject();
    }

    public ByteBuf ensureWritable(int i10) {
        throw reject();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        int writerIndex = this.buffer.writerIndex();
        if (i10 >= writerIndex) {
            throw REPLAY;
        } else if (i10 <= writerIndex - i11) {
            return this.buffer.forEachByte(i10, i11, byteProcessor);
        } else {
            int forEachByte = this.buffer.forEachByte(i10, writerIndex - i10, byteProcessor);
            if (forEachByte >= 0) {
                return forEachByte;
            }
            throw REPLAY;
        }
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        int forEachByte = this.buffer.forEachByte(byteProcessor);
        if (forEachByte >= 0) {
            return forEachByte;
        }
        throw REPLAY;
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        if (i10 + i11 <= this.buffer.writerIndex()) {
            return this.buffer.forEachByteDesc(i10, i11, byteProcessor);
        }
        throw REPLAY;
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        if (this.terminated) {
            return this.buffer.forEachByteDesc(byteProcessor);
        }
        throw reject();
    }

    public boolean getBoolean(int i10) {
        checkIndex(i10, 1);
        return this.buffer.getBoolean(i10);
    }

    public byte getByte(int i10) {
        checkIndex(i10, 1);
        return this.buffer.getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        throw reject();
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) {
        throw reject();
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf) {
        throw reject();
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        throw reject();
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkIndex(i10, i12);
        this.buffer.getBytes(i10, byteBuf, i11, i12);
        return this;
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) {
        throw reject();
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        throw reject();
    }

    public ByteBuf getBytes(int i10, byte[] bArr) {
        checkIndex(i10, bArr.length);
        this.buffer.getBytes(i10, bArr);
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkIndex(i10, i12);
        this.buffer.getBytes(i10, bArr, i11, i12);
        return this;
    }

    public char getChar(int i10) {
        checkIndex(i10, 2);
        return this.buffer.getChar(i10);
    }

    public CharSequence getCharSequence(int i10, int i11, Charset charset) {
        checkIndex(i10, i11);
        return this.buffer.getCharSequence(i10, i11, charset);
    }

    public double getDouble(int i10) {
        checkIndex(i10, 8);
        return this.buffer.getDouble(i10);
    }

    public float getFloat(int i10) {
        checkIndex(i10, 4);
        return this.buffer.getFloat(i10);
    }

    public int getInt(int i10) {
        checkIndex(i10, 4);
        return this.buffer.getInt(i10);
    }

    public int getIntLE(int i10) {
        checkIndex(i10, 4);
        return this.buffer.getIntLE(i10);
    }

    public long getLong(int i10) {
        checkIndex(i10, 8);
        return this.buffer.getLong(i10);
    }

    public long getLongLE(int i10) {
        checkIndex(i10, 8);
        return this.buffer.getLongLE(i10);
    }

    public int getMedium(int i10) {
        checkIndex(i10, 3);
        return this.buffer.getMedium(i10);
    }

    public int getMediumLE(int i10) {
        checkIndex(i10, 3);
        return this.buffer.getMediumLE(i10);
    }

    public short getShort(int i10) {
        checkIndex(i10, 2);
        return this.buffer.getShort(i10);
    }

    public short getShortLE(int i10) {
        checkIndex(i10, 2);
        return this.buffer.getShortLE(i10);
    }

    public short getUnsignedByte(int i10) {
        checkIndex(i10, 1);
        return this.buffer.getUnsignedByte(i10);
    }

    public long getUnsignedInt(int i10) {
        checkIndex(i10, 4);
        return this.buffer.getUnsignedInt(i10);
    }

    public long getUnsignedIntLE(int i10) {
        checkIndex(i10, 4);
        return this.buffer.getUnsignedIntLE(i10);
    }

    public int getUnsignedMedium(int i10) {
        checkIndex(i10, 3);
        return this.buffer.getUnsignedMedium(i10);
    }

    public int getUnsignedMediumLE(int i10) {
        checkIndex(i10, 3);
        return this.buffer.getUnsignedMediumLE(i10);
    }

    public int getUnsignedShort(int i10) {
        checkIndex(i10, 2);
        return this.buffer.getUnsignedShort(i10);
    }

    public int getUnsignedShortLE(int i10) {
        checkIndex(i10, 2);
        return this.buffer.getUnsignedShortLE(i10);
    }

    public boolean hasArray() {
        return false;
    }

    public boolean hasMemoryAddress() {
        return false;
    }

    public int hashCode() {
        throw reject();
    }

    public int indexOf(int i10, int i11, byte b10) {
        if (i10 == i11) {
            return -1;
        }
        if (Math.max(i10, i11) <= this.buffer.writerIndex()) {
            return this.buffer.indexOf(i10, i11, b10);
        }
        throw REPLAY;
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.internalNioBuffer(i10, i11);
    }

    public boolean isDirect() {
        return this.buffer.isDirect();
    }

    public boolean isReadOnly() {
        return false;
    }

    public boolean isReadable() {
        return !this.terminated || this.buffer.isReadable();
    }

    public boolean isReadable(int i10) {
        return !this.terminated || this.buffer.isReadable(i10);
    }

    public boolean isWritable() {
        return false;
    }

    public boolean isWritable(int i10) {
        return false;
    }

    public ByteBuf markReaderIndex() {
        this.buffer.markReaderIndex();
        return this;
    }

    public ByteBuf markWriterIndex() {
        throw reject();
    }

    public int maxCapacity() {
        return capacity();
    }

    public int maxWritableBytes() {
        return 0;
    }

    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    public ByteBuffer nioBuffer() {
        throw reject();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.nioBuffer(i10, i11);
    }

    public int nioBufferCount() {
        return this.buffer.nioBufferCount();
    }

    public ByteBuffer[] nioBuffers() {
        throw reject();
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.nioBuffers(i10, i11);
    }

    public ByteBuf order(ByteOrder byteOrder) {
        if (ObjectUtil.checkNotNull(byteOrder, "endianness") == order()) {
            return this;
        }
        SwappedByteBuf swappedByteBuf = this.swapped;
        if (swappedByteBuf != null) {
            return swappedByteBuf;
        }
        SwappedByteBuf swappedByteBuf2 = new SwappedByteBuf(this);
        this.swapped = swappedByteBuf2;
        return swappedByteBuf2;
    }

    public ByteOrder order() {
        return this.buffer.order();
    }

    public boolean readBoolean() {
        checkReadableBytes(1);
        return this.buffer.readBoolean();
    }

    public byte readByte() {
        checkReadableBytes(1);
        return this.buffer.readByte();
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) {
        throw reject();
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) {
        throw reject();
    }

    public ByteBuf readBytes(int i10) {
        checkReadableBytes(i10);
        return this.buffer.readBytes(i10);
    }

    public ByteBuf readBytes(ByteBuf byteBuf) {
        checkReadableBytes(byteBuf.writableBytes());
        this.buffer.readBytes(byteBuf);
        return this;
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10) {
        throw reject();
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        checkReadableBytes(i11);
        this.buffer.readBytes(byteBuf, i10, i11);
        return this;
    }

    public ByteBuf readBytes(OutputStream outputStream, int i10) {
        throw reject();
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        throw reject();
    }

    public ByteBuf readBytes(byte[] bArr) {
        checkReadableBytes(bArr.length);
        this.buffer.readBytes(bArr);
        return this;
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        checkReadableBytes(i11);
        this.buffer.readBytes(bArr, i10, i11);
        return this;
    }

    public char readChar() {
        checkReadableBytes(2);
        return this.buffer.readChar();
    }

    public CharSequence readCharSequence(int i10, Charset charset) {
        checkReadableBytes(i10);
        return this.buffer.readCharSequence(i10, charset);
    }

    public double readDouble() {
        checkReadableBytes(8);
        return this.buffer.readDouble();
    }

    public float readFloat() {
        checkReadableBytes(4);
        return this.buffer.readFloat();
    }

    public int readInt() {
        checkReadableBytes(4);
        return this.buffer.readInt();
    }

    public int readIntLE() {
        checkReadableBytes(4);
        return this.buffer.readIntLE();
    }

    public long readLong() {
        checkReadableBytes(8);
        return this.buffer.readLong();
    }

    public long readLongLE() {
        checkReadableBytes(8);
        return this.buffer.readLongLE();
    }

    public int readMedium() {
        checkReadableBytes(3);
        return this.buffer.readMedium();
    }

    public int readMediumLE() {
        checkReadableBytes(3);
        return this.buffer.readMediumLE();
    }

    public ByteBuf readRetainedSlice(int i10) {
        checkReadableBytes(i10);
        return this.buffer.readRetainedSlice(i10);
    }

    public short readShort() {
        checkReadableBytes(2);
        return this.buffer.readShort();
    }

    public short readShortLE() {
        checkReadableBytes(2);
        return this.buffer.readShortLE();
    }

    public ByteBuf readSlice(int i10) {
        checkReadableBytes(i10);
        return this.buffer.readSlice(i10);
    }

    public short readUnsignedByte() {
        checkReadableBytes(1);
        return this.buffer.readUnsignedByte();
    }

    public long readUnsignedInt() {
        checkReadableBytes(4);
        return this.buffer.readUnsignedInt();
    }

    public long readUnsignedIntLE() {
        checkReadableBytes(4);
        return this.buffer.readUnsignedIntLE();
    }

    public int readUnsignedMedium() {
        checkReadableBytes(3);
        return this.buffer.readUnsignedMedium();
    }

    public int readUnsignedMediumLE() {
        checkReadableBytes(3);
        return this.buffer.readUnsignedMediumLE();
    }

    public int readUnsignedShort() {
        checkReadableBytes(2);
        return this.buffer.readUnsignedShort();
    }

    public int readUnsignedShortLE() {
        checkReadableBytes(2);
        return this.buffer.readUnsignedShortLE();
    }

    public int readableBytes() {
        return this.terminated ? this.buffer.readableBytes() : Integer.MAX_VALUE - this.buffer.readerIndex();
    }

    public int readerIndex() {
        return this.buffer.readerIndex();
    }

    public ByteBuf readerIndex(int i10) {
        this.buffer.readerIndex(i10);
        return this;
    }

    public int refCnt() {
        return this.buffer.refCnt();
    }

    public boolean release() {
        throw reject();
    }

    public boolean release(int i10) {
        throw reject();
    }

    public ByteBuf resetReaderIndex() {
        this.buffer.resetReaderIndex();
        return this;
    }

    public ByteBuf resetWriterIndex() {
        throw reject();
    }

    public ByteBuf retain() {
        throw reject();
    }

    public ByteBuf retain(int i10) {
        throw reject();
    }

    public ByteBuf retainedDuplicate() {
        throw reject();
    }

    public ByteBuf retainedSlice() {
        throw reject();
    }

    public ByteBuf retainedSlice(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.retainedSlice(i10, i11);
    }

    public ByteBuf setBoolean(int i10, boolean z10) {
        throw reject();
    }

    public ByteBuf setByte(int i10, int i11) {
        throw reject();
    }

    public int setBytes(int i10, InputStream inputStream, int i11) {
        throw reject();
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        throw reject();
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, byte[] bArr) {
        throw reject();
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        throw reject();
    }

    public ByteBuf setChar(int i10, int i11) {
        throw reject();
    }

    public int setCharSequence(int i10, CharSequence charSequence, Charset charset) {
        throw reject();
    }

    /* access modifiers changed from: package-private */
    public void setCumulation(ByteBuf byteBuf) {
        this.buffer = byteBuf;
    }

    public ByteBuf setDouble(int i10, double d10) {
        throw reject();
    }

    public ByteBuf setFloat(int i10, float f10) {
        throw reject();
    }

    public ByteBuf setIndex(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setInt(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setIntLE(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setLong(int i10, long j10) {
        throw reject();
    }

    public ByteBuf setLongLE(int i10, long j10) {
        throw reject();
    }

    public ByteBuf setMedium(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setShort(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setShortLE(int i10, int i11) {
        throw reject();
    }

    public ByteBuf setZero(int i10, int i11) {
        throw reject();
    }

    public ByteBuf skipBytes(int i10) {
        checkReadableBytes(i10);
        this.buffer.skipBytes(i10);
        return this;
    }

    public ByteBuf slice() {
        throw reject();
    }

    public ByteBuf slice(int i10, int i11) {
        checkIndex(i10, i11);
        return this.buffer.slice(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void terminate() {
        this.terminated = true;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + '(' + "ridx=" + readerIndex() + ", widx=" + writerIndex() + ')';
    }

    public String toString(int i10, int i11, Charset charset) {
        checkIndex(i10, i11);
        return this.buffer.toString(i10, i11, charset);
    }

    public String toString(Charset charset) {
        throw reject();
    }

    public ByteBuf touch() {
        this.buffer.touch();
        return this;
    }

    public ByteBuf touch(Object obj) {
        this.buffer.touch(obj);
        return this;
    }

    public ByteBuf unwrap() {
        throw reject();
    }

    public int writableBytes() {
        return 0;
    }

    public ByteBuf writeBoolean(boolean z10) {
        throw reject();
    }

    public ByteBuf writeByte(int i10) {
        throw reject();
    }

    public int writeBytes(InputStream inputStream, int i10) {
        throw reject();
    }

    public int writeBytes(FileChannel fileChannel, long j10, int i10) {
        throw reject();
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i10) {
        throw reject();
    }

    public ByteBuf writeBytes(ByteBuf byteBuf) {
        throw reject();
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        throw reject();
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        throw reject();
    }

    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        throw reject();
    }

    public ByteBuf writeBytes(byte[] bArr) {
        throw reject();
    }

    public ByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        throw reject();
    }

    public ByteBuf writeChar(int i10) {
        throw reject();
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        throw reject();
    }

    public ByteBuf writeDouble(double d10) {
        throw reject();
    }

    public ByteBuf writeFloat(float f10) {
        throw reject();
    }

    public ByteBuf writeInt(int i10) {
        throw reject();
    }

    public ByteBuf writeIntLE(int i10) {
        throw reject();
    }

    public ByteBuf writeLong(long j10) {
        throw reject();
    }

    public ByteBuf writeLongLE(long j10) {
        throw reject();
    }

    public ByteBuf writeMedium(int i10) {
        throw reject();
    }

    public ByteBuf writeMediumLE(int i10) {
        throw reject();
    }

    public ByteBuf writeShort(int i10) {
        throw reject();
    }

    public ByteBuf writeShortLE(int i10) {
        throw reject();
    }

    public ByteBuf writeZero(int i10) {
        throw reject();
    }

    public int writerIndex() {
        return this.buffer.writerIndex();
    }

    public ByteBuf writerIndex(int i10) {
        throw reject();
    }
}
