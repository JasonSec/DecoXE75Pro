package org.bouncycastle.util.test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import org.bouncycastle.util.encoders.h;
import org.bouncycastle.util.o;

public class FixedSecureRandom extends SecureRandom {
    private static BigInteger ANDROID = new BigInteger("1111111105060708ffffffff01020304", 16);
    private static BigInteger CLASSPATH = new BigInteger("3020104ffffffff05060708111111", 16);
    private static BigInteger REGULAR = new BigInteger("01020304ffffffff0506070811111111", 16);
    private static final boolean isAndroidStyle;
    private static final boolean isClasspathStyle;
    private static final boolean isRegularStyle;
    private byte[] _data;
    private int _index;

    private static class DummyProvider extends Provider {
        DummyProvider() {
            super("BCFIPS_FIXED_RNG", 1.0d, "BCFIPS Fixed Secure Random Provider");
        }
    }

    private static class RandomChecker extends SecureRandom {
        byte[] data = h.b("01020304ffffffff0506070811111111");
        int index = 0;

        RandomChecker() {
            super((SecureRandomSpi) null, new DummyProvider());
        }

        public void nextBytes(byte[] bArr) {
            System.arraycopy(this.data, this.index, bArr, 0, bArr.length);
            this.index += bArr.length;
        }
    }

    public static class a extends c {
        public a(int i10, String str) {
            super(FixedSecureRandom.expandToBitLength(i10, h.b(str)));
        }

        public a(int i10, byte[] bArr) {
            super(FixedSecureRandom.expandToBitLength(i10, bArr));
        }

        public a(String str) {
            this(h.b(str));
        }

        public a(byte[] bArr) {
            super(bArr);
        }
    }

    public static class b extends c {
        public b(byte[] bArr) {
            super(bArr);
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        byte[] f102442a;

        c(byte[] bArr) {
            this.f102442a = bArr;
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(128, new RandomChecker());
        BigInteger bigInteger2 = new BigInteger(120, new RandomChecker());
        isAndroidStyle = bigInteger.equals(ANDROID);
        isRegularStyle = bigInteger.equals(REGULAR);
        isClasspathStyle = bigInteger2.equals(CLASSPATH);
    }

    public FixedSecureRandom(byte[] bArr) {
        this(new c[]{new b(bArr)});
    }

    public FixedSecureRandom(c[] cVarArr) {
        super((SecureRandomSpi) null, new DummyProvider());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        if (isRegularStyle) {
            if (isClasspathStyle) {
                while (i10 != cVarArr.length) {
                    try {
                        c cVar = cVarArr[i10];
                        if (cVar instanceof a) {
                            byte[] bArr = cVar.f102442a;
                            int length = bArr.length - (bArr.length % 4);
                            for (int length2 = (bArr.length - length) - 1; length2 >= 0; length2--) {
                                byteArrayOutputStream.write(bArr[length2]);
                            }
                            for (int length3 = bArr.length - length; length3 < bArr.length; length3 += 4) {
                                byteArrayOutputStream.write(bArr, length3, 4);
                            }
                        } else {
                            byteArrayOutputStream.write(cVar.f102442a);
                        }
                        i10++;
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("can't save value source.");
                    }
                }
            } else {
                while (i10 != cVarArr.length) {
                    try {
                        byteArrayOutputStream.write(cVarArr[i10].f102442a);
                        i10++;
                    } catch (IOException unused2) {
                        throw new IllegalArgumentException("can't save value source.");
                    }
                }
            }
        } else if (isAndroidStyle) {
            int i11 = 0;
            while (i11 != cVarArr.length) {
                try {
                    c cVar2 = cVarArr[i11];
                    if (cVar2 instanceof a) {
                        byte[] bArr2 = cVar2.f102442a;
                        int length4 = bArr2.length - (bArr2.length % 4);
                        int i12 = 0;
                        while (i12 < length4) {
                            i12 += 4;
                            byteArrayOutputStream.write(bArr2, bArr2.length - i12, 4);
                        }
                        if (bArr2.length - length4 != 0) {
                            for (int i13 = 0; i13 != 4 - (bArr2.length - length4); i13++) {
                                byteArrayOutputStream.write(0);
                            }
                        }
                        for (int i14 = 0; i14 != bArr2.length - length4; i14++) {
                            byteArrayOutputStream.write(bArr2[length4 + i14]);
                        }
                    } else {
                        byteArrayOutputStream.write(cVar2.f102442a);
                    }
                    i11++;
                } catch (IOException unused3) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else {
            throw new IllegalStateException("Unrecognized BigInteger implementation");
        }
        this._data = byteArrayOutputStream.toByteArray();
    }

    public FixedSecureRandom(byte[][] bArr) {
        this((c[]) buildDataArray(bArr));
    }

    private static b[] buildDataArray(byte[][] bArr) {
        b[] bVarArr = new b[bArr.length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bVarArr[i10] = new b(bArr[i10]);
        }
        return bVarArr;
    }

    /* access modifiers changed from: private */
    public static byte[] expandToBitLength(int i10, byte[] bArr) {
        int i11;
        int i12;
        int i13 = (i10 + 7) / 8;
        if (i13 > bArr.length) {
            byte[] bArr2 = new byte[i13];
            System.arraycopy(bArr, 0, bArr2, i13 - bArr.length, bArr.length);
            if (isAndroidStyle && (i12 = i10 % 8) != 0) {
                o.h(o.a(bArr2, 0) << (8 - i12), bArr2, 0);
            }
            return bArr2;
        }
        if (isAndroidStyle && i10 < bArr.length * 8 && (i11 = i10 % 8) != 0) {
            o.h(o.a(bArr, 0) << (8 - i11), bArr, 0);
        }
        return bArr;
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i10 = this._index;
        this._index = i10 + 1;
        return bArr[i10] & 255;
    }

    public byte[] generateSeed(int i10) {
        byte[] bArr = new byte[i10];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    public int nextInt() {
        return (nextValue() << 24) | 0 | (nextValue() << 16) | (nextValue() << 8) | nextValue();
    }

    public long nextLong() {
        return (((long) nextValue()) << 56) | 0 | (((long) nextValue()) << 48) | (((long) nextValue()) << 40) | (((long) nextValue()) << 32) | (((long) nextValue()) << 24) | (((long) nextValue()) << 16) | (((long) nextValue()) << 8) | ((long) nextValue());
    }
}
