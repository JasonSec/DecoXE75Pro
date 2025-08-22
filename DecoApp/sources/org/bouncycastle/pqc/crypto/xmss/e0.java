package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.util.g;
import org.bouncycastle.util.o;

public final class e0 extends r implements j0, g {

    /* renamed from: g  reason: collision with root package name */
    private final d0 f101961g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f101962h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f101963i;

    /* renamed from: j  reason: collision with root package name */
    private final byte[] f101964j;

    /* renamed from: k  reason: collision with root package name */
    private final byte[] f101965k;

    /* renamed from: l  reason: collision with root package name */
    private volatile BDS f101966l;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final d0 f101967a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f101968b = 0;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f101969c = -1;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public byte[] f101970d = null;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public byte[] f101971e = null;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public byte[] f101972f = null;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public byte[] f101973g = null;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public BDS f101974h = null;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public byte[] f101975i = null;

        public b(d0 d0Var) {
            this.f101967a = d0Var;
        }

        public e0 j() {
            return new e0(this);
        }

        public b k(BDS bds) {
            this.f101974h = bds;
            return this;
        }

        public b l(int i10) {
            this.f101968b = i10;
            return this;
        }

        public b m(int i10) {
            this.f101969c = i10;
            return this;
        }

        public b n(byte[] bArr) {
            this.f101975i = k0.d(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f101972f = k0.d(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f101973g = k0.d(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f101971e = k0.d(bArr);
            return this;
        }

        public b r(byte[] bArr) {
            this.f101970d = k0.d(bArr);
            return this;
        }
    }

    private e0(b bVar) {
        super(true, bVar.f101967a.f());
        d0 a10 = bVar.f101967a;
        this.f101961g = a10;
        if (a10 != null) {
            int h10 = a10.h();
            byte[] b10 = bVar.f101975i;
            if (b10 != null) {
                int b11 = a10.b();
                int a11 = o.a(b10, 0);
                if (k0.n(b11, (long) a11)) {
                    this.f101962h = k0.i(b10, 4, h10);
                    int i10 = 4 + h10;
                    this.f101963i = k0.i(b10, i10, h10);
                    int i11 = i10 + h10;
                    this.f101964j = k0.i(b10, i11, h10);
                    int i12 = i11 + h10;
                    this.f101965k = k0.i(b10, i12, h10);
                    int i13 = i12 + h10;
                    try {
                        BDS bds = (BDS) k0.g(k0.i(b10, i13, b10.length - i13), BDS.class);
                        if (bds.getIndex() == a11) {
                            this.f101966l = bds.withWOTSDigest(bVar.f101967a.g());
                            return;
                        }
                        throw new IllegalStateException("serialized BDS has wrong index");
                    } catch (IOException e10) {
                        throw new IllegalArgumentException(e10.getMessage(), e10);
                    } catch (ClassNotFoundException e11) {
                        throw new IllegalArgumentException(e11.getMessage(), e11);
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else {
                byte[] c10 = bVar.f101970d;
                if (c10 == null) {
                    this.f101962h = new byte[h10];
                } else if (c10.length == h10) {
                    this.f101962h = c10;
                } else {
                    throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
                }
                byte[] d10 = bVar.f101971e;
                if (d10 == null) {
                    this.f101963i = new byte[h10];
                } else if (d10.length == h10) {
                    this.f101963i = d10;
                } else {
                    throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
                }
                byte[] e12 = bVar.f101972f;
                if (e12 == null) {
                    this.f101964j = new byte[h10];
                } else if (e12.length == h10) {
                    this.f101964j = e12;
                } else {
                    throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
                }
                byte[] f10 = bVar.f101973g;
                if (f10 == null) {
                    this.f101965k = new byte[h10];
                } else if (f10.length == h10) {
                    this.f101965k = f10;
                } else {
                    throw new IllegalArgumentException("size of root needs to be equal size of digest");
                }
                BDS g10 = bVar.f101974h;
                this.f101966l = g10 == null ? (bVar.f101968b >= (1 << a10.b()) + -2 || e12 == null || c10 == null) ? new BDS(a10, (1 << a10.b()) - 1, bVar.f101968b) : new BDS(a10, e12, c10, (g) new g.b().e(), bVar.f101968b) : g10;
                if (bVar.f101969c >= 0 && bVar.f101969c != this.f101966l.getMaxIndex()) {
                    throw new IllegalArgumentException("maxIndex set but not reflected in state");
                }
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public e0 g(int i10) {
        e0 j10;
        if (i10 >= 1) {
            synchronized (this) {
                long j11 = (long) i10;
                if (j11 <= getUsagesRemaining()) {
                    j10 = new b(this.f101961g).r(this.f101962h).q(this.f101963i).o(this.f101964j).p(this.f101965k).l(i()).k(this.f101966l.withMaxIndex((this.f101966l.getIndex() + i10) - 1, this.f101961g.g())).j();
                    if (j11 == getUsagesRemaining()) {
                        this.f101966l = new BDS(this.f101961g, this.f101966l.getMaxIndex(), i() + i10);
                    } else {
                        g gVar = (g) new g.b().e();
                        for (int i11 = 0; i11 != i10; i11++) {
                            this.f101966l = this.f101966l.getNextState(this.f101964j, this.f101962h, gVar);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
            }
            return j10;
        }
        throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
    }

    public byte[] getEncoded() throws IOException {
        byte[] r10;
        synchronized (this) {
            r10 = r();
        }
        return r10;
    }

    public long getUsagesRemaining() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (long) ((this.f101966l.getMaxIndex() - i()) + 1);
        }
        return maxIndex;
    }

    /* access modifiers changed from: package-private */
    public BDS h() {
        return this.f101966l;
    }

    public int i() {
        return this.f101966l.getIndex();
    }

    public e0 j() {
        e0 g10;
        synchronized (this) {
            g10 = g(1);
        }
        return g10;
    }

    public d0 k() {
        return this.f101961g;
    }

    public byte[] l() {
        return k0.d(this.f101964j);
    }

    public byte[] m() {
        return k0.d(this.f101965k);
    }

    public byte[] n() {
        return k0.d(this.f101963i);
    }

    public byte[] o() {
        return k0.d(this.f101962h);
    }

    /* access modifiers changed from: package-private */
    public e0 p() {
        synchronized (this) {
            this.f101966l = this.f101966l.getIndex() < this.f101966l.getMaxIndex() ? this.f101966l.getNextState(this.f101964j, this.f101962h, (g) new g.b().e()) : new BDS(this.f101961g, this.f101966l.getMaxIndex(), this.f101966l.getMaxIndex() + 1);
        }
        return this;
    }

    public byte[] r() {
        byte[] B;
        synchronized (this) {
            int h10 = this.f101961g.h();
            byte[] bArr = new byte[(h10 + 4 + h10 + h10 + h10)];
            o.h(this.f101966l.getIndex(), bArr, 0);
            k0.f(bArr, this.f101962h, 4);
            int i10 = 4 + h10;
            k0.f(bArr, this.f101963i, i10);
            int i11 = i10 + h10;
            k0.f(bArr, this.f101964j, i11);
            k0.f(bArr, this.f101965k, i11 + h10);
            try {
                B = org.bouncycastle.util.a.B(bArr, k0.s(this.f101966l));
            } catch (IOException e10) {
                throw new RuntimeException("error serializing bds state: " + e10.getMessage());
            }
        }
        return B;
    }
}
