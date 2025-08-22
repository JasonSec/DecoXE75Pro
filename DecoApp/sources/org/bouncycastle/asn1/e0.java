package org.bouncycastle.asn1;

import com.alibaba.android.arouter.utils.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import kotlin.jvm.internal.n;

public class e0 extends c0 {

    /* renamed from: c  reason: collision with root package name */
    static final t0 f96093c = new a(e0.class, 13);

    /* renamed from: d  reason: collision with root package name */
    private static final long f96094d = 72057594037927808L;

    /* renamed from: a  reason: collision with root package name */
    private final String f96095a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f96096b;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return e0.Z(f2Var.b0(), false);
        }
    }

    public e0(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        } else if (g0(str, 0)) {
            this.f96095a = str;
        } else {
            throw new IllegalArgumentException("string " + str + " not a relative OID");
        }
    }

    e0(e0 e0Var, String str) {
        if (g0(str, 0)) {
            this.f96095a = e0Var.d0() + b.f17338h + str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID branch");
    }

    private e0(byte[] bArr, boolean z10) {
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        BigInteger bigInteger = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr2.length; i10++) {
            byte b10 = bArr2[i10] & 255;
            if (j10 <= f96094d) {
                long j11 = j10 + ((long) (b10 & n.f92537c));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        z11 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(j11);
                } else {
                    j10 = j11 << 7;
                }
            } else {
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j10) : bigInteger).or(BigInteger.valueOf((long) (b10 & n.f92537c)));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        z11 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(or);
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
            j10 = 0;
        }
        this.f96095a = stringBuffer.toString();
        this.f96096b = z10 ? org.bouncycastle.util.a.p(bArr) : bArr2;
    }

    static e0 Z(byte[] bArr, boolean z10) {
        return new e0(bArr, z10);
    }

    private void a0(ByteArrayOutputStream byteArrayOutputStream) {
        m3 m3Var = new m3(this.f96095a);
        while (m3Var.a()) {
            String b10 = m3Var.b();
            if (b10.length() <= 18) {
                h0(byteArrayOutputStream, Long.parseLong(b10));
            } else {
                i0(byteArrayOutputStream, new BigInteger(b10));
            }
        }
    }

    public static e0 b0(byte[] bArr) {
        return Z(bArr, true);
    }

    private synchronized byte[] c0() {
        if (this.f96096b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a0(byteArrayOutputStream);
            this.f96096b = byteArrayOutputStream.toByteArray();
        }
        return this.f96096b;
    }

    public static e0 e0(Object obj) {
        if (obj == null || (obj instanceof e0)) {
            return (e0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof e0) {
                return (e0) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (e0) f96093c.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct relative OID from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static e0 f0(n0 n0Var, boolean z10) {
        return (e0) f96093c.f(n0Var, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        if (r2 == 0) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r2 <= 1) goto L_0x0005;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (r7.charAt(r0 + 1) != '0') goto L_0x0005;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static boolean g0(java.lang.String r7, int r8) {
        /*
            int r0 = r7.length()
            r1 = 0
        L_0x0005:
            r2 = r1
        L_0x0006:
            int r0 = r0 + -1
            r3 = 48
            r4 = 1
            if (r0 < r8) goto L_0x002c
            char r5 = r7.charAt(r0)
            r6 = 46
            if (r5 != r6) goto L_0x0022
            if (r2 == 0) goto L_0x0021
            if (r2 <= r4) goto L_0x0005
            int r2 = r0 + 1
            char r2 = r7.charAt(r2)
            if (r2 != r3) goto L_0x0005
        L_0x0021:
            return r1
        L_0x0022:
            if (r3 > r5) goto L_0x002b
            r3 = 57
            if (r5 > r3) goto L_0x002b
            int r2 = r2 + 1
            goto L_0x0006
        L_0x002b:
            return r1
        L_0x002c:
            if (r2 == 0) goto L_0x0039
            if (r2 <= r4) goto L_0x0038
            int r0 = r0 + r4
            char r7 = r7.charAt(r0)
            if (r7 != r3) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            return r4
        L_0x0039:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.e0.g0(java.lang.String, int):boolean");
    }

    static void h0(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & 127);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) (((int) j10) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    static void i0(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i10 = bitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & n.f92537c);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (this == c0Var) {
            return true;
        }
        if (!(c0Var instanceof e0)) {
            return false;
        }
        return this.f96095a.equals(((e0) c0Var).f96095a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 13, c0());
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, c0().length);
    }

    public e0 Y(String str) {
        return new e0(this, str);
    }

    public String d0() {
        return this.f96095a;
    }

    public int hashCode() {
        return this.f96095a.hashCode();
    }

    public String toString() {
        return d0();
    }
}
