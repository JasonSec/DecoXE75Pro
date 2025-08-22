package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.n;

public class y extends c0 {

    /* renamed from: c  reason: collision with root package name */
    static final t0 f97794c = new a(y.class, 6);

    /* renamed from: d  reason: collision with root package name */
    private static final long f97795d = 72057594037927808L;

    /* renamed from: e  reason: collision with root package name */
    private static final ConcurrentMap<b, y> f97796e = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final String f97797a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f97798b;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return y.Z(f2Var.b0(), false);
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f97799a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f97800b;

        b(byte[] bArr) {
            this.f97799a = org.bouncycastle.util.a.s0(bArr);
            this.f97800b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return org.bouncycastle.util.a.g(this.f97800b, ((b) obj).f97800b);
            }
            return false;
        }

        public int hashCode() {
            return this.f97799a;
        }
    }

    public y(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        } else if (h0(str)) {
            this.f97797a = str;
        } else {
            throw new IllegalArgumentException("string " + str + " not an OID");
        }
    }

    y(y yVar, String str) {
        if (e0.g0(str, 0)) {
            this.f97797a = yVar.d0() + com.alibaba.android.arouter.utils.b.f17338h + str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID branch");
    }

    y(byte[] bArr, boolean z10) {
        int i10;
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        BigInteger bigInteger = null;
        int i11 = 0;
        long j10 = 0;
        while (i11 != bArr2.length) {
            byte b10 = bArr2[i11] & 255;
            if (j10 <= f97795d) {
                i10 = i11;
                long j11 = j10 + ((long) (b10 & n.f92537c));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        if (j11 < 40) {
                            stringBuffer.append('0');
                        } else if (j11 < 80) {
                            stringBuffer.append('1');
                            j11 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j11 -= 80;
                        }
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j11);
                } else {
                    j10 = j11 << 7;
                    i11 = i10 + 1;
                }
            } else {
                i10 = i11;
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j10) : bigInteger).or(BigInteger.valueOf((long) (b10 & n.f92537c)));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80));
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                    i11 = i10 + 1;
                }
            }
            j10 = 0;
            i11 = i10 + 1;
        }
        this.f97797a = stringBuffer.toString();
        this.f97798b = z10 ? org.bouncycastle.util.a.p(bArr) : bArr2;
    }

    static y Z(byte[] bArr, boolean z10) {
        y yVar = f97796e.get(new b(bArr));
        return yVar == null ? new y(bArr, z10) : yVar;
    }

    private void a0(ByteArrayOutputStream byteArrayOutputStream) {
        m3 m3Var = new m3(this.f97797a);
        int parseInt = Integer.parseInt(m3Var.b()) * 40;
        String b10 = m3Var.b();
        if (b10.length() <= 18) {
            e0.h0(byteArrayOutputStream, ((long) parseInt) + Long.parseLong(b10));
        } else {
            e0.i0(byteArrayOutputStream, new BigInteger(b10).add(BigInteger.valueOf((long) parseInt)));
        }
        while (m3Var.a()) {
            String b11 = m3Var.b();
            if (b11.length() <= 18) {
                e0.h0(byteArrayOutputStream, Long.parseLong(b11));
            } else {
                e0.i0(byteArrayOutputStream, new BigInteger(b11));
            }
        }
    }

    public static y b0(byte[] bArr) {
        return Z(bArr, true);
    }

    private synchronized byte[] c0() {
        if (this.f97798b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a0(byteArrayOutputStream);
            this.f97798b = byteArrayOutputStream.toByteArray();
        }
        return this.f97798b;
    }

    public static y e0(Object obj) {
        if (obj == null || (obj instanceof y)) {
            return (y) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof y) {
                return (y) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (y) f97794c.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static y f0(n0 n0Var, boolean z10) {
        if (!z10 && !n0Var.p0()) {
            c0 m02 = n0Var.m0();
            if (!(m02 instanceof y)) {
                return b0(z.Z(m02).b0());
            }
        }
        return (y) f97794c.f(n0Var, z10);
    }

    private static boolean h0(String str) {
        char charAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (charAt = str.charAt(0)) < '0' || charAt > '2') {
            return false;
        }
        return e0.g0(str, 2);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (c0Var == this) {
            return true;
        }
        if (!(c0Var instanceof y)) {
            return false;
        }
        return this.f97797a.equals(((y) c0Var).f97797a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 6, c0());
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, c0().length);
    }

    public y Y(String str) {
        return new y(this, str);
    }

    public String d0() {
        return this.f97797a;
    }

    public y g0() {
        b bVar = new b(c0());
        ConcurrentMap<b, y> concurrentMap = f97796e;
        y yVar = concurrentMap.get(bVar);
        if (yVar != null) {
            return yVar;
        }
        y putIfAbsent = concurrentMap.putIfAbsent(bVar, this);
        return putIfAbsent == null ? this : putIfAbsent;
    }

    public int hashCode() {
        return this.f97797a.hashCode();
    }

    public boolean i0(y yVar) {
        String d02 = d0();
        String d03 = yVar.d0();
        return d02.length() > d03.length() && d02.charAt(d03.length()) == '.' && d02.startsWith(d03);
    }

    public String toString() {
        return d0();
    }
}
