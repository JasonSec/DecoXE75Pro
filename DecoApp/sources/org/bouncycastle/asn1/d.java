package org.bouncycastle.asn1;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class d extends c0 implements k0, e {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96083b = new a(d.class, 3);

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f96084c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96085a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return f0Var.f0();
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return d.Y(f2Var.b0());
        }
    }

    d(byte b10, int i10) {
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f96085a = new byte[]{(byte) i10, b10};
    }

    d(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        } else if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        } else if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        } else {
            this.f96085a = org.bouncycastle.util.a.I0(bArr, (byte) i10);
        }
    }

    d(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            } else if (bArr.length >= 1) {
                byte b10 = bArr[0] & 255;
                if (b10 > 0) {
                    if (bArr.length < 2) {
                        throw new IllegalArgumentException("zero length data with non-zero pad bits");
                    } else if (b10 > 7) {
                        throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                    }
                }
            } else {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
        }
        this.f96085a = bArr;
    }

    static d Y(byte[] bArr) {
        int length = bArr.length;
        if (length >= 1) {
            byte b10 = bArr[0] & 255;
            if (b10 > 0) {
                if (b10 > 7 || length < 2) {
                    throw new IllegalArgumentException("invalid pad bits detected");
                }
                byte b11 = bArr[length - 1];
                if (b11 != ((byte) ((255 << b10) & b11))) {
                    return new u2(bArr, false);
                }
            }
            return new u1(bArr, false);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    protected static byte[] a0(int i10) {
        if (i10 == 0) {
            return new byte[0];
        }
        int i11 = 4;
        int i12 = 3;
        while (i12 >= 1 && ((255 << (i12 * 8)) & i10) == 0) {
            i11--;
            i12--;
        }
        byte[] bArr = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr[i13] = (byte) ((i10 >> (i13 * 8)) & 255);
        }
        return bArr;
    }

    public static d b0(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof d) {
                return (d) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (d) f96083b.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static d c0(n0 n0Var, boolean z10) {
        return (d) f96083b.f(n0Var, z10);
    }

    protected static int e0(int i10) {
        int i11;
        int i12 = 3;
        while (true) {
            if (i12 < 0) {
                i11 = 0;
                break;
            }
            if (i12 != 0) {
                int i13 = i10 >> (i12 * 8);
                if (i13 != 0) {
                    i11 = i13 & 255;
                    break;
                }
            } else if (i10 != 0) {
                i11 = i10 & 255;
                break;
            }
            i12--;
        }
        if (i11 == 0) {
            return 0;
        }
        int i14 = 1;
        while (true) {
            i11 <<= 1;
            if ((i11 & 255) == 0) {
                return 8 - i14;
            }
            i14++;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof d)) {
            return false;
        }
        byte[] bArr = this.f96085a;
        byte[] bArr2 = ((d) c0Var).f96085a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i10 = length - 1;
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        int i12 = 255 << (bArr[0] & 255);
        return ((byte) (bArr[i10] & i12)) == ((byte) (bArr2[i10] & i12));
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new u1(this.f96085a, false);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new u2(this.f96085a, false);
    }

    public byte[] Z() {
        byte[] bArr = this.f96085a;
        if (bArr.length == 1) {
            return z.f97802c;
        }
        byte[] W = org.bouncycastle.util.a.W(bArr, 1, bArr.length);
        int length = W.length - 1;
        W[length] = (byte) (((byte) (255 << (bArr[0] & 255))) & W[length]);
        return W;
    }

    public InputStream b() throws IOException {
        byte b10 = this.f96085a[0] & 255;
        if (b10 == 0) {
            return s();
        }
        throw new IOException("expected octet-aligned bitstring, but found padBits: " + b10);
    }

    public byte[] d0() {
        byte[] bArr = this.f96085a;
        if (bArr[0] == 0) {
            return org.bouncycastle.util.a.W(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public int f0() {
        int min = Math.min(5, this.f96085a.length - 1);
        int i10 = 0;
        for (int i11 = 1; i11 < min; i11++) {
            i10 |= (255 & this.f96085a[i11]) << ((i11 - 1) * 8);
        }
        if (1 > min || min >= 5) {
            return i10;
        }
        byte[] bArr = this.f96085a;
        return i10 | ((((byte) (bArr[min] & (255 << (bArr[0] & 255)))) & 255) << ((min - 1) * 8));
    }

    public e g0() {
        return this;
    }

    public String getString() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i10 = 0; i10 != encoded.length; i10++) {
                byte b10 = encoded[i10];
                char[] cArr = f96084c;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & BinaryMemcacheOpcodes.PREPEND]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    public int hashCode() {
        byte[] bArr = this.f96085a;
        if (bArr.length < 2) {
            return 1;
        }
        int length = bArr.length - 1;
        int i10 = 255 << (bArr[0] & 255);
        return (org.bouncycastle.util.a.t0(bArr, 0, length) * 257) ^ ((byte) (i10 & bArr[length]));
    }

    public int i() {
        return this.f96085a[0] & 255;
    }

    public c0 k() {
        return o();
    }

    public InputStream s() throws IOException {
        byte[] bArr = this.f96085a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    public String toString() {
        return getString();
    }
}
