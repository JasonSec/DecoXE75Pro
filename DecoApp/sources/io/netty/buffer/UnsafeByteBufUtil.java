package io.netty.buffer;

import com.tplink.apps.network.kasa.base.devices.TimeZoneInfo;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import kotlin.z0;

final class UnsafeByteBufUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_HAND_ROLLED_SET_ZERO_BYTES = 64;
    private static final boolean UNALIGNED = PlatformDependent.isUnaligned();
    private static final byte ZERO = 0;

    private UnsafeByteBufUtil() {
    }

    private static void batchSetZero(long j10, int i10) {
        int i11 = i10 / 8;
        for (int i12 = 0; i12 < i11; i12++) {
            PlatformDependent.putLong(j10, 0);
            j10 += 8;
        }
        int i13 = i10 % 8;
        for (int i14 = 0; i14 < i13; i14++) {
            PlatformDependent.putByte(((long) i14) + j10, (byte) 0);
        }
    }

    private static void batchSetZero(byte[] bArr, int i10, int i11) {
        int i12 = i11 / 8;
        for (int i13 = 0; i13 < i12; i13++) {
            PlatformDependent.putLong(bArr, i10, 0);
            i10 += 8;
        }
        int i14 = i11 % 8;
        for (int i15 = 0; i15 < i14; i15++) {
            PlatformDependent.putByte(bArr, i10 + i15, (byte) 0);
        }
    }

    static ByteBuf copy(AbstractByteBuf abstractByteBuf, long j10, int i10, int i11) {
        abstractByteBuf.checkIndex(i10, i11);
        ByteBuf directBuffer = abstractByteBuf.alloc().directBuffer(i11, abstractByteBuf.maxCapacity());
        if (i11 != 0) {
            if (directBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(j10, directBuffer.memoryAddress(), (long) i11);
                directBuffer.setIndex(0, i11);
            } else {
                directBuffer.writeBytes((ByteBuf) abstractByteBuf, i10, i11);
            }
        }
        return directBuffer;
    }

    static byte getByte(long j10) {
        return PlatformDependent.getByte(j10);
    }

    static byte getByte(byte[] bArr, int i10) {
        return PlatformDependent.getByte(bArr, i10);
    }

    private static void getBytes(long j10, byte[] bArr, int i10, int i11, OutputStream outputStream, int i12) throws IOException {
        do {
            int min = Math.min(i11, i12);
            long j11 = (long) min;
            PlatformDependent.copyMemory(j10, bArr, i10, j11);
            outputStream.write(bArr, i10, min);
            i12 -= min;
            j10 += j11;
        } while (i12 > 0);
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, ByteBuf byteBuf, int i11, int i12) {
        abstractByteBuf.checkIndex(i10, i12);
        ObjectUtil.checkNotNull(byteBuf, TimeZoneInfo.TIMEZONE_KEY_DST);
        if (MathUtil.isOutOfBounds(i11, i12, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException("dstIndex: " + i11);
        } else if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(j10, byteBuf.memoryAddress() + ((long) i11), (long) i12);
        } else if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(j10, byteBuf.array(), byteBuf.arrayOffset() + i11, (long) i12);
        } else {
            byteBuf.setBytes(i11, (ByteBuf) abstractByteBuf, i10, i12);
        }
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, OutputStream outputStream, int i11) throws IOException {
        abstractByteBuf.checkIndex(i10, i11);
        if (i11 != 0) {
            int min = Math.min(i11, 8192);
            if (min <= 1024 || !abstractByteBuf.alloc().isDirectBufferPooled()) {
                getBytes(j10, ByteBufUtil.threadLocalTempArray(min), 0, min, outputStream, i11);
                return;
            }
            ByteBuf heapBuffer = abstractByteBuf.alloc().heapBuffer(min);
            try {
                getBytes(j10, heapBuffer.array(), heapBuffer.arrayOffset(), min, outputStream, i11);
            } finally {
                heapBuffer.release();
            }
        }
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, ByteBuffer byteBuffer) {
        abstractByteBuf.checkIndex(i10, byteBuffer.remaining());
        if (byteBuffer.remaining() != 0) {
            if (byteBuffer.isDirect()) {
                if (!byteBuffer.isReadOnly()) {
                    PlatformDependent.copyMemory(j10, PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), (long) byteBuffer.remaining());
                } else {
                    throw new ReadOnlyBufferException();
                }
            } else if (byteBuffer.hasArray()) {
                PlatformDependent.copyMemory(j10, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), (long) byteBuffer.remaining());
            } else {
                byteBuffer.put(abstractByteBuf.nioBuffer());
                return;
            }
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        }
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, byte[] bArr, int i11, int i12) {
        abstractByteBuf.checkIndex(i10, i12);
        ObjectUtil.checkNotNull(bArr, TimeZoneInfo.TIMEZONE_KEY_DST);
        if (MathUtil.isOutOfBounds(i11, i12, bArr.length)) {
            throw new IndexOutOfBoundsException("dstIndex: " + i11);
        } else if (i12 != 0) {
            PlatformDependent.copyMemory(j10, bArr, i11, (long) i12);
        }
    }

    static int getInt(long j10) {
        if (UNALIGNED) {
            int i10 = PlatformDependent.getInt(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i10 : Integer.reverseBytes(i10);
        }
        return (PlatformDependent.getByte(j10 + 3) & 255) | (PlatformDependent.getByte(j10) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(1 + j10) & 255) << 16) | ((PlatformDependent.getByte(2 + j10) & 255) << 8);
    }

    static int getInt(byte[] bArr, int i10) {
        if (UNALIGNED) {
            int i11 = PlatformDependent.getInt(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i11 : Integer.reverseBytes(i11);
        }
        return (PlatformDependent.getByte(bArr, i10 + 3) & 255) | (PlatformDependent.getByte(bArr, i10) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(bArr, i10 + 1) & 255) << 16) | ((PlatformDependent.getByte(bArr, i10 + 2) & 255) << 8);
    }

    static int getIntLE(long j10) {
        if (UNALIGNED) {
            int i10 = PlatformDependent.getInt(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i10) : i10;
        }
        return (PlatformDependent.getByte(j10 + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(j10) & 255) | ((PlatformDependent.getByte(1 + j10) & 255) << 8) | ((PlatformDependent.getByte(2 + j10) & 255) << 16);
    }

    static int getIntLE(byte[] bArr, int i10) {
        if (UNALIGNED) {
            int i11 = PlatformDependent.getInt(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i11) : i11;
        }
        return (PlatformDependent.getByte(bArr, i10 + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(bArr, i10) & 255) | ((PlatformDependent.getByte(bArr, i10 + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i10 + 2) & 255) << 16);
    }

    static long getLong(long j10) {
        if (UNALIGNED) {
            long j11 = PlatformDependent.getLong(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j11 : Long.reverseBytes(j11);
        }
        return (((long) PlatformDependent.getByte(j10 + 7)) & 255) | (((long) PlatformDependent.getByte(j10)) << 56) | ((((long) PlatformDependent.getByte(1 + j10)) & 255) << 48) | ((((long) PlatformDependent.getByte(2 + j10)) & 255) << 40) | ((((long) PlatformDependent.getByte(3 + j10)) & 255) << 32) | ((((long) PlatformDependent.getByte(4 + j10)) & 255) << 24) | ((((long) PlatformDependent.getByte(5 + j10)) & 255) << 16) | ((((long) PlatformDependent.getByte(6 + j10)) & 255) << 8);
    }

    static long getLong(byte[] bArr, int i10) {
        if (UNALIGNED) {
            long j10 = PlatformDependent.getLong(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j10 : Long.reverseBytes(j10);
        }
        return (((long) PlatformDependent.getByte(bArr, i10 + 7)) & 255) | (((long) PlatformDependent.getByte(bArr, i10)) << 56) | ((((long) PlatformDependent.getByte(bArr, i10 + 1)) & 255) << 48) | ((((long) PlatformDependent.getByte(bArr, i10 + 2)) & 255) << 40) | ((((long) PlatformDependent.getByte(bArr, i10 + 3)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i10 + 4)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i10 + 5)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i10 + 6)) & 255) << 8);
    }

    static long getLongLE(long j10) {
        if (UNALIGNED) {
            long j11 = PlatformDependent.getLong(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j11) : j11;
        }
        return (((long) PlatformDependent.getByte(j10 + 7)) << 56) | (((long) PlatformDependent.getByte(j10)) & 255) | ((((long) PlatformDependent.getByte(1 + j10)) & 255) << 8) | ((((long) PlatformDependent.getByte(2 + j10)) & 255) << 16) | ((((long) PlatformDependent.getByte(3 + j10)) & 255) << 24) | ((((long) PlatformDependent.getByte(4 + j10)) & 255) << 32) | ((((long) PlatformDependent.getByte(5 + j10)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(6 + j10))) << 48);
    }

    static long getLongLE(byte[] bArr, int i10) {
        if (UNALIGNED) {
            long j10 = PlatformDependent.getLong(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j10) : j10;
        }
        return (((long) PlatformDependent.getByte(bArr, i10 + 7)) << 56) | (((long) PlatformDependent.getByte(bArr, i10)) & 255) | ((((long) PlatformDependent.getByte(bArr, i10 + 1)) & 255) << 8) | ((((long) PlatformDependent.getByte(bArr, i10 + 2)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i10 + 3)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i10 + 4)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i10 + 5)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(bArr, i10 + 6))) << 48);
    }

    static short getShort(long j10) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s10 : Short.reverseBytes(s10);
        }
        return (short) ((PlatformDependent.getByte(j10 + 1) & 255) | (PlatformDependent.getByte(j10) << 8));
    }

    static short getShort(byte[] bArr, int i10) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s10 : Short.reverseBytes(s10);
        }
        return (short) ((PlatformDependent.getByte(bArr, i10 + 1) & 255) | (PlatformDependent.getByte(bArr, i10) << 8));
    }

    static short getShortLE(long j10) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(j10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s10) : s10;
        }
        return (short) ((PlatformDependent.getByte(j10 + 1) << 8) | (PlatformDependent.getByte(j10) & 255));
    }

    static short getShortLE(byte[] bArr, int i10) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(bArr, i10);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s10) : s10;
        }
        return (short) ((PlatformDependent.getByte(bArr, i10 + 1) << 8) | (PlatformDependent.getByte(bArr, i10) & 255));
    }

    static int getUnsignedMedium(long j10) {
        int i10;
        byte b10;
        if (UNALIGNED) {
            i10 = (PlatformDependent.getByte(j10) & 255) << 16;
            boolean z10 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
            short s10 = PlatformDependent.getShort(j10 + 1);
            if (!z10) {
                s10 = Short.reverseBytes(s10);
            }
            b10 = s10 & 65535;
        } else {
            i10 = ((PlatformDependent.getByte(j10) & 255) << 16) | ((PlatformDependent.getByte(1 + j10) & 255) << 8);
            b10 = PlatformDependent.getByte(j10 + 2) & 255;
        }
        return b10 | i10;
    }

    static int getUnsignedMedium(byte[] bArr, int i10) {
        int i11;
        byte b10;
        if (UNALIGNED) {
            i11 = (PlatformDependent.getByte(bArr, i10) & 255) << 16;
            boolean z10 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
            short s10 = PlatformDependent.getShort(bArr, i10 + 1);
            if (!z10) {
                s10 = Short.reverseBytes(s10);
            }
            b10 = s10 & 65535;
        } else {
            i11 = ((PlatformDependent.getByte(bArr, i10) & 255) << 16) | ((PlatformDependent.getByte(bArr, i10 + 1) & 255) << 8);
            b10 = PlatformDependent.getByte(bArr, i10 + 2) & 255;
        }
        return b10 | i11;
    }

    static int getUnsignedMediumLE(long j10) {
        byte b10;
        int i10;
        if (UNALIGNED) {
            b10 = PlatformDependent.getByte(j10) & 255;
            boolean z10 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
            short s10 = PlatformDependent.getShort(j10 + 1);
            if (z10) {
                s10 = Short.reverseBytes(s10);
            }
            i10 = (s10 & z0.f92958d) << 8;
        } else {
            b10 = (PlatformDependent.getByte(j10) & 255) | ((PlatformDependent.getByte(1 + j10) & 255) << 8);
            i10 = (PlatformDependent.getByte(j10 + 2) & 255) << 16;
        }
        return i10 | b10;
    }

    static int getUnsignedMediumLE(byte[] bArr, int i10) {
        byte b10;
        int i11;
        if (UNALIGNED) {
            b10 = PlatformDependent.getByte(bArr, i10) & 255;
            boolean z10 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
            short s10 = PlatformDependent.getShort(bArr, i10 + 1);
            if (z10) {
                s10 = Short.reverseBytes(s10);
            }
            i11 = (s10 & z0.f92958d) << 8;
        } else {
            b10 = (PlatformDependent.getByte(bArr, i10) & 255) | ((PlatformDependent.getByte(bArr, i10 + 1) & 255) << 8);
            i11 = (PlatformDependent.getByte(bArr, i10 + 2) & 255) << 16;
        }
        return i11 | b10;
    }

    static UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, int i10, int i11) {
        return PlatformDependent.useDirectBufferNoCleaner() ? new UnpooledUnsafeNoCleanerDirectByteBuf(byteBufAllocator, i10, i11) : new UnpooledUnsafeDirectByteBuf(byteBufAllocator, i10, i11);
    }

    static void setByte(long j10, int i10) {
        PlatformDependent.putByte(j10, (byte) i10);
    }

    static void setByte(byte[] bArr, int i10, int i11) {
        PlatformDependent.putByte(bArr, i10, (byte) i11);
    }

    static int setBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, InputStream inputStream, int i11) throws IOException {
        abstractByteBuf.checkIndex(i10, i11);
        ByteBuf heapBuffer = abstractByteBuf.alloc().heapBuffer(i11);
        try {
            byte[] array = heapBuffer.array();
            int arrayOffset = heapBuffer.arrayOffset();
            int read = inputStream.read(array, arrayOffset, i11);
            if (read > 0) {
                PlatformDependent.copyMemory(array, arrayOffset, j10, (long) read);
            }
            return read;
        } finally {
            heapBuffer.release();
        }
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, ByteBuf byteBuf, int i11, int i12) {
        abstractByteBuf.checkIndex(i10, i12);
        ObjectUtil.checkNotNull(byteBuf, "src");
        if (MathUtil.isOutOfBounds(i11, i12, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException("srcIndex: " + i11);
        } else if (i12 == 0) {
        } else {
            if (byteBuf.hasMemoryAddress()) {
                PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i11), j10, (long) i12);
            } else if (byteBuf.hasArray()) {
                PlatformDependent.copyMemory(byteBuf.array(), byteBuf.arrayOffset() + i11, j10, (long) i12);
            } else {
                byteBuf.getBytes(i11, (ByteBuf) abstractByteBuf, i10, i12);
            }
        }
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, ByteBuffer byteBuffer) {
        AbstractByteBuf abstractByteBuf2 = abstractByteBuf;
        int i11 = i10;
        ByteBuffer byteBuffer2 = byteBuffer;
        int remaining = byteBuffer.remaining();
        if (remaining != 0) {
            if (byteBuffer.isDirect()) {
                abstractByteBuf.checkIndex(i10, remaining);
                PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), j10, (long) remaining);
            } else if (byteBuffer.hasArray()) {
                abstractByteBuf.checkIndex(i10, remaining);
                PlatformDependent.copyMemory(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), j10, (long) remaining);
            } else if (remaining < 8) {
                setSingleBytes(abstractByteBuf, j10, i10, byteBuffer, remaining);
                return;
            } else {
                abstractByteBuf.internalNioBuffer(i10, remaining).put(byteBuffer2);
                return;
            }
            byteBuffer2.position(byteBuffer.position() + remaining);
        }
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, byte[] bArr, int i11, int i12) {
        abstractByteBuf.checkIndex(i10, i12);
        ObjectUtil.checkNotNull(bArr, "src");
        if (MathUtil.isOutOfBounds(i11, i12, bArr.length)) {
            throw new IndexOutOfBoundsException("srcIndex: " + i11);
        } else if (i12 != 0) {
            PlatformDependent.copyMemory(bArr, i11, j10, (long) i12);
        }
    }

    static void setInt(long j10, int i10) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i10 = Integer.reverseBytes(i10);
            }
            PlatformDependent.putInt(j10, i10);
            return;
        }
        PlatformDependent.putByte(j10, (byte) (i10 >>> 24));
        PlatformDependent.putByte(1 + j10, (byte) (i10 >>> 16));
        PlatformDependent.putByte(2 + j10, (byte) (i10 >>> 8));
        PlatformDependent.putByte(j10 + 3, (byte) i10);
    }

    static void setInt(byte[] bArr, int i10, int i11) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i11 = Integer.reverseBytes(i11);
            }
            PlatformDependent.putInt(bArr, i10, i11);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) (i11 >>> 24));
        PlatformDependent.putByte(bArr, i10 + 1, (byte) (i11 >>> 16));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) (i11 >>> 8));
        PlatformDependent.putByte(bArr, i10 + 3, (byte) i11);
    }

    static void setIntLE(long j10, int i10) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i10 = Integer.reverseBytes(i10);
            }
            PlatformDependent.putInt(j10, i10);
            return;
        }
        PlatformDependent.putByte(j10, (byte) i10);
        PlatformDependent.putByte(1 + j10, (byte) (i10 >>> 8));
        PlatformDependent.putByte(2 + j10, (byte) (i10 >>> 16));
        PlatformDependent.putByte(j10 + 3, (byte) (i10 >>> 24));
    }

    static void setIntLE(byte[] bArr, int i10, int i11) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i11 = Integer.reverseBytes(i11);
            }
            PlatformDependent.putInt(bArr, i10, i11);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) i11);
        PlatformDependent.putByte(bArr, i10 + 1, (byte) (i11 >>> 8));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) (i11 >>> 16));
        PlatformDependent.putByte(bArr, i10 + 3, (byte) (i11 >>> 24));
    }

    static void setLong(long j10, long j11) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j11 = Long.reverseBytes(j11);
            }
            PlatformDependent.putLong(j10, j11);
            return;
        }
        PlatformDependent.putByte(j10, (byte) ((int) (j11 >>> 56)));
        PlatformDependent.putByte(1 + j10, (byte) ((int) (j11 >>> 48)));
        PlatformDependent.putByte(2 + j10, (byte) ((int) (j11 >>> 40)));
        PlatformDependent.putByte(3 + j10, (byte) ((int) (j11 >>> 32)));
        PlatformDependent.putByte(4 + j10, (byte) ((int) (j11 >>> 24)));
        PlatformDependent.putByte(5 + j10, (byte) ((int) (j11 >>> 16)));
        PlatformDependent.putByte(6 + j10, (byte) ((int) (j11 >>> 8)));
        PlatformDependent.putByte(j10 + 7, (byte) ((int) j11));
    }

    static void setLong(byte[] bArr, int i10, long j10) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j10 = Long.reverseBytes(j10);
            }
            PlatformDependent.putLong(bArr, i10, j10);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) ((int) (j10 >>> 56)));
        PlatformDependent.putByte(bArr, i10 + 1, (byte) ((int) (j10 >>> 48)));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) ((int) (j10 >>> 40)));
        PlatformDependent.putByte(bArr, i10 + 3, (byte) ((int) (j10 >>> 32)));
        PlatformDependent.putByte(bArr, i10 + 4, (byte) ((int) (j10 >>> 24)));
        PlatformDependent.putByte(bArr, i10 + 5, (byte) ((int) (j10 >>> 16)));
        PlatformDependent.putByte(bArr, i10 + 6, (byte) ((int) (j10 >>> 8)));
        PlatformDependent.putByte(bArr, i10 + 7, (byte) ((int) j10));
    }

    static void setLongLE(long j10, long j11) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j11 = Long.reverseBytes(j11);
            }
            PlatformDependent.putLong(j10, j11);
            return;
        }
        PlatformDependent.putByte(j10, (byte) ((int) j11));
        PlatformDependent.putByte(1 + j10, (byte) ((int) (j11 >>> 8)));
        PlatformDependent.putByte(2 + j10, (byte) ((int) (j11 >>> 16)));
        PlatformDependent.putByte(3 + j10, (byte) ((int) (j11 >>> 24)));
        PlatformDependent.putByte(4 + j10, (byte) ((int) (j11 >>> 32)));
        PlatformDependent.putByte(5 + j10, (byte) ((int) (j11 >>> 40)));
        PlatformDependent.putByte(6 + j10, (byte) ((int) (j11 >>> 48)));
        PlatformDependent.putByte(j10 + 7, (byte) ((int) (j11 >>> 56)));
    }

    static void setLongLE(byte[] bArr, int i10, long j10) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j10 = Long.reverseBytes(j10);
            }
            PlatformDependent.putLong(bArr, i10, j10);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) ((int) j10));
        PlatformDependent.putByte(bArr, i10 + 1, (byte) ((int) (j10 >>> 8)));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) ((int) (j10 >>> 16)));
        PlatformDependent.putByte(bArr, i10 + 3, (byte) ((int) (j10 >>> 24)));
        PlatformDependent.putByte(bArr, i10 + 4, (byte) ((int) (j10 >>> 32)));
        PlatformDependent.putByte(bArr, i10 + 5, (byte) ((int) (j10 >>> 40)));
        PlatformDependent.putByte(bArr, i10 + 6, (byte) ((int) (j10 >>> 48)));
        PlatformDependent.putByte(bArr, i10 + 7, (byte) ((int) (j10 >>> 56)));
    }

    static void setMedium(long j10, int i10) {
        PlatformDependent.putByte(j10, (byte) (i10 >>> 16));
        if (UNALIGNED) {
            long j11 = j10 + 1;
            short s10 = (short) i10;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(j11, s10);
            return;
        }
        PlatformDependent.putByte(1 + j10, (byte) (i10 >>> 8));
        PlatformDependent.putByte(j10 + 2, (byte) i10);
    }

    static void setMedium(byte[] bArr, int i10, int i11) {
        PlatformDependent.putByte(bArr, i10, (byte) (i11 >>> 16));
        if (UNALIGNED) {
            int i12 = i10 + 1;
            short s10 = (short) i11;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(bArr, i12, s10);
            return;
        }
        PlatformDependent.putByte(bArr, i10 + 1, (byte) (i11 >>> 8));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) i11);
    }

    static void setMediumLE(long j10, int i10) {
        PlatformDependent.putByte(j10, (byte) i10);
        if (UNALIGNED) {
            long j11 = j10 + 1;
            short s10 = (short) (i10 >>> 8);
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(j11, s10);
            return;
        }
        PlatformDependent.putByte(1 + j10, (byte) (i10 >>> 8));
        PlatformDependent.putByte(j10 + 2, (byte) (i10 >>> 16));
    }

    static void setMediumLE(byte[] bArr, int i10, int i11) {
        PlatformDependent.putByte(bArr, i10, (byte) i11);
        if (UNALIGNED) {
            int i12 = i10 + 1;
            short s10 = (short) (i11 >>> 8);
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(bArr, i12, s10);
            return;
        }
        PlatformDependent.putByte(bArr, i10 + 1, (byte) (i11 >>> 8));
        PlatformDependent.putByte(bArr, i10 + 2, (byte) (i11 >>> 16));
    }

    static void setShort(long j10, int i10) {
        if (UNALIGNED) {
            short s10 = (short) i10;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(j10, s10);
            return;
        }
        PlatformDependent.putByte(j10, (byte) (i10 >>> 8));
        PlatformDependent.putByte(j10 + 1, (byte) i10);
    }

    static void setShort(byte[] bArr, int i10, int i11) {
        if (UNALIGNED) {
            short s10 = (short) i11;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(bArr, i10, s10);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) (i11 >>> 8));
        PlatformDependent.putByte(bArr, i10 + 1, (byte) i11);
    }

    static void setShortLE(long j10, int i10) {
        if (UNALIGNED) {
            short s10 = (short) i10;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(j10, s10);
            return;
        }
        PlatformDependent.putByte(j10, (byte) i10);
        PlatformDependent.putByte(j10 + 1, (byte) (i10 >>> 8));
    }

    static void setShortLE(byte[] bArr, int i10, int i11) {
        if (UNALIGNED) {
            short s10 = (short) i11;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                s10 = Short.reverseBytes(s10);
            }
            PlatformDependent.putShort(bArr, i10, s10);
            return;
        }
        PlatformDependent.putByte(bArr, i10, (byte) i11);
        PlatformDependent.putByte(bArr, i10 + 1, (byte) (i11 >>> 8));
    }

    private static void setSingleBytes(AbstractByteBuf abstractByteBuf, long j10, int i10, ByteBuffer byteBuffer, int i11) {
        abstractByteBuf.checkIndex(i10, i11);
        int limit = byteBuffer.limit();
        for (int position = byteBuffer.position(); position < limit; position++) {
            PlatformDependent.putByte(j10, byteBuffer.get(position));
            j10++;
        }
        byteBuffer.position(limit);
    }

    static void setZero(long j10, int i10) {
        if (i10 != 0) {
            if (i10 <= 64) {
                if (!UNALIGNED) {
                    int zeroTillAligned = zeroTillAligned(j10, i10);
                    j10 += (long) zeroTillAligned;
                    i10 -= zeroTillAligned;
                    if (i10 == 0) {
                        return;
                    }
                }
                batchSetZero(j10, i10);
                return;
            }
            PlatformDependent.setMemory(j10, (long) i10, (byte) 0);
        }
    }

    static void setZero(byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            if (!UNALIGNED || i11 > 64) {
                PlatformDependent.setMemory(bArr, i10, (long) i11, (byte) 0);
            } else {
                batchSetZero(bArr, i10, i11);
            }
        }
    }

    private static int zeroTillAligned(long j10, int i10) {
        int min = Math.min((int) (j10 % 8), i10);
        for (int i11 = 0; i11 < min; i11++) {
            PlatformDependent.putByte(((long) i11) + j10, (byte) 0);
        }
        return min;
    }
}
