package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

public final class EmptyByteBuf extends ByteBuf {
    private static final ByteBuffer EMPTY_BYTE_BUFFER;
    private static final long EMPTY_BYTE_BUFFER_ADDRESS;
    static final int EMPTY_BYTE_BUF_HASH_CODE = 1;
    private final ByteBufAllocator alloc;
    private final ByteOrder order;
    private final String str;
    private EmptyByteBuf swapped;

    static {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(0);
        EMPTY_BYTE_BUFFER = allocateDirect;
        long j10 = 0;
        try {
            if (PlatformDependent.hasUnsafe()) {
                j10 = PlatformDependent.directBufferAddress(allocateDirect);
            }
        } catch (Throwable unused) {
        }
        EMPTY_BYTE_BUFFER_ADDRESS = j10;
    }

    public EmptyByteBuf(ByteBufAllocator byteBufAllocator) {
        this(byteBufAllocator, ByteOrder.BIG_ENDIAN);
    }

    private EmptyByteBuf(ByteBufAllocator byteBufAllocator, ByteOrder byteOrder) {
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        this.order = byteOrder;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append(byteOrder == ByteOrder.BIG_ENDIAN ? "BE" : "LE");
        this.str = sb2.toString();
    }

    private ByteBuf checkIndex(int i10) {
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    private ByteBuf checkIndex(int i10, int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "length");
        if (i10 == 0 && i11 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    private ByteBuf checkLength(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "length");
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    public byte[] array() {
        return EmptyArrays.EMPTY_BYTES;
    }

    public int arrayOffset() {
        return 0;
    }

    public ByteBuf asReadOnly() {
        return Unpooled.unmodifiableBuffer((ByteBuf) this);
    }

    public int bytesBefore(byte b10) {
        return -1;
    }

    public int bytesBefore(int i10, byte b10) {
        checkLength(i10);
        return -1;
    }

    public int bytesBefore(int i10, int i11, byte b10) {
        checkIndex(i10, i11);
        return -1;
    }

    public int capacity() {
        return 0;
    }

    public ByteBuf capacity(int i10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf clear() {
        return this;
    }

    public int compareTo(ByteBuf byteBuf) {
        return byteBuf.isReadable() ? -1 : 0;
    }

    public ByteBuf copy() {
        return this;
    }

    public ByteBuf copy(int i10, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf discardReadBytes() {
        return this;
    }

    public ByteBuf discardSomeReadBytes() {
        return this;
    }

    public ByteBuf duplicate() {
        return this;
    }

    public int ensureWritable(int i10, boolean z10) {
        ObjectUtil.checkPositiveOrZero(i10, "minWritableBytes");
        return i10 == 0 ? 0 : 1;
    }

    public ByteBuf ensureWritable(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "minWritableBytes");
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ByteBuf) && !((ByteBuf) obj).isReadable();
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        checkIndex(i10, i11);
        return -1;
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        return -1;
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        checkIndex(i10, i11);
        return -1;
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        return -1;
    }

    public boolean getBoolean(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public byte getByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        checkIndex(i10, i11);
        return 0;
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) {
        checkIndex(i10, i11);
        return 0;
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf) {
        return checkIndex(i10, byteBuf.writableBytes());
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        return checkIndex(i10, i12);
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        return checkIndex(i10, byteBuffer.remaining());
    }

    public ByteBuf getBytes(int i10, byte[] bArr) {
        return checkIndex(i10, bArr.length);
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        return checkIndex(i10, i12);
    }

    public char getChar(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public CharSequence getCharSequence(int i10, int i11, Charset charset) {
        checkIndex(i10, i11);
        return null;
    }

    public double getDouble(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public float getFloat(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getIntLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public long getLong(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public long getLongLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getMedium(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getMediumLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public short getShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public short getShortLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public short getUnsignedByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public long getUnsignedInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public long getUnsignedIntLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getUnsignedMedium(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getUnsignedMediumLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getUnsignedShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int getUnsignedShortLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public boolean hasArray() {
        return true;
    }

    public boolean hasMemoryAddress() {
        return EMPTY_BYTE_BUFFER_ADDRESS != 0;
    }

    public int hashCode() {
        return 1;
    }

    public int indexOf(int i10, int i11, byte b10) {
        checkIndex(i10);
        checkIndex(i11);
        return -1;
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return EMPTY_BYTE_BUFFER;
    }

    public boolean isContiguous() {
        return true;
    }

    public boolean isDirect() {
        return true;
    }

    public boolean isReadOnly() {
        return false;
    }

    public boolean isReadable() {
        return false;
    }

    public boolean isReadable(int i10) {
        return false;
    }

    public boolean isWritable() {
        return false;
    }

    public boolean isWritable(int i10) {
        return false;
    }

    public ByteBuf markReaderIndex() {
        return this;
    }

    public ByteBuf markWriterIndex() {
        return this;
    }

    public int maxCapacity() {
        return 0;
    }

    public int maxWritableBytes() {
        return 0;
    }

    public long memoryAddress() {
        if (hasMemoryAddress()) {
            return EMPTY_BYTE_BUFFER_ADDRESS;
        }
        throw new UnsupportedOperationException();
    }

    public ByteBuffer nioBuffer() {
        return EMPTY_BYTE_BUFFER;
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return nioBuffer();
    }

    public int nioBufferCount() {
        return 1;
    }

    public ByteBuffer[] nioBuffers() {
        return new ByteBuffer[]{EMPTY_BYTE_BUFFER};
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        checkIndex(i10, i11);
        return nioBuffers();
    }

    public ByteBuf order(ByteOrder byteOrder) {
        if (ObjectUtil.checkNotNull(byteOrder, "endianness") == order()) {
            return this;
        }
        EmptyByteBuf emptyByteBuf = this.swapped;
        if (emptyByteBuf != null) {
            return emptyByteBuf;
        }
        EmptyByteBuf emptyByteBuf2 = new EmptyByteBuf(alloc(), byteOrder);
        this.swapped = emptyByteBuf2;
        return emptyByteBuf2;
    }

    public ByteOrder order() {
        return this.order;
    }

    public boolean readBoolean() {
        throw new IndexOutOfBoundsException();
    }

    public byte readByte() {
        throw new IndexOutOfBoundsException();
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) {
        checkLength(i10);
        return 0;
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) {
        checkLength(i10);
        return 0;
    }

    public ByteBuf readBytes(int i10) {
        return checkLength(i10);
    }

    public ByteBuf readBytes(ByteBuf byteBuf) {
        return checkLength(byteBuf.writableBytes());
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10) {
        return checkLength(i10);
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        return checkLength(i11);
    }

    public ByteBuf readBytes(OutputStream outputStream, int i10) {
        return checkLength(i10);
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        return checkLength(byteBuffer.remaining());
    }

    public ByteBuf readBytes(byte[] bArr) {
        return checkLength(bArr.length);
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        return checkLength(i11);
    }

    public char readChar() {
        throw new IndexOutOfBoundsException();
    }

    public CharSequence readCharSequence(int i10, Charset charset) {
        checkLength(i10);
        return "";
    }

    public double readDouble() {
        throw new IndexOutOfBoundsException();
    }

    public float readFloat() {
        throw new IndexOutOfBoundsException();
    }

    public int readInt() {
        throw new IndexOutOfBoundsException();
    }

    public int readIntLE() {
        throw new IndexOutOfBoundsException();
    }

    public long readLong() {
        throw new IndexOutOfBoundsException();
    }

    public long readLongLE() {
        throw new IndexOutOfBoundsException();
    }

    public int readMedium() {
        throw new IndexOutOfBoundsException();
    }

    public int readMediumLE() {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf readRetainedSlice(int i10) {
        return checkLength(i10);
    }

    public short readShort() {
        throw new IndexOutOfBoundsException();
    }

    public short readShortLE() {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf readSlice(int i10) {
        return checkLength(i10);
    }

    public short readUnsignedByte() {
        throw new IndexOutOfBoundsException();
    }

    public long readUnsignedInt() {
        throw new IndexOutOfBoundsException();
    }

    public long readUnsignedIntLE() {
        throw new IndexOutOfBoundsException();
    }

    public int readUnsignedMedium() {
        throw new IndexOutOfBoundsException();
    }

    public int readUnsignedMediumLE() {
        throw new IndexOutOfBoundsException();
    }

    public int readUnsignedShort() {
        throw new IndexOutOfBoundsException();
    }

    public int readUnsignedShortLE() {
        throw new IndexOutOfBoundsException();
    }

    public int readableBytes() {
        return 0;
    }

    public int readerIndex() {
        return 0;
    }

    public ByteBuf readerIndex(int i10) {
        return checkIndex(i10);
    }

    public int refCnt() {
        return 1;
    }

    public boolean release() {
        return false;
    }

    public boolean release(int i10) {
        return false;
    }

    public ByteBuf resetReaderIndex() {
        return this;
    }

    public ByteBuf resetWriterIndex() {
        return this;
    }

    public ByteBuf retain() {
        return this;
    }

    public ByteBuf retain(int i10) {
        return this;
    }

    public ByteBuf retainedDuplicate() {
        return this;
    }

    public ByteBuf retainedSlice() {
        return this;
    }

    public ByteBuf retainedSlice(int i10, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf setBoolean(int i10, boolean z10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setByte(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public int setBytes(int i10, InputStream inputStream, int i11) {
        checkIndex(i10, i11);
        return 0;
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        checkIndex(i10, i11);
        return 0;
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) {
        checkIndex(i10, i11);
        return 0;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        return checkIndex(i10, i12);
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        return checkIndex(i10, byteBuffer.remaining());
    }

    public ByteBuf setBytes(int i10, byte[] bArr) {
        return checkIndex(i10, bArr.length);
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        return checkIndex(i10, i12);
    }

    public ByteBuf setChar(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public int setCharSequence(int i10, CharSequence charSequence, Charset charset) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setDouble(int i10, double d10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setFloat(int i10, float f10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setIndex(int i10, int i11) {
        checkIndex(i10);
        checkIndex(i11);
        return this;
    }

    public ByteBuf setInt(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setIntLE(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setLong(int i10, long j10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setLongLE(int i10, long j10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setMedium(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setShort(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setShortLE(int i10, int i11) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf setZero(int i10, int i11) {
        return checkIndex(i10, i11);
    }

    public ByteBuf skipBytes(int i10) {
        return checkLength(i10);
    }

    public ByteBuf slice() {
        return this;
    }

    public ByteBuf slice(int i10, int i11) {
        return checkIndex(i10, i11);
    }

    public String toString() {
        return this.str;
    }

    public String toString(int i10, int i11, Charset charset) {
        checkIndex(i10, i11);
        return toString(charset);
    }

    public String toString(Charset charset) {
        return "";
    }

    public ByteBuf touch() {
        return this;
    }

    public ByteBuf touch(Object obj) {
        return this;
    }

    public ByteBuf unwrap() {
        return null;
    }

    public int writableBytes() {
        return 0;
    }

    public ByteBuf writeBoolean(boolean z10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeByte(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int writeBytes(InputStream inputStream, int i10) {
        checkLength(i10);
        return 0;
    }

    public int writeBytes(FileChannel fileChannel, long j10, int i10) {
        checkLength(i10);
        return 0;
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i10) {
        checkLength(i10);
        return 0;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf) {
        return checkLength(byteBuf.readableBytes());
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        return checkLength(i10);
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        return checkLength(i11);
    }

    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        return checkLength(byteBuffer.remaining());
    }

    public ByteBuf writeBytes(byte[] bArr) {
        return checkLength(bArr.length);
    }

    public ByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        return checkLength(i11);
    }

    public ByteBuf writeChar(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeDouble(double d10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeFloat(float f10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeInt(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeIntLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeLong(long j10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeLongLE(long j10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeMedium(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeMediumLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeShort(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeShortLE(int i10) {
        throw new IndexOutOfBoundsException();
    }

    public ByteBuf writeZero(int i10) {
        return checkLength(i10);
    }

    public int writerIndex() {
        return 0;
    }

    public ByteBuf writerIndex(int i10) {
        return checkIndex(i10);
    }
}
