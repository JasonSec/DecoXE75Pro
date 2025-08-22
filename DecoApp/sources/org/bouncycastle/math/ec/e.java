package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Random;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.j;
import vo.o;

public abstract class e {

    /* renamed from: i  reason: collision with root package name */
    public static final int f100201i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f100202j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f100203k = 2;

    /* renamed from: l  reason: collision with root package name */
    public static final int f100204l = 3;

    /* renamed from: m  reason: collision with root package name */
    public static final int f100205m = 4;

    /* renamed from: n  reason: collision with root package name */
    public static final int f100206n = 5;

    /* renamed from: o  reason: collision with root package name */
    public static final int f100207o = 6;

    /* renamed from: p  reason: collision with root package name */
    public static final int f100208p = 7;

    /* renamed from: a  reason: collision with root package name */
    protected org.bouncycastle.math.field.b f100209a;

    /* renamed from: b  reason: collision with root package name */
    protected f f100210b;

    /* renamed from: c  reason: collision with root package name */
    protected f f100211c;

    /* renamed from: d  reason: collision with root package name */
    protected BigInteger f100212d;

    /* renamed from: e  reason: collision with root package name */
    protected BigInteger f100213e;

    /* renamed from: f  reason: collision with root package name */
    protected int f100214f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected org.bouncycastle.math.ec.endo.a f100215g = null;

    /* renamed from: h  reason: collision with root package name */
    protected h f100216h = null;

    class a extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100217a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f100218b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f100219c;

        a(int i10, int i11, byte[] bArr) {
            this.f100217a = i10;
            this.f100218b = i11;
            this.f100219c = bArr;
        }

        private i d(byte[] bArr, byte[] bArr2) {
            e eVar = e.this;
            return eVar.i(eVar.n(new BigInteger(1, bArr)), e.this.n(new BigInteger(1, bArr2)));
        }

        public int a() {
            return this.f100217a;
        }

        public i b(int i10) {
            int i11;
            int i12 = this.f100218b;
            byte[] bArr = new byte[i12];
            byte[] bArr2 = new byte[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < this.f100217a; i14++) {
                int i15 = ((i14 ^ i10) - 1) >> 31;
                int i16 = 0;
                while (true) {
                    i11 = this.f100218b;
                    if (i16 >= i11) {
                        break;
                    }
                    byte b10 = bArr[i16];
                    byte[] bArr3 = this.f100219c;
                    bArr[i16] = (byte) (b10 ^ (bArr3[i13 + i16] & i15));
                    bArr2[i16] = (byte) ((bArr3[(i11 + i13) + i16] & i15) ^ bArr2[i16]);
                    i16++;
                }
                i13 += i11 * 2;
            }
            return d(bArr, bArr2);
        }

        public i c(int i10) {
            int i11 = this.f100218b;
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[i11];
            int i12 = i10 * i11 * 2;
            int i13 = 0;
            while (true) {
                int i14 = this.f100218b;
                if (i13 >= i14) {
                    return d(bArr, bArr2);
                }
                byte[] bArr3 = this.f100219c;
                bArr[i13] = bArr3[i12 + i13];
                bArr2[i13] = bArr3[i14 + i12 + i13];
                i13++;
            }
        }
    }

    public static abstract class b extends e {

        /* renamed from: q  reason: collision with root package name */
        private BigInteger[] f100221q = null;

        protected b(int i10, int i11, int i12, int i13) {
            super(J(i10, i11, i12, i13));
        }

        private static org.bouncycastle.math.field.b J(int i10, int i11, int i12, int i13) {
            if (i11 == 0) {
                throw new IllegalArgumentException("k1 must be > 0");
            } else if (i12 == 0) {
                if (i13 == 0) {
                    return org.bouncycastle.math.field.c.a(new int[]{0, i11, i10});
                }
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            } else if (i12 <= i11) {
                throw new IllegalArgumentException("k2 must be > k1");
            } else if (i13 > i12) {
                return org.bouncycastle.math.field.c.a(new int[]{0, i11, i12, i13, i10});
            } else {
                throw new IllegalArgumentException("k3 must be > k2");
            }
        }

        private static BigInteger L(SecureRandom secureRandom, int i10) {
            BigInteger f10;
            do {
                f10 = org.bouncycastle.util.b.f(i10, secureRandom);
            } while (f10.signum() <= 0);
            return f10;
        }

        public static BigInteger M(int i10, int[] iArr, BigInteger bigInteger) {
            return new o(bigInteger).K(i10, iArr).k0();
        }

        public boolean B(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= v();
        }

        public f F(SecureRandom secureRandom) {
            return n(org.bouncycastle.util.b.f(v(), secureRandom));
        }

        public f G(SecureRandom secureRandom) {
            int v10 = v();
            return n(L(secureRandom, v10)).k(n(L(secureRandom, v10)));
        }

        /* access modifiers changed from: package-private */
        public synchronized BigInteger[] K() {
            if (this.f100221q == null) {
                this.f100221q = x.i(this);
            }
            return this.f100221q;
        }

        public boolean N() {
            return this.f100212d != null && this.f100213e != null && this.f100211c.i() && (this.f100210b.j() || this.f100210b.i());
        }

        /* access modifiers changed from: protected */
        public f O(f fVar) {
            f fVar2;
            f.a aVar = (f.a) fVar;
            boolean x10 = aVar.x();
            if (x10 && aVar.y() != 0) {
                return null;
            }
            int v10 = v();
            if ((v10 & 1) != 0) {
                f w10 = aVar.w();
                if (x10 || w10.p().a(w10).a(fVar).j()) {
                    return w10;
                }
                return null;
            } else if (fVar.j()) {
                return fVar;
            } else {
                f n10 = n(d.f100194a);
                Random random = new Random();
                do {
                    f n11 = n(new BigInteger(v10, random));
                    f fVar3 = fVar;
                    fVar2 = n10;
                    for (int i10 = 1; i10 < v10; i10++) {
                        f p10 = fVar3.p();
                        fVar2 = fVar2.p().a(p10.k(n11));
                        fVar3 = p10.a(fVar);
                    }
                    if (!fVar3.j()) {
                        return null;
                    }
                } while (fVar2.p().a(fVar2).j());
                return fVar2;
            }
        }

        public i h(BigInteger bigInteger, BigInteger bigInteger2) {
            f n10 = n(bigInteger);
            f n11 = n(bigInteger2);
            int s10 = s();
            if (s10 == 5 || s10 == 6) {
                if (!n10.j()) {
                    n11 = n11.d(n10).a(n10);
                } else if (!n11.p().equals(q())) {
                    throw new IllegalArgumentException();
                }
            }
            return i(n10, n11);
        }

        /* access modifiers changed from: protected */
        public i l(int i10, BigInteger bigInteger) {
            f fVar;
            f n10 = n(bigInteger);
            if (n10.j()) {
                fVar = q().o();
            } else {
                f O = O(n10.p().h().k(q()).a(o()).a(n10));
                if (O != null) {
                    boolean u10 = O.u();
                    boolean z10 = true;
                    if (i10 != 1) {
                        z10 = false;
                    }
                    if (u10 != z10) {
                        O = O.b();
                    }
                    int s10 = s();
                    fVar = (s10 == 5 || s10 == 6) ? O.a(n10) : O.k(n10);
                } else {
                    fVar = null;
                }
            }
            if (fVar != null) {
                return i(n10, fVar);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }
    }

    public static abstract class c extends e {
        protected c(BigInteger bigInteger) {
            super(org.bouncycastle.math.field.c.b(bigInteger));
        }

        private static BigInteger J(SecureRandom secureRandom, BigInteger bigInteger) {
            BigInteger f10;
            do {
                f10 = org.bouncycastle.util.b.f(bigInteger.bitLength(), secureRandom);
            } while (f10.compareTo(bigInteger) >= 0);
            return f10;
        }

        private static BigInteger K(SecureRandom secureRandom, BigInteger bigInteger) {
            while (true) {
                BigInteger f10 = org.bouncycastle.util.b.f(bigInteger.bitLength(), secureRandom);
                if (f10.signum() > 0 && f10.compareTo(bigInteger) < 0) {
                    return f10;
                }
            }
        }

        public boolean B(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(u().c()) < 0;
        }

        public f F(SecureRandom secureRandom) {
            BigInteger c10 = u().c();
            return n(J(secureRandom, c10)).k(n(J(secureRandom, c10)));
        }

        public f G(SecureRandom secureRandom) {
            BigInteger c10 = u().c();
            return n(K(secureRandom, c10)).k(n(K(secureRandom, c10)));
        }

        /* access modifiers changed from: protected */
        public i l(int i10, BigInteger bigInteger) {
            f n10 = n(bigInteger);
            f o10 = n10.p().a(this.f100210b).k(n10).a(this.f100211c).o();
            if (o10 != null) {
                boolean u10 = o10.u();
                boolean z10 = true;
                if (i10 != 1) {
                    z10 = false;
                }
                if (u10 != z10) {
                    o10 = o10.n();
                }
                return i(n10, o10);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }
    }

    public class d {

        /* renamed from: a  reason: collision with root package name */
        protected int f100222a;

        /* renamed from: b  reason: collision with root package name */
        protected org.bouncycastle.math.ec.endo.a f100223b;

        /* renamed from: c  reason: collision with root package name */
        protected h f100224c;

        d(int i10, org.bouncycastle.math.ec.endo.a aVar, h hVar) {
            this.f100222a = i10;
            this.f100223b = aVar;
            this.f100224c = hVar;
        }

        public e a() {
            if (e.this.H(this.f100222a)) {
                e d10 = e.this.d();
                if (d10 != e.this) {
                    synchronized (d10) {
                        d10.f100214f = this.f100222a;
                        d10.f100215g = this.f100223b;
                        d10.f100216h = this.f100224c;
                    }
                    return d10;
                }
                throw new IllegalStateException("implementation returned current curve");
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        public d b(int i10) {
            this.f100222a = i10;
            return this;
        }

        public d c(org.bouncycastle.math.ec.endo.a aVar) {
            this.f100223b = aVar;
            return this;
        }

        public d d(h hVar) {
            this.f100224c = hVar;
            return this;
        }
    }

    /* renamed from: org.bouncycastle.math.ec.e$e  reason: collision with other inner class name */
    public static class C0667e extends b {

        /* renamed from: w  reason: collision with root package name */
        private static final int f100226w = 6;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public int f100227r;

        /* renamed from: s  reason: collision with root package name */
        private int f100228s;

        /* renamed from: t  reason: collision with root package name */
        private int f100229t;

        /* renamed from: u  reason: collision with root package name */
        private int f100230u;

        /* renamed from: v  reason: collision with root package name */
        private i.d f100231v;

        /* renamed from: org.bouncycastle.math.ec.e$e$a */
        class a extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f100232a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f100233b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ long[] f100234c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int[] f100235d;

            a(int i10, int i11, long[] jArr, int[] iArr) {
                this.f100232a = i10;
                this.f100233b = i11;
                this.f100234c = jArr;
                this.f100235d = iArr;
            }

            private i d(long[] jArr, long[] jArr2) {
                return C0667e.this.i(new f.c(C0667e.this.f100227r, this.f100235d, new o(jArr)), new f.c(C0667e.this.f100227r, this.f100235d, new o(jArr2)));
            }

            public int a() {
                return this.f100232a;
            }

            public i b(int i10) {
                int i11;
                long[] E = o.E(this.f100233b);
                long[] E2 = o.E(this.f100233b);
                int i12 = 0;
                for (int i13 = 0; i13 < this.f100232a; i13++) {
                    long j10 = (long) (((i13 ^ i10) - 1) >> 31);
                    int i14 = 0;
                    while (true) {
                        i11 = this.f100233b;
                        if (i14 >= i11) {
                            break;
                        }
                        long j11 = E[i14];
                        long[] jArr = this.f100234c;
                        E[i14] = j11 ^ (jArr[i12 + i14] & j10);
                        E2[i14] = E2[i14] ^ (jArr[(i11 + i12) + i14] & j10);
                        i14++;
                    }
                    i12 += i11 * 2;
                }
                return d(E, E2);
            }

            public i c(int i10) {
                long[] E = o.E(this.f100233b);
                long[] E2 = o.E(this.f100233b);
                int i11 = i10 * this.f100233b * 2;
                int i12 = 0;
                while (true) {
                    int i13 = this.f100233b;
                    if (i12 >= i13) {
                        return d(E, E2);
                    }
                    long[] jArr = this.f100234c;
                    E[i12] = jArr[i11 + i12];
                    E2[i12] = jArr[i13 + i11 + i12];
                    i12++;
                }
            }
        }

        public C0667e(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, i12, i13, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public C0667e(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i10, i11, i12, i13);
            this.f100227r = i10;
            this.f100228s = i11;
            this.f100229t = i12;
            this.f100230u = i13;
            this.f100212d = bigInteger3;
            this.f100213e = bigInteger4;
            this.f100231v = new i.d(this, (f) null, (f) null);
            this.f100210b = n(bigInteger);
            this.f100211c = n(bigInteger2);
            this.f100214f = 6;
        }

        protected C0667e(int i10, int i11, int i12, int i13, f fVar, f fVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i10, i11, i12, i13);
            this.f100227r = i10;
            this.f100228s = i11;
            this.f100229t = i12;
            this.f100230u = i13;
            this.f100212d = bigInteger;
            this.f100213e = bigInteger2;
            this.f100231v = new i.d(this, (f) null, (f) null);
            this.f100210b = fVar;
            this.f100211c = fVar2;
            this.f100214f = 6;
        }

        public C0667e(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public C0667e(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        public boolean H(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 6;
        }

        public int Q() {
            return this.f100228s;
        }

        public int R() {
            return this.f100229t;
        }

        public int S() {
            return this.f100230u;
        }

        public int T() {
            return this.f100227r;
        }

        public boolean U() {
            return this.f100229t == 0 && this.f100230u == 0;
        }

        /* access modifiers changed from: protected */
        public e d() {
            return new C0667e(this.f100227r, this.f100228s, this.f100229t, this.f100230u, this.f100210b, this.f100211c, this.f100212d, this.f100213e);
        }

        public g f(i[] iVarArr, int i10, int i11) {
            int i12 = (this.f100227r + 63) >>> 6;
            int[] iArr = U() ? new int[]{this.f100228s} : new int[]{this.f100228s, this.f100229t, this.f100230u};
            long[] jArr = new long[(i11 * i12 * 2)];
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                i iVar = iVarArr[i10 + i14];
                ((f.c) iVar.n()).f100271j.k(jArr, i13);
                int i15 = i13 + i12;
                ((f.c) iVar.o()).f100271j.k(jArr, i15);
                i13 = i15 + i12;
            }
            return new a(i11, i12, jArr, iArr);
        }

        /* access modifiers changed from: protected */
        public h g() {
            return N() ? new c0() : e.super.g();
        }

        /* access modifiers changed from: protected */
        public i i(f fVar, f fVar2) {
            return new i.d(this, fVar, fVar2);
        }

        /* access modifiers changed from: protected */
        public i j(f fVar, f fVar2, f[] fVarArr) {
            return new i.d(this, fVar, fVar2, fVarArr);
        }

        public f n(BigInteger bigInteger) {
            return new f.c(this.f100227r, this.f100228s, this.f100229t, this.f100230u, bigInteger);
        }

        public int v() {
            return this.f100227r;
        }

        public i w() {
            return this.f100231v;
        }
    }

    public static class f extends c {

        /* renamed from: t  reason: collision with root package name */
        private static final int f100237t = 4;

        /* renamed from: q  reason: collision with root package name */
        BigInteger f100238q;

        /* renamed from: r  reason: collision with root package name */
        BigInteger f100239r;

        /* renamed from: s  reason: collision with root package name */
        i.e f100240s;

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, (BigInteger) null, (BigInteger) null);
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.f100238q = bigInteger;
            this.f100239r = f.d.w(bigInteger);
            this.f100240s = new i.e(this, (f) null, (f) null);
            this.f100210b = n(bigInteger2);
            this.f100211c = n(bigInteger3);
            this.f100212d = bigInteger4;
            this.f100213e = bigInteger5;
            this.f100214f = 4;
        }

        protected f(BigInteger bigInteger, BigInteger bigInteger2, f fVar, f fVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.f100238q = bigInteger;
            this.f100239r = bigInteger2;
            this.f100240s = new i.e(this, (f) null, (f) null);
            this.f100210b = fVar;
            this.f100211c = fVar2;
            this.f100212d = bigInteger3;
            this.f100213e = bigInteger4;
            this.f100214f = 4;
        }

        public i A(i iVar) {
            int s10;
            if (this == iVar.i() || s() != 2 || iVar.v() || ((s10 = iVar.i().s()) != 2 && s10 != 3 && s10 != 4)) {
                return e.super.A(iVar);
            }
            return new i.e(this, n(iVar.f100277b.v()), n(iVar.f100278c.v()), new f[]{n(iVar.f100279d[0].v())});
        }

        public boolean H(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 2 || i10 == 4;
        }

        public BigInteger L() {
            return this.f100238q;
        }

        /* access modifiers changed from: protected */
        public e d() {
            return new f(this.f100238q, this.f100239r, this.f100210b, this.f100211c, this.f100212d, this.f100213e);
        }

        /* access modifiers changed from: protected */
        public i i(f fVar, f fVar2) {
            return new i.e(this, fVar, fVar2);
        }

        /* access modifiers changed from: protected */
        public i j(f fVar, f fVar2, f[] fVarArr) {
            return new i.e(this, fVar, fVar2, fVarArr);
        }

        public f n(BigInteger bigInteger) {
            return new f.d(this.f100238q, this.f100239r, bigInteger);
        }

        public int v() {
            return this.f100238q.bitLength();
        }

        public i w() {
            return this.f100240s;
        }
    }

    protected e(org.bouncycastle.math.field.b bVar) {
        this.f100209a = bVar;
    }

    public static int[] p() {
        return new int[]{0, 1, 2, 3, 4, 5, 6, 7};
    }

    public i A(i iVar) {
        if (this == iVar.i()) {
            return iVar;
        }
        if (iVar.v()) {
            return w();
        }
        i B = iVar.B();
        return h(B.q().v(), B.r().v());
    }

    public abstract boolean B(BigInteger bigInteger);

    public void C(i[] iVarArr) {
        D(iVarArr, 0, iVarArr.length, (f) null);
    }

    public void D(i[] iVarArr, int i10, int i11, f fVar) {
        c(iVarArr, i10, i11);
        int s10 = s();
        if (s10 != 0 && s10 != 5) {
            f[] fVarArr = new f[i11];
            int[] iArr = new int[i11];
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = i10 + i13;
                i iVar = iVarArr[i14];
                if (iVar != null && (fVar != null || !iVar.w())) {
                    fVarArr[i12] = iVar.s(0);
                    iArr[i12] = i14;
                    i12++;
                }
            }
            if (i12 != 0) {
                c.r(fVarArr, 0, i12, fVar);
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = iArr[i15];
                    iVarArr[i16] = iVarArr[i16].C(fVarArr[i15]);
                }
            }
        } else if (fVar != null) {
            throw new IllegalArgumentException("'iso' not valid for affine coordinates");
        }
    }

    public q E(i iVar, String str, p pVar) {
        Hashtable hashtable;
        q a10;
        a(iVar);
        synchronized (iVar) {
            hashtable = iVar.f100280e;
            if (hashtable == null) {
                hashtable = new Hashtable(4);
                iVar.f100280e = hashtable;
            }
        }
        synchronized (hashtable) {
            q qVar = (q) hashtable.get(str);
            a10 = pVar.a(qVar);
            if (a10 != qVar) {
                hashtable.put(str, a10);
            }
        }
        return a10;
    }

    public abstract f F(SecureRandom secureRandom);

    public abstract f G(SecureRandom secureRandom);

    public boolean H(int i10) {
        return i10 == 0;
    }

    public i I(BigInteger bigInteger, BigInteger bigInteger2) {
        i h10 = h(bigInteger, bigInteger2);
        if (h10.x()) {
            return h10;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    /* access modifiers changed from: protected */
    public void a(i iVar) {
        if (iVar == null || this != iVar.i()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    /* access modifiers changed from: protected */
    public void b(i[] iVarArr) {
        c(iVarArr, 0, iVarArr.length);
    }

    /* access modifiers changed from: protected */
    public void c(i[] iVarArr, int i10, int i11) {
        if (iVarArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        } else if (i10 < 0 || i11 < 0 || i10 > iVarArr.length - i11) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        } else {
            int i12 = 0;
            while (i12 < i11) {
                i iVar = iVarArr[i10 + i12];
                if (iVar == null || this == iVar.i()) {
                    i12++;
                } else {
                    throw new IllegalArgumentException("'points' entries must be null or on this curve");
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract e d();

    public synchronized d e() {
        return new d(this.f100214f, this.f100215g, this.f100216h);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof e) && m((e) obj));
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int v10 = (v() + 7) >>> 3;
        byte[] bArr = new byte[(i11 * v10 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            byte[] byteArray = iVar.n().v().toByteArray();
            byte[] byteArray2 = iVar.o().v().toByteArray();
            int i14 = 1;
            int i15 = byteArray.length > v10 ? 1 : 0;
            int length = byteArray.length - i15;
            if (byteArray2.length <= v10) {
                i14 = 0;
            }
            int length2 = byteArray2.length - i14;
            int i16 = i12 + v10;
            System.arraycopy(byteArray, i15, bArr, i16 - length, length);
            i12 = i16 + v10;
            System.arraycopy(byteArray2, i14, bArr, i12 - length2, length2);
        }
        return new a(i11, v10, bArr);
    }

    /* access modifiers changed from: protected */
    public h g() {
        org.bouncycastle.math.ec.endo.a aVar = this.f100215g;
        return aVar instanceof org.bouncycastle.math.ec.endo.d ? new n(this, (org.bouncycastle.math.ec.endo.d) aVar) : new z();
    }

    public i h(BigInteger bigInteger, BigInteger bigInteger2) {
        return i(n(bigInteger), n(bigInteger2));
    }

    public int hashCode() {
        return (u().hashCode() ^ j.e(o().v().hashCode(), 8)) ^ j.e(q().v().hashCode(), 16);
    }

    /* access modifiers changed from: protected */
    public abstract i i(f fVar, f fVar2);

    /* access modifiers changed from: protected */
    public abstract i j(f fVar, f fVar2, f[] fVarArr);

    public i k(byte[] bArr) {
        i iVar;
        int v10 = (v() + 7) / 8;
        boolean z10 = false;
        byte b10 = bArr[0];
        if (b10 != 0) {
            if (b10 == 2 || b10 == 3) {
                if (bArr.length == v10 + 1) {
                    iVar = l(b10 & 1, org.bouncycastle.util.b.j(bArr, 1, v10));
                    if (!iVar.u(true, true)) {
                        throw new IllegalArgumentException("Invalid point");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
            } else if (b10 != 4) {
                if (b10 != 6 && b10 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b10, 16));
                } else if (bArr.length == (v10 * 2) + 1) {
                    BigInteger j10 = org.bouncycastle.util.b.j(bArr, 1, v10);
                    BigInteger j11 = org.bouncycastle.util.b.j(bArr, v10 + 1, v10);
                    boolean testBit = j11.testBit(0);
                    if (b10 == 7) {
                        z10 = true;
                    }
                    if (testBit == z10) {
                        iVar = I(j10, j11);
                    } else {
                        throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
            } else if (bArr.length == (v10 * 2) + 1) {
                iVar = I(org.bouncycastle.util.b.j(bArr, 1, v10), org.bouncycastle.util.b.j(bArr, v10 + 1, v10));
            } else {
                throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
            }
        } else if (bArr.length == 1) {
            iVar = w();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b10 == 0 || !iVar.v()) {
            return iVar;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    /* access modifiers changed from: protected */
    public abstract i l(int i10, BigInteger bigInteger);

    public boolean m(e eVar) {
        return this == eVar || (eVar != null && u().equals(eVar.u()) && o().v().equals(eVar.o().v()) && q().v().equals(eVar.q().v()));
    }

    public abstract f n(BigInteger bigInteger);

    public f o() {
        return this.f100210b;
    }

    public f q() {
        return this.f100211c;
    }

    public BigInteger r() {
        return this.f100213e;
    }

    public int s() {
        return this.f100214f;
    }

    public org.bouncycastle.math.ec.endo.a t() {
        return this.f100215g;
    }

    public org.bouncycastle.math.field.b u() {
        return this.f100209a;
    }

    public abstract int v();

    public abstract i w();

    public h x() {
        if (this.f100216h == null) {
            this.f100216h = g();
        }
        return this.f100216h;
    }

    public BigInteger y() {
        return this.f100212d;
    }

    public q z(i iVar, String str) {
        Hashtable hashtable;
        q qVar;
        a(iVar);
        synchronized (iVar) {
            hashtable = iVar.f100280e;
        }
        if (hashtable == null) {
            return null;
        }
        synchronized (hashtable) {
            qVar = (q) hashtable.get(str);
        }
        return qVar;
    }
}
