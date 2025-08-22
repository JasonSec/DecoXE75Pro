package io.netty.buffer;

import i.c;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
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

public abstract class AbstractByteBuf extends ByteBuf {
    private static final String LEGACY_PROP_CHECK_ACCESSIBLE = "io.netty.buffer.bytebuf.checkAccessible";
    private static final String PROP_CHECK_ACCESSIBLE = "io.netty.buffer.checkAccessible";
    private static final String PROP_CHECK_BOUNDS = "io.netty.buffer.checkBounds";
    static final boolean checkAccessible = (SystemPropertyUtil.contains(PROP_CHECK_ACCESSIBLE) ? SystemPropertyUtil.getBoolean(PROP_CHECK_ACCESSIBLE, true) : SystemPropertyUtil.getBoolean(LEGACY_PROP_CHECK_ACCESSIBLE, true));
    private static final boolean checkBounds;
    static final ResourceLeakDetector<ByteBuf> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ByteBuf.class);
    private static final InternalLogger logger;
    private int markedReaderIndex;
    private int markedWriterIndex;
    private int maxCapacity;
    int readerIndex;
    int writerIndex;

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) AbstractByteBuf.class);
        logger = instance;
        boolean z10 = SystemPropertyUtil.getBoolean(PROP_CHECK_BOUNDS, true);
        checkBounds = z10;
        if (instance.isDebugEnabled()) {
            instance.debug("-D{}: {}", PROP_CHECK_ACCESSIBLE, Boolean.valueOf(checkAccessible));
            instance.debug("-D{}: {}", PROP_CHECK_BOUNDS, Boolean.valueOf(z10));
        }
    }

    protected AbstractByteBuf(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "maxCapacity");
        this.maxCapacity = i10;
    }

    private static void checkIndexBounds(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i11 || i11 > i12) {
            throw new IndexOutOfBoundsException(String.format("readerIndex: %d, writerIndex: %d (expected: 0 <= readerIndex <= writerIndex <= capacity(%d))", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)}));
        }
    }

    private static void checkRangeBounds(String str, int i10, int i11, int i12) {
        if (MathUtil.isOutOfBounds(i10, i11, i12)) {
            throw new IndexOutOfBoundsException(String.format("%s: %d, length: %d (expected: range(0, %d))", new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)}));
        }
    }

    private static void checkReadableBounds(ByteBuf byteBuf, int i10) {
        if (i10 > byteBuf.readableBytes()) {
            throw new IndexOutOfBoundsException(String.format("length(%d) exceeds src.readableBytes(%d) where src is: %s", new Object[]{Integer.valueOf(i10), Integer.valueOf(byteBuf.readableBytes()), byteBuf}));
        }
    }

    private void checkReadableBytes0(int i10) {
        ensureAccessible();
        if (checkBounds && this.readerIndex > this.writerIndex - i10) {
            throw new IndexOutOfBoundsException(String.format("readerIndex(%d) + length(%d) exceeds writerIndex(%d): %s", new Object[]{Integer.valueOf(this.readerIndex), Integer.valueOf(i10), Integer.valueOf(this.writerIndex), this}));
        }
    }

    private int setCharSequence0(int i10, CharSequence charSequence, Charset charset, boolean z10) {
        if (charset.equals(CharsetUtil.UTF_8)) {
            int utf8MaxBytes = ByteBufUtil.utf8MaxBytes(charSequence);
            if (z10) {
                ensureWritable0(utf8MaxBytes);
                checkIndex0(i10, utf8MaxBytes);
            } else {
                checkIndex(i10, utf8MaxBytes);
            }
            return ByteBufUtil.writeUtf8(this, i10, utf8MaxBytes, charSequence, charSequence.length());
        } else if (charset.equals(CharsetUtil.US_ASCII) || charset.equals(CharsetUtil.ISO_8859_1)) {
            int length = charSequence.length();
            if (z10) {
                ensureWritable0(length);
                checkIndex0(i10, length);
            } else {
                checkIndex(i10, length);
            }
            return ByteBufUtil.writeAscii(this, i10, charSequence, length);
        } else {
            byte[] bytes = charSequence.toString().getBytes(charset);
            if (z10) {
                ensureWritable0(bytes.length);
            }
            setBytes(i10, bytes);
            return bytes.length;
        }
    }

    /* access modifiers changed from: protected */
    public abstract byte _getByte(int i10);

    /* access modifiers changed from: protected */
    public abstract int _getInt(int i10);

    /* access modifiers changed from: protected */
    public abstract int _getIntLE(int i10);

    /* access modifiers changed from: protected */
    public abstract long _getLong(int i10);

    /* access modifiers changed from: protected */
    public abstract long _getLongLE(int i10);

    /* access modifiers changed from: protected */
    public abstract short _getShort(int i10);

    /* access modifiers changed from: protected */
    public abstract short _getShortLE(int i10);

    /* access modifiers changed from: protected */
    public abstract int _getUnsignedMedium(int i10);

    /* access modifiers changed from: protected */
    public abstract int _getUnsignedMediumLE(int i10);

    /* access modifiers changed from: protected */
    public abstract void _setByte(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setInt(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setIntLE(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setLong(int i10, long j10);

    /* access modifiers changed from: protected */
    public abstract void _setLongLE(int i10, long j10);

    /* access modifiers changed from: protected */
    public abstract void _setMedium(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setMediumLE(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setShort(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void _setShortLE(int i10, int i11);

    /* access modifiers changed from: protected */
    public final void adjustMarkers(int i10) {
        int i11;
        int i12 = this.markedReaderIndex;
        if (i12 <= i10) {
            i11 = 0;
            this.markedReaderIndex = 0;
            int i13 = this.markedWriterIndex;
            if (i13 > i10) {
                this.markedWriterIndex = i13 - i10;
                return;
            }
        } else {
            this.markedReaderIndex = i12 - i10;
            i11 = this.markedWriterIndex - i10;
        }
        this.markedWriterIndex = i11;
    }

    public ByteBuf asReadOnly() {
        return isReadOnly() ? this : Unpooled.unmodifiableBuffer((ByteBuf) this);
    }

    public int bytesBefore(byte b10) {
        return bytesBefore(readerIndex(), readableBytes(), b10);
    }

    public int bytesBefore(int i10, byte b10) {
        checkReadableBytes(i10);
        return bytesBefore(readerIndex(), i10, b10);
    }

    public int bytesBefore(int i10, int i11, byte b10) {
        int indexOf = indexOf(i10, i11 + i10, b10);
        if (indexOf < 0) {
            return -1;
        }
        return indexOf - i10;
    }

    /* access modifiers changed from: protected */
    public final void checkDstIndex(int i10, int i11, int i12) {
        checkReadableBytes(i10);
        if (checkBounds) {
            checkRangeBounds("dstIndex", i11, i10, i12);
        }
    }

    /* access modifiers changed from: protected */
    public final void checkDstIndex(int i10, int i11, int i12, int i13) {
        checkIndex(i10, i11);
        if (checkBounds) {
            checkRangeBounds("dstIndex", i12, i11, i13);
        }
    }

    /* access modifiers changed from: protected */
    public final void checkIndex(int i10) {
        checkIndex(i10, 1);
    }

    /* access modifiers changed from: protected */
    public final void checkIndex(int i10, int i11) {
        ensureAccessible();
        checkIndex0(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final void checkIndex0(int i10, int i11) {
        if (checkBounds) {
            checkRangeBounds("index", i10, i11, capacity());
        }
    }

    /* access modifiers changed from: protected */
    public final void checkNewCapacity(int i10) {
        ensureAccessible();
        if (!checkBounds) {
            return;
        }
        if (i10 < 0 || i10 > maxCapacity()) {
            throw new IllegalArgumentException("newCapacity: " + i10 + " (expected: 0-" + maxCapacity() + ')');
        }
    }

    /* access modifiers changed from: protected */
    public final void checkReadableBytes(int i10) {
        checkReadableBytes0(ObjectUtil.checkPositiveOrZero(i10, "minimumReadableBytes"));
    }

    /* access modifiers changed from: protected */
    public final void checkSrcIndex(int i10, int i11, int i12, int i13) {
        checkIndex(i10, i11);
        if (checkBounds) {
            checkRangeBounds("srcIndex", i12, i11, i13);
        }
    }

    public ByteBuf clear() {
        this.writerIndex = 0;
        this.readerIndex = 0;
        return this;
    }

    public int compareTo(ByteBuf byteBuf) {
        return ByteBufUtil.compare(this, byteBuf);
    }

    public ByteBuf copy() {
        return copy(this.readerIndex, readableBytes());
    }

    /* access modifiers changed from: package-private */
    public final void discardMarks() {
        this.markedWriterIndex = 0;
        this.markedReaderIndex = 0;
    }

    public ByteBuf discardReadBytes() {
        int i10 = this.readerIndex;
        if (i10 == 0) {
            ensureAccessible();
            return this;
        }
        int i11 = this.writerIndex;
        if (i10 != i11) {
            setBytes(0, (ByteBuf) this, i10, i11 - i10);
            int i12 = this.writerIndex;
            int i13 = this.readerIndex;
            this.writerIndex = i12 - i13;
            adjustMarkers(i13);
            this.readerIndex = 0;
        } else {
            ensureAccessible();
            adjustMarkers(this.readerIndex);
            this.readerIndex = 0;
            this.writerIndex = 0;
        }
        return this;
    }

    public ByteBuf discardSomeReadBytes() {
        int i10 = this.readerIndex;
        if (i10 > 0) {
            if (i10 == this.writerIndex) {
                ensureAccessible();
                adjustMarkers(this.readerIndex);
                this.readerIndex = 0;
                this.writerIndex = 0;
                return this;
            } else if (i10 >= (capacity() >>> 1)) {
                int i11 = this.readerIndex;
                setBytes(0, (ByteBuf) this, i11, this.writerIndex - i11);
                int i12 = this.writerIndex;
                int i13 = this.readerIndex;
                this.writerIndex = i12 - i13;
                adjustMarkers(i13);
                this.readerIndex = 0;
                return this;
            }
        }
        ensureAccessible();
        return this;
    }

    public ByteBuf duplicate() {
        ensureAccessible();
        return new UnpooledDuplicatedByteBuf(this);
    }

    /* access modifiers changed from: protected */
    public final void ensureAccessible() {
        if (checkAccessible && !isAccessible()) {
            throw new IllegalReferenceCountException(0);
        }
    }

    public int ensureWritable(int i10, boolean z10) {
        ensureAccessible();
        ObjectUtil.checkPositiveOrZero(i10, "minWritableBytes");
        if (i10 <= writableBytes()) {
            return 0;
        }
        int maxCapacity2 = maxCapacity();
        int writerIndex2 = writerIndex();
        if (i10 <= maxCapacity2 - writerIndex2) {
            int maxFastWritableBytes = maxFastWritableBytes();
            capacity(maxFastWritableBytes >= i10 ? writerIndex2 + maxFastWritableBytes : alloc().calculateNewCapacity(writerIndex2 + i10, maxCapacity2));
            return 2;
        } else if (!z10 || capacity() == maxCapacity2) {
            return 1;
        } else {
            capacity(maxCapacity2);
            return 3;
        }
    }

    public ByteBuf ensureWritable(int i10) {
        ensureWritable0(ObjectUtil.checkPositiveOrZero(i10, "minWritableBytes"));
        return this;
    }

    /* access modifiers changed from: package-private */
    public final void ensureWritable0(int i10) {
        int writerIndex2 = writerIndex();
        int i11 = writerIndex2 + i10;
        if ((i11 >= 0) && (i11 <= capacity())) {
            ensureAccessible();
        } else if (!checkBounds || (i11 >= 0 && i11 <= this.maxCapacity)) {
            int maxFastWritableBytes = maxFastWritableBytes();
            capacity(maxFastWritableBytes >= i10 ? writerIndex2 + maxFastWritableBytes : alloc().calculateNewCapacity(i11, this.maxCapacity));
        } else {
            ensureAccessible();
            throw new IndexOutOfBoundsException(String.format("writerIndex(%d) + minWritableBytes(%d) exceeds maxCapacity(%d): %s", new Object[]{Integer.valueOf(writerIndex2), Integer.valueOf(i10), Integer.valueOf(this.maxCapacity), this}));
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ByteBuf) && ByteBufUtil.equals(this, (ByteBuf) obj);
    }

    public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
        checkIndex(i10, i11);
        try {
            return forEachByteAsc0(i10, i11 + i10, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteAsc0(this.readerIndex, this.writerIndex, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    /* access modifiers changed from: package-private */
    public int forEachByteAsc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        while (i10 < i11) {
            if (!byteProcessor.process(_getByte(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
        checkIndex(i10, i11);
        try {
            return forEachByteDesc0((i11 + i10) - 1, i10, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteDesc0(this.writerIndex - 1, this.readerIndex, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    /* access modifiers changed from: package-private */
    public int forEachByteDesc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        while (i10 >= i11) {
            if (!byteProcessor.process(_getByte(i10))) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    public boolean getBoolean(int i10) {
        return getByte(i10) != 0;
    }

    public byte getByte(int i10) {
        checkIndex(i10);
        return _getByte(i10);
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf) {
        getBytes(i10, byteBuf, byteBuf.writableBytes());
        return this;
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        getBytes(i10, byteBuf, byteBuf.writerIndex(), i11);
        byteBuf.writerIndex(byteBuf.writerIndex() + i11);
        return this;
    }

    public ByteBuf getBytes(int i10, byte[] bArr) {
        getBytes(i10, bArr, 0, bArr.length);
        return this;
    }

    public char getChar(int i10) {
        return (char) getShort(i10);
    }

    public CharSequence getCharSequence(int i10, int i11, Charset charset) {
        return (CharsetUtil.US_ASCII.equals(charset) || CharsetUtil.ISO_8859_1.equals(charset)) ? new AsciiString(ByteBufUtil.getBytes(this, i10, i11, true), false) : toString(i10, i11, charset);
    }

    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    public int getInt(int i10) {
        checkIndex(i10, 4);
        return _getInt(i10);
    }

    public int getIntLE(int i10) {
        checkIndex(i10, 4);
        return _getIntLE(i10);
    }

    public long getLong(int i10) {
        checkIndex(i10, 8);
        return _getLong(i10);
    }

    public long getLongLE(int i10) {
        checkIndex(i10, 8);
        return _getLongLE(i10);
    }

    public int getMedium(int i10) {
        int unsignedMedium = getUnsignedMedium(i10);
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | -16777216 : unsignedMedium;
    }

    public int getMediumLE(int i10) {
        int unsignedMediumLE = getUnsignedMediumLE(i10);
        return (8388608 & unsignedMediumLE) != 0 ? unsignedMediumLE | -16777216 : unsignedMediumLE;
    }

    public short getShort(int i10) {
        checkIndex(i10, 2);
        return _getShort(i10);
    }

    public short getShortLE(int i10) {
        checkIndex(i10, 2);
        return _getShortLE(i10);
    }

    public short getUnsignedByte(int i10) {
        return (short) (getByte(i10) & 255);
    }

    public long getUnsignedInt(int i10) {
        return ((long) getInt(i10)) & 4294967295L;
    }

    public long getUnsignedIntLE(int i10) {
        return ((long) getIntLE(i10)) & 4294967295L;
    }

    public int getUnsignedMedium(int i10) {
        checkIndex(i10, 3);
        return _getUnsignedMedium(i10);
    }

    public int getUnsignedMediumLE(int i10) {
        checkIndex(i10, 3);
        return _getUnsignedMediumLE(i10);
    }

    public int getUnsignedShort(int i10) {
        return getShort(i10) & z0.f92958d;
    }

    public int getUnsignedShortLE(int i10) {
        return getShortLE(i10) & z0.f92958d;
    }

    public int hashCode() {
        return ByteBufUtil.hashCode(this);
    }

    public int indexOf(int i10, int i11, byte b10) {
        return i10 <= i11 ? ByteBufUtil.firstIndexOf(this, i10, i11, b10) : ByteBufUtil.lastIndexOf(this, i10, i11, b10);
    }

    public boolean isReadOnly() {
        return false;
    }

    public boolean isReadable() {
        return this.writerIndex > this.readerIndex;
    }

    public boolean isReadable(int i10) {
        return this.writerIndex - this.readerIndex >= i10;
    }

    public boolean isWritable() {
        return capacity() > this.writerIndex;
    }

    public boolean isWritable(int i10) {
        return capacity() - this.writerIndex >= i10;
    }

    public ByteBuf markReaderIndex() {
        this.markedReaderIndex = this.readerIndex;
        return this;
    }

    public ByteBuf markWriterIndex() {
        this.markedWriterIndex = this.writerIndex;
        return this;
    }

    public int maxCapacity() {
        return this.maxCapacity;
    }

    /* access modifiers changed from: protected */
    public final void maxCapacity(int i10) {
        this.maxCapacity = i10;
    }

    public int maxWritableBytes() {
        return maxCapacity() - this.writerIndex;
    }

    /* access modifiers changed from: protected */
    public SwappedByteBuf newSwappedByteBuf() {
        return new SwappedByteBuf(this);
    }

    public ByteBuffer nioBuffer() {
        return nioBuffer(this.readerIndex, readableBytes());
    }

    public ByteBuffer[] nioBuffers() {
        return nioBuffers(this.readerIndex, readableBytes());
    }

    public ByteBuf order(ByteOrder byteOrder) {
        if (byteOrder == order()) {
            return this;
        }
        ObjectUtil.checkNotNull(byteOrder, "endianness");
        return newSwappedByteBuf();
    }

    public boolean readBoolean() {
        return readByte() != 0;
    }

    public byte readByte() {
        checkReadableBytes0(1);
        int i10 = this.readerIndex;
        byte _getByte = _getByte(i10);
        this.readerIndex = i10 + 1;
        return _getByte;
    }

    public int readBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        checkReadableBytes(i10);
        int bytes = getBytes(this.readerIndex, fileChannel, j10, i10);
        this.readerIndex += bytes;
        return bytes;
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        checkReadableBytes(i10);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i10);
        this.readerIndex += bytes;
        return bytes;
    }

    public ByteBuf readBytes(int i10) {
        checkReadableBytes(i10);
        if (i10 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBuf buffer = alloc().buffer(i10, this.maxCapacity);
        buffer.writeBytes((ByteBuf) this, this.readerIndex, i10);
        this.readerIndex += i10;
        return buffer;
    }

    public ByteBuf readBytes(ByteBuf byteBuf) {
        readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10) {
        if (!checkBounds || i10 <= byteBuf.writableBytes()) {
            readBytes(byteBuf, byteBuf.writerIndex(), i10);
            byteBuf.writerIndex(byteBuf.writerIndex() + i10);
            return this;
        }
        throw new IndexOutOfBoundsException(String.format("length(%d) exceeds dst.writableBytes(%d) where dst is: %s", new Object[]{Integer.valueOf(i10), Integer.valueOf(byteBuf.writableBytes()), byteBuf}));
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, byteBuf, i10, i11);
        this.readerIndex += i11;
        return this;
    }

    public ByteBuf readBytes(OutputStream outputStream, int i10) throws IOException {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, outputStream, i10);
        this.readerIndex += i10;
        return this;
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        checkReadableBytes(remaining);
        getBytes(this.readerIndex, byteBuffer);
        this.readerIndex += remaining;
        return this;
    }

    public ByteBuf readBytes(byte[] bArr) {
        readBytes(bArr, 0, bArr.length);
        return this;
    }

    public ByteBuf readBytes(byte[] bArr, int i10, int i11) {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, bArr, i10, i11);
        this.readerIndex += i11;
        return this;
    }

    public char readChar() {
        return (char) readShort();
    }

    public CharSequence readCharSequence(int i10, Charset charset) {
        CharSequence charSequence = getCharSequence(this.readerIndex, i10, charset);
        this.readerIndex += i10;
        return charSequence;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        checkReadableBytes0(4);
        int _getInt = _getInt(this.readerIndex);
        this.readerIndex += 4;
        return _getInt;
    }

    public int readIntLE() {
        checkReadableBytes0(4);
        int _getIntLE = _getIntLE(this.readerIndex);
        this.readerIndex += 4;
        return _getIntLE;
    }

    public long readLong() {
        checkReadableBytes0(8);
        long _getLong = _getLong(this.readerIndex);
        this.readerIndex += 8;
        return _getLong;
    }

    public long readLongLE() {
        checkReadableBytes0(8);
        long _getLongLE = _getLongLE(this.readerIndex);
        this.readerIndex += 8;
        return _getLongLE;
    }

    public int readMedium() {
        int readUnsignedMedium = readUnsignedMedium();
        return (8388608 & readUnsignedMedium) != 0 ? readUnsignedMedium | -16777216 : readUnsignedMedium;
    }

    public int readMediumLE() {
        int readUnsignedMediumLE = readUnsignedMediumLE();
        return (8388608 & readUnsignedMediumLE) != 0 ? readUnsignedMediumLE | -16777216 : readUnsignedMediumLE;
    }

    public ByteBuf readRetainedSlice(int i10) {
        checkReadableBytes(i10);
        ByteBuf retainedSlice = retainedSlice(this.readerIndex, i10);
        this.readerIndex += i10;
        return retainedSlice;
    }

    public short readShort() {
        checkReadableBytes0(2);
        short _getShort = _getShort(this.readerIndex);
        this.readerIndex += 2;
        return _getShort;
    }

    public short readShortLE() {
        checkReadableBytes0(2);
        short _getShortLE = _getShortLE(this.readerIndex);
        this.readerIndex += 2;
        return _getShortLE;
    }

    public ByteBuf readSlice(int i10) {
        checkReadableBytes(i10);
        ByteBuf slice = slice(this.readerIndex, i10);
        this.readerIndex += i10;
        return slice;
    }

    public short readUnsignedByte() {
        return (short) (readByte() & 255);
    }

    public long readUnsignedInt() {
        return ((long) readInt()) & 4294967295L;
    }

    public long readUnsignedIntLE() {
        return ((long) readIntLE()) & 4294967295L;
    }

    public int readUnsignedMedium() {
        checkReadableBytes0(3);
        int _getUnsignedMedium = _getUnsignedMedium(this.readerIndex);
        this.readerIndex += 3;
        return _getUnsignedMedium;
    }

    public int readUnsignedMediumLE() {
        checkReadableBytes0(3);
        int _getUnsignedMediumLE = _getUnsignedMediumLE(this.readerIndex);
        this.readerIndex += 3;
        return _getUnsignedMediumLE;
    }

    public int readUnsignedShort() {
        return readShort() & z0.f92958d;
    }

    public int readUnsignedShortLE() {
        return readShortLE() & z0.f92958d;
    }

    public int readableBytes() {
        return this.writerIndex - this.readerIndex;
    }

    public int readerIndex() {
        return this.readerIndex;
    }

    public ByteBuf readerIndex(int i10) {
        if (checkBounds) {
            checkIndexBounds(i10, this.writerIndex, capacity());
        }
        this.readerIndex = i10;
        return this;
    }

    public ByteBuf resetReaderIndex() {
        readerIndex(this.markedReaderIndex);
        return this;
    }

    public ByteBuf resetWriterIndex() {
        writerIndex(this.markedWriterIndex);
        return this;
    }

    public ByteBuf retainedDuplicate() {
        return duplicate().retain();
    }

    public ByteBuf retainedSlice() {
        return slice().retain();
    }

    public ByteBuf retainedSlice(int i10, int i11) {
        return slice(i10, i11).retain();
    }

    public ByteBuf setBoolean(int i10, boolean z10) {
        setByte(i10, z10 ? 1 : 0);
        return this;
    }

    public ByteBuf setByte(int i10, int i11) {
        checkIndex(i10);
        _setByte(i10, i11);
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf) {
        setBytes(i10, byteBuf, byteBuf.readableBytes());
        return this;
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        checkIndex(i10, i11);
        ObjectUtil.checkNotNull(byteBuf, "src");
        if (checkBounds) {
            checkReadableBounds(byteBuf, i11);
        }
        setBytes(i10, byteBuf, byteBuf.readerIndex(), i11);
        byteBuf.readerIndex(byteBuf.readerIndex() + i11);
        return this;
    }

    public ByteBuf setBytes(int i10, byte[] bArr) {
        setBytes(i10, bArr, 0, bArr.length);
        return this;
    }

    public ByteBuf setChar(int i10, int i11) {
        setShort(i10, i11);
        return this;
    }

    public int setCharSequence(int i10, CharSequence charSequence, Charset charset) {
        return setCharSequence0(i10, charSequence, charset, false);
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
        if (checkBounds) {
            checkIndexBounds(i10, i11, capacity());
        }
        setIndex0(i10, i11);
        return this;
    }

    /* access modifiers changed from: package-private */
    public final void setIndex0(int i10, int i11) {
        this.readerIndex = i10;
        this.writerIndex = i11;
    }

    public ByteBuf setInt(int i10, int i11) {
        checkIndex(i10, 4);
        _setInt(i10, i11);
        return this;
    }

    public ByteBuf setIntLE(int i10, int i11) {
        checkIndex(i10, 4);
        _setIntLE(i10, i11);
        return this;
    }

    public ByteBuf setLong(int i10, long j10) {
        checkIndex(i10, 8);
        _setLong(i10, j10);
        return this;
    }

    public ByteBuf setLongLE(int i10, long j10) {
        checkIndex(i10, 8);
        _setLongLE(i10, j10);
        return this;
    }

    public ByteBuf setMedium(int i10, int i11) {
        checkIndex(i10, 3);
        _setMedium(i10, i11);
        return this;
    }

    public ByteBuf setMediumLE(int i10, int i11) {
        checkIndex(i10, 3);
        _setMediumLE(i10, i11);
        return this;
    }

    public ByteBuf setShort(int i10, int i11) {
        checkIndex(i10, 2);
        _setShort(i10, i11);
        return this;
    }

    public ByteBuf setShortLE(int i10, int i11) {
        checkIndex(i10, 2);
        _setShortLE(i10, i11);
        return this;
    }

    public ByteBuf setZero(int i10, int i11) {
        if (i11 == 0) {
            return this;
        }
        checkIndex(i10, i11);
        int i12 = i11 & 7;
        for (int i13 = i11 >>> 3; i13 > 0; i13--) {
            _setLong(i10, 0);
            i10 += 8;
        }
        if (i12 == 4) {
            _setInt(i10, 0);
        } else if (i12 < 4) {
            while (i12 > 0) {
                _setByte(i10, 0);
                i10++;
                i12--;
            }
        } else {
            _setInt(i10, 0);
            int i14 = i10 + 4;
            for (int i15 = i12 - 4; i15 > 0; i15--) {
                _setByte(i14, 0);
                i14++;
            }
        }
        return this;
    }

    public ByteBuf skipBytes(int i10) {
        checkReadableBytes(i10);
        this.readerIndex += i10;
        return this;
    }

    public ByteBuf slice() {
        return slice(this.readerIndex, readableBytes());
    }

    public ByteBuf slice(int i10, int i11) {
        ensureAccessible();
        return new UnpooledSlicedByteBuf(this, i10, i11);
    }

    public String toString() {
        StringBuilder sb2;
        if (refCnt() == 0) {
            sb2 = new StringBuilder();
            sb2.append(StringUtil.simpleClassName((Object) this));
            sb2.append("(freed)");
        } else {
            sb2 = new StringBuilder();
            sb2.append(StringUtil.simpleClassName((Object) this));
            sb2.append("(ridx: ");
            sb2.append(this.readerIndex);
            sb2.append(", widx: ");
            sb2.append(this.writerIndex);
            sb2.append(", cap: ");
            sb2.append(capacity());
            if (this.maxCapacity != Integer.MAX_VALUE) {
                sb2.append(c.f16177b);
                sb2.append(this.maxCapacity);
            }
            ByteBuf unwrap = unwrap();
            if (unwrap != null) {
                sb2.append(", unwrapped: ");
                sb2.append(unwrap);
            }
            sb2.append(')');
        }
        return sb2.toString();
    }

    public String toString(int i10, int i11, Charset charset) {
        return ByteBufUtil.decodeString(this, i10, i11, charset);
    }

    public String toString(Charset charset) {
        return toString(this.readerIndex, readableBytes(), charset);
    }

    /* access modifiers changed from: protected */
    public final void trimIndicesToCapacity(int i10) {
        if (writerIndex() > i10) {
            setIndex0(Math.min(readerIndex(), i10), i10);
        }
    }

    public int writableBytes() {
        return capacity() - this.writerIndex;
    }

    public ByteBuf writeBoolean(boolean z10) {
        writeByte(z10 ? 1 : 0);
        return this;
    }

    public ByteBuf writeByte(int i10) {
        ensureWritable0(1);
        int i11 = this.writerIndex;
        this.writerIndex = i11 + 1;
        _setByte(i11, i10);
        return this;
    }

    public int writeBytes(InputStream inputStream, int i10) throws IOException {
        ensureWritable(i10);
        int bytes = setBytes(this.writerIndex, inputStream, i10);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    public int writeBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        ensureWritable(i10);
        int bytes = setBytes(this.writerIndex, fileChannel, j10, i10);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        ensureWritable(i10);
        int bytes = setBytes(this.writerIndex, scatteringByteChannel, i10);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf) {
        writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        if (checkBounds) {
            checkReadableBounds(byteBuf, i10);
        }
        writeBytes(byteBuf, byteBuf.readerIndex(), i10);
        byteBuf.readerIndex(byteBuf.readerIndex() + i10);
        return this;
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        ensureWritable(i11);
        setBytes(this.writerIndex, byteBuf, i10, i11);
        this.writerIndex += i11;
        return this;
    }

    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        ensureWritable0(remaining);
        setBytes(this.writerIndex, byteBuffer);
        this.writerIndex += remaining;
        return this;
    }

    public ByteBuf writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    public ByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        ensureWritable(i11);
        setBytes(this.writerIndex, bArr, i10, i11);
        this.writerIndex += i11;
        return this;
    }

    public ByteBuf writeChar(int i10) {
        writeShort(i10);
        return this;
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        int charSequence0 = setCharSequence0(this.writerIndex, charSequence, charset, true);
        this.writerIndex += charSequence0;
        return charSequence0;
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
        ensureWritable0(4);
        _setInt(this.writerIndex, i10);
        this.writerIndex += 4;
        return this;
    }

    public ByteBuf writeIntLE(int i10) {
        ensureWritable0(4);
        _setIntLE(this.writerIndex, i10);
        this.writerIndex += 4;
        return this;
    }

    public ByteBuf writeLong(long j10) {
        ensureWritable0(8);
        _setLong(this.writerIndex, j10);
        this.writerIndex += 8;
        return this;
    }

    public ByteBuf writeLongLE(long j10) {
        ensureWritable0(8);
        _setLongLE(this.writerIndex, j10);
        this.writerIndex += 8;
        return this;
    }

    public ByteBuf writeMedium(int i10) {
        ensureWritable0(3);
        _setMedium(this.writerIndex, i10);
        this.writerIndex += 3;
        return this;
    }

    public ByteBuf writeMediumLE(int i10) {
        ensureWritable0(3);
        _setMediumLE(this.writerIndex, i10);
        this.writerIndex += 3;
        return this;
    }

    public ByteBuf writeShort(int i10) {
        ensureWritable0(2);
        _setShort(this.writerIndex, i10);
        this.writerIndex += 2;
        return this;
    }

    public ByteBuf writeShortLE(int i10) {
        ensureWritable0(2);
        _setShortLE(this.writerIndex, i10);
        this.writerIndex += 2;
        return this;
    }

    public ByteBuf writeZero(int i10) {
        int i11;
        if (i10 == 0) {
            return this;
        }
        ensureWritable(i10);
        int i12 = this.writerIndex;
        checkIndex0(i12, i10);
        int i13 = i10 & 7;
        for (int i14 = i10 >>> 3; i14 > 0; i14--) {
            _setLong(i12, 0);
            i12 += 8;
        }
        if (i13 == 4) {
            _setInt(i12, 0);
            i11 = i12 + 4;
        } else if (i13 < 4) {
            while (i13 > 0) {
                _setByte(i11, 0);
                i12 = i11 + 1;
                i13--;
            }
        } else {
            _setInt(i12, 0);
            i11 = i12 + 4;
            for (int i15 = i13 - 4; i15 > 0; i15--) {
                _setByte(i11, 0);
                i11++;
            }
        }
        this.writerIndex = i11;
        return this;
    }

    public int writerIndex() {
        return this.writerIndex;
    }

    public ByteBuf writerIndex(int i10) {
        if (checkBounds) {
            checkIndexBounds(this.readerIndex, i10, capacity());
        }
        this.writerIndex = i10;
        return this;
    }
}
