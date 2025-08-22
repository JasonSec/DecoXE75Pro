package io.netty.handler.codec.base64;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;
import org.xbill.DNS.TTL;

public final class Base64 {
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte NEW_LINE = 10;
    private static final byte WHITE_SPACE_ENC = -5;

    private static final class Decoder implements ByteProcessor {

        /* renamed from: b4  reason: collision with root package name */
        private final byte[] f87872b4;
        private int b4Posn;
        private byte[] decodabet;
        private ByteBuf dest;
        private int outBuffPosn;

        private Decoder() {
            this.f87872b4 = new byte[4];
        }

        private static int decode4to3(byte[] bArr, ByteBuf byteBuf, int i10, byte[] bArr2) {
            int i11;
            int i12;
            int i13;
            byte b10 = bArr[0];
            byte b11 = bArr[1];
            byte b12 = bArr[2];
            if (b12 == 61) {
                try {
                    byteBuf.setByte(i10, ((bArr2[b10] & 255) << 2) | ((bArr2[b11] & 255) >>> 4));
                    return 1;
                } catch (IndexOutOfBoundsException unused) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            } else {
                byte b13 = bArr[3];
                if (b13 == 61) {
                    byte b14 = bArr2[b11];
                    try {
                        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                            i13 = ((b14 & BinaryMemcacheOpcodes.PREPEND) << 4) | ((((bArr2[b10] & 63) << 2) | ((b14 & 240) >> 4)) << 8) | ((bArr2[b12] & 252) >>> 2);
                        } else {
                            i13 = ((((b14 & BinaryMemcacheOpcodes.PREPEND) << 4) | ((bArr2[b12] & 252) >>> 2)) << 8) | ((bArr2[b10] & 63) << 2) | ((b14 & 240) >> 4);
                        }
                        byteBuf.setShort(i10, i13);
                        return 2;
                    } catch (IndexOutOfBoundsException unused2) {
                        throw new IllegalArgumentException("not encoded in Base64");
                    }
                } else {
                    try {
                        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                            i12 = ((bArr2[b10] & 63) << 18) | ((bArr2[b11] & 255) << 12) | ((bArr2[b12] & 255) << 6);
                            i11 = bArr2[b13] & 255;
                        } else {
                            byte b15 = bArr2[b11];
                            byte b16 = bArr2[b12];
                            i12 = ((bArr2[b10] & 63) << 2) | ((b15 & BinaryMemcacheOpcodes.PREPEND) << 12) | ((b15 & 240) >>> 4) | ((b16 & 3) << BinaryMemcacheOpcodes.DECREMENTQ) | ((b16 & 252) << 6);
                            i11 = (bArr2[b13] & 255) << 16;
                        }
                        byteBuf.setMedium(i10, i11 | i12);
                        return 3;
                    } catch (IndexOutOfBoundsException unused3) {
                        throw new IllegalArgumentException("not encoded in Base64");
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public ByteBuf decode(ByteBuf byteBuf, int i10, int i11, ByteBufAllocator byteBufAllocator, Base64Dialect base64Dialect) {
            this.dest = byteBufAllocator.buffer(Base64.decodedBufferSize(i11)).order(byteBuf.order());
            this.decodabet = Base64.decodabet(base64Dialect);
            try {
                byteBuf.forEachByte(i10, i11, this);
                return this.dest.slice(0, this.outBuffPosn);
            } catch (Throwable th2) {
                this.dest.release();
                PlatformDependent.throwException(th2);
                return null;
            }
        }

        public boolean process(byte b10) throws Exception {
            byte[] bArr;
            byte b11;
            if (b10 <= 0 || (b11 = bArr[b10]) < -5) {
                throw new IllegalArgumentException("invalid Base64 input character: " + ((short) (b10 & 255)) + " (decimal)");
            } else if (b11 < -1) {
                return true;
            } else {
                byte[] bArr2 = this.f87872b4;
                int i10 = this.b4Posn;
                int i11 = i10 + 1;
                this.b4Posn = i11;
                bArr2[i10] = b10;
                if (i11 <= 3) {
                    return true;
                }
                int i12 = this.outBuffPosn;
                this.outBuffPosn = i12 + decode4to3(bArr2, this.dest, i12, (bArr = this.decodabet));
                this.b4Posn = 0;
                return b10 != 61;
            }
        }
    }

    private Base64() {
    }

    private static byte[] alphabet(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).alphabet;
    }

    private static boolean breakLines(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).breakLinesByDefault;
    }

    /* access modifiers changed from: private */
    public static byte[] decodabet(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).decodabet;
    }

    public static ByteBuf decode(ByteBuf byteBuf) {
        return decode(byteBuf, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i10, int i11) {
        return decode(byteBuf, i10, i11, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i10, int i11, Base64Dialect base64Dialect) {
        return decode(byteBuf, i10, i11, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i10, int i11, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ObjectUtil.checkNotNull(base64Dialect, "dialect");
        return new Decoder().decode(byteBuf, i10, i11, byteBufAllocator, base64Dialect);
    }

    public static ByteBuf decode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ByteBuf decode = decode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return decode;
    }

    static int decodedBufferSize(int i10) {
        return i10 - (i10 >>> 2);
    }

    public static ByteBuf encode(ByteBuf byteBuf) {
        return encode(byteBuf, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i10, int i11) {
        return encode(byteBuf, i10, i11, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i10, int i11, Base64Dialect base64Dialect) {
        return encode(byteBuf, i10, i11, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i10, int i11, boolean z10) {
        return encode(byteBuf, i10, i11, z10, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i10, int i11, boolean z10, Base64Dialect base64Dialect) {
        return encode(byteBuf, i10, i11, z10, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i10, int i11, boolean z10, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        int i12 = i11;
        ObjectUtil.checkNotNull(byteBuf, "src");
        ObjectUtil.checkNotNull(base64Dialect, "dialect");
        ByteBuf order = byteBufAllocator.buffer(encodedBufferSize(i11, z10)).order(byteBuf.order());
        byte[] alphabet = alphabet(base64Dialect);
        int i13 = i12 - 2;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i13) {
            encode3to4(byteBuf, i14 + i10, 3, order, i15, alphabet);
            i16 += 4;
            if (z10 && i16 == 76) {
                order.setByte(i15 + 4, 10);
                i15++;
                i16 = 0;
            }
            i14 += 3;
            i15 += 4;
        }
        if (i14 < i12) {
            encode3to4(byteBuf, i14 + i10, i12 - i14, order, i15, alphabet);
            i15 += 4;
        }
        if (i15 > 1 && order.getByte(i15 - 1) == 10) {
            i15--;
        }
        return order.slice(0, i15);
    }

    public static ByteBuf encode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        return encode(byteBuf, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z10) {
        return encode(byteBuf, z10, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z10, Base64Dialect base64Dialect) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ByteBuf encode = encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), z10, base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return encode;
    }

    private static void encode3to4(ByteBuf byteBuf, int i10, int i11, ByteBuf byteBuf2, int i12, byte[] bArr) {
        int i13 = 0;
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            if (i11 == 1) {
                i13 = toInt(byteBuf.getByte(i10));
            } else if (i11 == 2) {
                i13 = toIntBE(byteBuf.getShort(i10));
            } else if (i11 > 0) {
                i13 = toIntBE(byteBuf.getMedium(i10));
            }
            encode3to4BigEndian(i13, i11, byteBuf2, i12, bArr);
            return;
        }
        if (i11 == 1) {
            i13 = toInt(byteBuf.getByte(i10));
        } else if (i11 == 2) {
            i13 = toIntLE(byteBuf.getShort(i10));
        } else if (i11 > 0) {
            i13 = toIntLE(byteBuf.getMedium(i10));
        }
        encode3to4LittleEndian(i13, i11, byteBuf2, i12, bArr);
    }

    private static void encode3to4BigEndian(int i10, int i11, ByteBuf byteBuf, int i12, byte[] bArr) {
        byte b10;
        byte b11;
        if (i11 == 1) {
            b11 = (bArr[(i10 >>> 12) & 63] << 16) | (bArr[i10 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | 15616;
        } else if (i11 == 2) {
            b11 = (bArr[(i10 >>> 6) & 63] << 8) | (bArr[i10 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i10 >>> 12) & 63] << 16);
        } else if (i11 == 3) {
            b10 = bArr[i10 & 63] | (bArr[i10 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i10 >>> 12) & 63] << 16) | (bArr[(i10 >>> 6) & 63] << 8);
            byteBuf.setInt(i12, b10);
        } else {
            return;
        }
        b10 = b11 | 61;
        byteBuf.setInt(i12, b10);
    }

    private static void encode3to4LittleEndian(int i10, int i11, ByteBuf byteBuf, int i12, byte[] bArr) {
        byte b10;
        byte b11;
        if (i11 == 1) {
            b11 = (bArr[(i10 >>> 12) & 63] << 8) | bArr[i10 >>> 18] | 3997696;
        } else if (i11 == 2) {
            b11 = (bArr[(i10 >>> 6) & 63] << 16) | bArr[i10 >>> 18] | (bArr[(i10 >>> 12) & 63] << 8);
        } else if (i11 == 3) {
            b10 = (bArr[i10 & 63] << BinaryMemcacheOpcodes.FLUSHQ) | bArr[i10 >>> 18] | (bArr[(i10 >>> 12) & 63] << 8) | (bArr[(i10 >>> 6) & 63] << 16);
            byteBuf.setInt(i12, b10);
        } else {
            return;
        }
        b10 = b11 | 1023410176;
        byteBuf.setInt(i12, b10);
    }

    static int encodedBufferSize(int i10, boolean z10) {
        long j10 = (((long) i10) << 2) / 3;
        long j11 = (3 + j10) & -4;
        if (z10) {
            j11 += j10 / 76;
        }
        if (j11 < TTL.MAX_VALUE) {
            return (int) j11;
        }
        return Integer.MAX_VALUE;
    }

    private static int toInt(byte b10) {
        return (b10 & 255) << 16;
    }

    private static int toIntBE(int i10) {
        return (i10 & 255) | (16711680 & i10) | (65280 & i10);
    }

    private static int toIntBE(short s10) {
        return ((s10 & 255) << 8) | ((65280 & s10) << 8);
    }

    private static int toIntLE(int i10) {
        return ((i10 & 16711680) >>> 16) | ((i10 & 255) << 16) | (65280 & i10);
    }

    private static int toIntLE(short s10) {
        return (s10 & 65280) | ((s10 & 255) << 16);
    }
}
