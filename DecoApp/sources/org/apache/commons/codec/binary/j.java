package org.apache.commons.codec.binary;

import java.util.Arrays;
import java.util.Objects;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.b;

public abstract class j implements b, um.a {

    /* renamed from: h  reason: collision with root package name */
    static final int f94407h = -1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f94408i = 76;

    /* renamed from: j  reason: collision with root package name */
    public static final int f94409j = 64;

    /* renamed from: k  reason: collision with root package name */
    private static final int f94410k = 2;

    /* renamed from: l  reason: collision with root package name */
    private static final int f94411l = 8192;

    /* renamed from: m  reason: collision with root package name */
    private static final int f94412m = 2147483639;

    /* renamed from: n  reason: collision with root package name */
    protected static final int f94413n = 255;

    /* renamed from: o  reason: collision with root package name */
    protected static final byte f94414o = 61;

    /* renamed from: p  reason: collision with root package name */
    protected static final CodecPolicy f94415p = CodecPolicy.LENIENT;

    /* renamed from: q  reason: collision with root package name */
    static final byte[] f94416q = {13, 10};
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    protected final byte f94417a;

    /* renamed from: b  reason: collision with root package name */
    protected final byte f94418b;

    /* renamed from: c  reason: collision with root package name */
    private final int f94419c;

    /* renamed from: d  reason: collision with root package name */
    private final int f94420d;

    /* renamed from: e  reason: collision with root package name */
    protected final int f94421e;

    /* renamed from: f  reason: collision with root package name */
    private final int f94422f;

    /* renamed from: g  reason: collision with root package name */
    private final CodecPolicy f94423g;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f94424a;

        /* renamed from: b  reason: collision with root package name */
        long f94425b;

        /* renamed from: c  reason: collision with root package name */
        byte[] f94426c;

        /* renamed from: d  reason: collision with root package name */
        int f94427d;

        /* renamed from: e  reason: collision with root package name */
        int f94428e;

        /* renamed from: f  reason: collision with root package name */
        boolean f94429f;

        /* renamed from: g  reason: collision with root package name */
        int f94430g;

        /* renamed from: h  reason: collision with root package name */
        int f94431h;

        a() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", new Object[]{getClass().getSimpleName(), Arrays.toString(this.f94426c), Integer.valueOf(this.f94430g), Boolean.valueOf(this.f94429f), Integer.valueOf(this.f94424a), Long.valueOf(this.f94425b), Integer.valueOf(this.f94431h), Integer.valueOf(this.f94427d), Integer.valueOf(this.f94428e)});
        }
    }

    protected j(int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13, (byte) 61);
    }

    protected j(int i10, int i11, int i12, int i13, byte b10) {
        this(i10, i11, i12, i13, b10, f94415p);
    }

    protected j(int i10, int i11, int i12, int i13, byte b10, CodecPolicy codecPolicy) {
        this.f94417a = 61;
        this.f94419c = i10;
        this.f94420d = i11;
        this.f94421e = i12 > 0 && i13 > 0 ? (i12 / i11) * i11 : 0;
        this.f94422f = i13;
        this.f94418b = b10;
        Objects.requireNonNull(codecPolicy, "codecPolicy");
        this.f94423g = codecPolicy;
    }

    private static byte[] B(a aVar, int i10) {
        int length = aVar.f94426c.length * 2;
        if (g(length, i10) < 0) {
            length = i10;
        }
        if (g(length, f94412m) > 0) {
            length = i(i10);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = aVar.f94426c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        aVar.f94426c = bArr;
        return bArr;
    }

    private static int g(int i10, int i11) {
        return Integer.compare(i10 - 2147483648, i11 - 2147483648);
    }

    private static int i(int i10) {
        if (i10 >= 0) {
            return i10 > f94412m ? i10 : f94412m;
        }
        throw new OutOfMemoryError("Unable to allocate array size: " + (((long) i10) & 4294967295L));
    }

    public static byte[] q() {
        return (byte[]) f94416q.clone();
    }

    protected static boolean z(byte b10) {
        return b10 == 9 || b10 == 10 || b10 == 13 || b10 == 32;
    }

    /* access modifiers changed from: package-private */
    public int A(byte[] bArr, int i10, int i11, a aVar) {
        if (aVar.f94426c == null) {
            return aVar.f94429f ? -1 : 0;
        }
        int min = Math.min(f(aVar), i11);
        System.arraycopy(aVar.f94426c, aVar.f94428e, bArr, i10, min);
        int i12 = aVar.f94428e + min;
        aVar.f94428e = i12;
        if (i12 >= aVar.f94427d) {
            aVar.f94426c = null;
        }
        return min;
    }

    public byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        j(bArr, 0, bArr.length, aVar);
        j(bArr, 0, -1, aVar);
        int i10 = aVar.f94427d;
        byte[] bArr2 = new byte[i10];
        A(bArr2, 0, i10, aVar);
        return bArr2;
    }

    public Object d(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return a((byte[]) obj);
        }
        if (obj instanceof String) {
            return k((String) obj);
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    public byte[] e(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : m(bArr, 0, bArr.length);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return e((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    /* access modifiers changed from: package-private */
    public int f(a aVar) {
        if (aVar.f94426c != null) {
            return aVar.f94427d - aVar.f94428e;
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public boolean h(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b10 : bArr) {
            if (this.f94418b == b10 || v(b10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public abstract void j(byte[] bArr, int i10, int i11, a aVar);

    public byte[] k(String str) {
        return a(p.k(str));
    }

    /* access modifiers changed from: package-private */
    public abstract void l(byte[] bArr, int i10, int i11, a aVar);

    public byte[] m(byte[] bArr, int i10, int i11) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        l(bArr, i10, i11, aVar);
        l(bArr, i10, -1, aVar);
        int i12 = aVar.f94427d - aVar.f94428e;
        byte[] bArr2 = new byte[i12];
        A(bArr2, 0, i12, aVar);
        return bArr2;
    }

    public String n(byte[] bArr) {
        return p.t(e(bArr));
    }

    public String o(byte[] bArr) {
        return p.t(e(bArr));
    }

    /* access modifiers changed from: protected */
    public byte[] p(int i10, a aVar) {
        byte[] bArr = aVar.f94426c;
        if (bArr == null) {
            aVar.f94426c = new byte[Math.max(i10, s())];
            aVar.f94427d = 0;
            aVar.f94428e = 0;
        } else {
            int i11 = aVar.f94427d;
            if ((i11 + i10) - bArr.length > 0) {
                return B(aVar, i11 + i10);
            }
        }
        return aVar.f94426c;
    }

    public CodecPolicy r() {
        return this.f94423g;
    }

    /* access modifiers changed from: protected */
    public int s() {
        return 8192;
    }

    public long t(byte[] bArr) {
        int length = bArr.length;
        int i10 = this.f94419c;
        long j10 = ((long) (((length + i10) - 1) / i10)) * ((long) this.f94420d);
        int i11 = this.f94421e;
        return i11 > 0 ? j10 + ((((((long) i11) + j10) - 1) / ((long) i11)) * ((long) this.f94422f)) : j10;
    }

    /* access modifiers changed from: package-private */
    public boolean u(a aVar) {
        return aVar.f94426c != null;
    }

    /* access modifiers changed from: protected */
    public abstract boolean v(byte b10);

    public boolean w(String str) {
        return x(p.k(str), true);
    }

    public boolean x(byte[] bArr, boolean z10) {
        for (byte b10 : bArr) {
            if (!v(b10) && (!z10 || (b10 != this.f94418b && !z(b10)))) {
                return false;
            }
        }
        return true;
    }

    public boolean y() {
        return this.f94423g == CodecPolicy.STRICT;
    }
}
