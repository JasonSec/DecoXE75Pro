package org.bouncycastle.crypto.modes;

import eo.d;
import eo.g;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class o implements a {

    /* renamed from: n  reason: collision with root package name */
    private static final int f50805n = 16;

    /* renamed from: o  reason: collision with root package name */
    private static final int f50806o = 8;

    /* renamed from: p  reason: collision with root package name */
    private static final int f50807p = 12;

    /* renamed from: q  reason: collision with root package name */
    private static final int f50808q = 2147483623;

    /* renamed from: r  reason: collision with root package name */
    private static final byte f50809r = Byte.MIN_VALUE;

    /* renamed from: s  reason: collision with root package name */
    private static final byte f50810s = -31;

    /* renamed from: t  reason: collision with root package name */
    private static final int f50811t = 1;

    /* renamed from: u  reason: collision with root package name */
    private static final int f50812u = 2;

    /* renamed from: a  reason: collision with root package name */
    private final f f50813a;

    /* renamed from: b  reason: collision with root package name */
    private final d f50814b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f50815c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f50816d;

    /* renamed from: e  reason: collision with root package name */
    private final c f50817e;

    /* renamed from: f  reason: collision with root package name */
    private final c f50818f;

    /* renamed from: g  reason: collision with root package name */
    private b f50819g;

    /* renamed from: h  reason: collision with root package name */
    private b f50820h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50821i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f50822j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50823k;

    /* renamed from: l  reason: collision with root package name */
    private int f50824l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f50825m;

    private static class b extends ByteArrayOutputStream {
        b() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            org.bouncycastle.util.a.d0(c(), (byte) 0);
        }

        /* access modifiers changed from: package-private */
        public byte[] c() {
            return this.buf;
        }
    }

    private class c {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f50826a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f50827b;

        /* renamed from: c  reason: collision with root package name */
        private int f50828c;

        /* renamed from: d  reason: collision with root package name */
        private long f50829d;

        private c() {
            this.f50826a = new byte[16];
            this.f50827b = new byte[1];
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (this.f50828c > 0) {
                org.bouncycastle.util.a.d0(o.this.f50816d, (byte) 0);
                o.v(this.f50826a, 0, this.f50828c, o.this.f50816d);
                o oVar = o.this;
                oVar.w(oVar.f50816d);
            }
        }

        /* access modifiers changed from: package-private */
        public long b() {
            return this.f50829d;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f50828c = 0;
            this.f50829d = 0;
        }

        /* access modifiers changed from: package-private */
        public void d(byte b10) {
            byte[] bArr = this.f50827b;
            bArr[0] = b10;
            e(bArr, 0, 1);
        }

        /* access modifiers changed from: package-private */
        public void e(byte[] bArr, int i10, int i11) {
            int i12;
            int i13 = this.f50828c;
            int i14 = 16 - i13;
            int i15 = 0;
            if (i13 <= 0 || i11 < i14) {
                i12 = i11;
            } else {
                System.arraycopy(bArr, i10, this.f50826a, i13, i14);
                o.v(this.f50826a, 0, 16, o.this.f50816d);
                o oVar = o.this;
                oVar.w(oVar.f50816d);
                i12 = i11 - i14;
                this.f50828c = 0;
                i15 = i14 + 0;
            }
            while (i12 >= 16) {
                o.v(bArr, i10 + i15, 16, o.this.f50816d);
                o oVar2 = o.this;
                oVar2.w(oVar2.f50816d);
                i15 += i14;
                i12 -= i14;
            }
            if (i12 > 0) {
                System.arraycopy(bArr, i10 + i15, this.f50826a, this.f50828c, i12);
                this.f50828c += i12;
            }
            this.f50829d += (long) i11;
        }
    }

    public o() {
        this(new org.bouncycastle.crypto.engines.a());
    }

    public o(f fVar) {
        this(fVar, new g());
    }

    public o(f fVar, d dVar) {
        this.f50815c = new byte[16];
        this.f50816d = new byte[16];
        this.f50825m = new byte[16];
        if (fVar.getBlockSize() == 16) {
            this.f50813a = fVar;
            this.f50814b = dVar;
            this.f50817e = new c();
            this.f50818f = new c();
            return;
        }
        throw new IllegalArgumentException("Cipher required with a block size of 16.");
    }

    private void A() {
        b bVar = this.f50819g;
        if (bVar != null) {
            bVar.a();
        }
        this.f50817e.c();
        this.f50818f.c();
        this.f50819g = new b();
        this.f50820h = this.f50821i ? null : new b();
        this.f50824l &= -3;
        org.bouncycastle.util.a.d0(this.f50815c, (byte) 0);
        byte[] bArr = this.f50822j;
        if (bArr != null) {
            this.f50817e.e(bArr, 0, bArr.length);
        }
    }

    private static void B(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    private static void C(byte[] bArr, byte[] bArr2, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12 + i10]);
        }
    }

    private static int m(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    private byte[] n() {
        this.f50818f.a();
        byte[] r10 = r();
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 12; i10++) {
            r10[i10] = (byte) (r10[i10] ^ this.f50823k[i10]);
        }
        r10[15] = (byte) (r10[15] & n.f92537c);
        this.f50813a.d(r10, 0, bArr, 0);
        return bArr;
    }

    private void o(int i10) {
        int i11 = this.f50824l;
        if ((i11 & 1) == 0) {
            throw new IllegalStateException("Cipher is not initialised");
        } else if ((i11 & 2) != 0) {
            throw new IllegalStateException("AEAD data cannot be processed after ordinary data");
        } else if (this.f50817e.b() - Long.MIN_VALUE > ((long) (f50808q - i10)) - Long.MIN_VALUE) {
            throw new IllegalStateException("AEAD byte count exceeded");
        }
    }

    private static void p(byte[] bArr, int i10, int i11, boolean z10) {
        int m10 = m(bArr);
        int i12 = i10 + i11;
        if ((i11 < 0 || i10 < 0 || i12 < 0) || i12 > m10) {
            throw (z10 ? new OutputLengthException("Output buffer too short.") : new DataLengthException("Input buffer too short."));
        }
    }

    private void q(int i10) {
        long j10;
        int i11 = this.f50824l;
        if ((i11 & 1) != 0) {
            if ((i11 & 2) == 0) {
                this.f50817e.a();
                this.f50824l |= 2;
            }
            long size = (long) this.f50819g.size();
            if (!this.f50821i) {
                size = (long) this.f50820h.size();
                j10 = 2147483639;
            } else {
                j10 = 2147483623;
            }
            if (size - Long.MIN_VALUE > (j10 - ((long) i10)) - Long.MIN_VALUE) {
                throw new IllegalStateException("byte count exceeded");
            }
            return;
        }
        throw new IllegalStateException("Cipher is not initialised");
    }

    private byte[] r() {
        byte[] bArr = new byte[16];
        x();
        v(this.f50815c, 0, 16, bArr);
        return bArr;
    }

    private void s() throws InvalidCipherTextException {
        byte[] c10 = this.f50820h.c();
        int size = this.f50820h.size() - 16;
        if (size >= 0) {
            byte[] W = org.bouncycastle.util.a.W(c10, size, size + 16);
            byte[] p10 = org.bouncycastle.util.a.p(W);
            p10[15] = (byte) (p10[15] | Byte.MIN_VALUE);
            byte[] bArr = new byte[16];
            int i10 = 0;
            while (size > 0) {
                this.f50813a.d(p10, 0, bArr, 0);
                int min = Math.min(16, size);
                C(bArr, c10, i10, min);
                this.f50819g.write(bArr, 0, min);
                this.f50818f.e(bArr, 0, min);
                size -= min;
                i10 += min;
                y(p10);
            }
            byte[] n10 = n();
            if (org.bouncycastle.util.a.I(n10, W)) {
                byte[] bArr2 = this.f50825m;
                System.arraycopy(n10, 0, bArr2, 0, bArr2.length);
                return;
            }
            reset();
            throw new InvalidCipherTextException("mac check failed");
        }
        throw new InvalidCipherTextException("Data too short");
    }

    private void t(n1 n1Var) {
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        int length = n1Var.a().length;
        byte[] bArr4 = new byte[length];
        System.arraycopy(this.f50823k, 0, bArr, 4, 12);
        this.f50813a.a(true, n1Var);
        this.f50813a.d(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr3, 0, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.f50813a.d(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr3, 8, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.f50813a.d(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr4, 0, 8);
        bArr[0] = (byte) (bArr[0] + 1);
        this.f50813a.d(bArr, 0, bArr2, 0);
        System.arraycopy(bArr2, 0, bArr4, 8, 8);
        if (length == 32) {
            bArr[0] = (byte) (bArr[0] + 1);
            this.f50813a.d(bArr, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr4, 16, 8);
            bArr[0] = (byte) (bArr[0] + 1);
            this.f50813a.d(bArr, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr4, 24, 8);
        }
        this.f50813a.a(true, new n1(bArr4));
        v(bArr3, 0, 16, bArr2);
        z(bArr2);
        this.f50814b.init(bArr2);
        this.f50824l |= 1;
    }

    private int u(byte[] bArr, byte[] bArr2, int i10) {
        byte[] c10 = this.f50819g.c();
        byte[] p10 = org.bouncycastle.util.a.p(bArr);
        p10[15] = (byte) (p10[15] | Byte.MIN_VALUE);
        byte[] bArr3 = new byte[16];
        int size = this.f50819g.size();
        int i11 = 0;
        while (size > 0) {
            this.f50813a.d(p10, 0, bArr3, 0);
            int min = Math.min(16, size);
            C(bArr3, c10, i11, min);
            System.arraycopy(bArr3, 0, bArr2, i10 + i11, min);
            size -= min;
            i11 += min;
            y(p10);
        }
        return this.f50819g.size();
    }

    /* access modifiers changed from: private */
    public static void v(byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = 0;
        int i13 = 15;
        while (i12 < i11) {
            bArr2[i13] = bArr[i10 + i12];
            i12++;
            i13--;
        }
    }

    /* access modifiers changed from: private */
    public void w(byte[] bArr) {
        B(this.f50815c, bArr);
        this.f50814b.a(this.f50815c);
    }

    private void x() {
        byte[] bArr = new byte[16];
        org.bouncycastle.util.o.z(this.f50818f.b() * 8, bArr, 0);
        org.bouncycastle.util.o.z(this.f50817e.b() * 8, bArr, 8);
        w(bArr);
    }

    private static void y(byte[] bArr) {
        int i10 = 0;
        while (i10 < 4) {
            byte b10 = (byte) (bArr[i10] + 1);
            bArr[i10] = b10;
            if (b10 == 0) {
                i10++;
            } else {
                return;
            }
        }
    }

    private static void z(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            byte b10 = bArr[i11];
            bArr[i11] = (byte) (i10 | ((b10 >> 1) & 127));
            i10 = (b10 & 1) == 0 ? 0 : -128;
        }
        if (i10 != 0) {
            bArr[0] = (byte) (bArr[0] ^ f50810s);
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        n1 n1Var;
        byte[] bArr;
        byte[] bArr2;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            bArr2 = aVar.a();
            bArr = aVar.d();
            n1Var = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            n1Var = (n1) v1Var.b();
            bArr2 = null;
        } else {
            throw new IllegalArgumentException("invalid parameters passed to GCM-SIV");
        }
        if (bArr == null || bArr.length != 12) {
            throw new IllegalArgumentException("Invalid nonce");
        } else if (n1Var == null || !(n1Var.a().length == 16 || n1Var.a().length == 32)) {
            throw new IllegalArgumentException("Invalid key");
        } else {
            this.f50821i = z10;
            this.f50822j = bArr2;
            this.f50823k = bArr;
            t(n1Var);
            A();
        }
    }

    public String b() {
        return this.f50813a.b() + "-GCM-SIV";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        q(i11);
        p(bArr, i10, i11, false);
        if (this.f50821i) {
            this.f50819g.write(bArr, i10, i11);
            this.f50818f.e(bArr, i10, i11);
        } else {
            this.f50820h.write(bArr, i10, i11);
        }
        return 0;
    }

    public int d(int i10) {
        return 0;
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        q(0);
        p(bArr, i10, e(0), true);
        if (this.f50821i) {
            byte[] n10 = n();
            int u10 = u(n10, bArr, i10) + 16;
            System.arraycopy(n10, 0, bArr, i10 + this.f50819g.size(), 16);
            byte[] bArr2 = this.f50825m;
            System.arraycopy(n10, 0, bArr2, 0, bArr2.length);
            A();
            return u10;
        }
        s();
        int size = this.f50819g.size();
        System.arraycopy(this.f50819g.c(), 0, bArr, i10, size);
        A();
        return size;
    }

    public int e(int i10) {
        if (this.f50821i) {
            return i10 + this.f50819g.size() + 16;
        }
        int size = i10 + this.f50820h.size();
        if (size > 16) {
            return size - 16;
        }
        return 0;
    }

    public f f() {
        return this.f50813a;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
        q(1);
        if (this.f50821i) {
            this.f50819g.write(b10);
            this.f50818f.d(b10);
            return 0;
        }
        this.f50820h.write(b10);
        return 0;
    }

    public byte[] getMac() {
        return org.bouncycastle.util.a.p(this.f50825m);
    }

    public void h(byte b10) {
        o(1);
        this.f50817e.d(b10);
    }

    public void i(byte[] bArr, int i10, int i11) {
        o(i11);
        p(bArr, i10, i11, false);
        this.f50817e.e(bArr, i10, i11);
    }

    public void reset() {
        A();
    }
}
