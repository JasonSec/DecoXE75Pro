package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.g;

public final class x extends v implements j0, g {

    /* renamed from: c  reason: collision with root package name */
    private final w f102073c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f102074d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f102075e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f102076f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f102077g;

    /* renamed from: h  reason: collision with root package name */
    private volatile long f102078h;

    /* renamed from: i  reason: collision with root package name */
    private volatile BDSStateMap f102079i;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f102080j;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final w f102081a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public long f102082b = 0;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public long f102083c = -1;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public byte[] f102084d = null;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public byte[] f102085e = null;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public byte[] f102086f = null;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public byte[] f102087g = null;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public BDSStateMap f102088h = null;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public byte[] f102089i = null;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public d0 f102090j = null;

        public b(w wVar) {
            this.f102081a = wVar;
        }

        public x k() {
            return new x(this);
        }

        public b l(BDSStateMap bDSStateMap) {
            if (bDSStateMap.getMaxIndex() == 0) {
                this.f102088h = new BDSStateMap(bDSStateMap, (1 << this.f102081a.a()) - 1);
            } else {
                this.f102088h = bDSStateMap;
            }
            return this;
        }

        public b m(long j10) {
            this.f102082b = j10;
            return this;
        }

        public b n(long j10) {
            this.f102083c = j10;
            return this;
        }

        public b o(byte[] bArr) {
            this.f102089i = k0.d(bArr);
            this.f102090j = this.f102081a.j();
            return this;
        }

        public b p(byte[] bArr) {
            this.f102086f = k0.d(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f102087g = k0.d(bArr);
            return this;
        }

        public b r(byte[] bArr) {
            this.f102085e = k0.d(bArr);
            return this;
        }

        public b s(byte[] bArr) {
            this.f102084d = k0.d(bArr);
            return this;
        }
    }

    private x(b bVar) {
        super(true, bVar.f102081a.e());
        w a10 = bVar.f102081a;
        this.f102073c = a10;
        if (a10 != null) {
            int g10 = a10.g();
            byte[] b10 = bVar.f102089i;
            if (b10 == null) {
                this.f102078h = bVar.f102082b;
                byte[] e10 = bVar.f102084d;
                if (e10 == null) {
                    this.f102074d = new byte[g10];
                } else if (e10.length == g10) {
                    this.f102074d = e10;
                } else {
                    throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
                }
                byte[] f10 = bVar.f102085e;
                if (f10 == null) {
                    this.f102075e = new byte[g10];
                } else if (f10.length == g10) {
                    this.f102075e = f10;
                } else {
                    throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
                }
                byte[] g11 = bVar.f102086f;
                if (g11 == null) {
                    this.f102076f = new byte[g10];
                } else if (g11.length == g10) {
                    this.f102076f = g11;
                } else {
                    throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
                }
                byte[] h10 = bVar.f102087g;
                if (h10 == null) {
                    this.f102077g = new byte[g10];
                } else if (h10.length == g10) {
                    this.f102077g = h10;
                } else {
                    throw new IllegalArgumentException("size of root needs to be equal size of digest");
                }
                BDSStateMap i10 = bVar.f102088h;
                if (i10 == null) {
                    i10 = (!k0.n(a10.a(), bVar.f102082b) || g11 == null || e10 == null) ? new BDSStateMap(bVar.f102083c + 1) : new BDSStateMap(a10, bVar.f102082b, g11, e10);
                }
                this.f102079i = i10;
                if (bVar.f102083c >= 0 && bVar.f102083c != this.f102079i.getMaxIndex()) {
                    throw new IllegalArgumentException("maxIndex set but not reflected in state");
                }
            } else if (bVar.f102090j != null) {
                int a11 = a10.a();
                int i11 = (a11 + 7) / 8;
                this.f102078h = k0.b(b10, 0, i11);
                if (k0.n(a11, this.f102078h)) {
                    int i12 = i11 + 0;
                    this.f102074d = k0.i(b10, i12, g10);
                    int i13 = i12 + g10;
                    this.f102075e = k0.i(b10, i13, g10);
                    int i14 = i13 + g10;
                    this.f102076f = k0.i(b10, i14, g10);
                    int i15 = i14 + g10;
                    this.f102077g = k0.i(b10, i15, g10);
                    int i16 = i15 + g10;
                    try {
                        this.f102079i = ((BDSStateMap) k0.g(k0.i(b10, i16, b10.length - i16), BDSStateMap.class)).withWOTSDigest(bVar.f102090j.g());
                    } catch (IOException e11) {
                        throw new IllegalArgumentException(e11.getMessage(), e11);
                    } catch (ClassNotFoundException e12) {
                        throw new IllegalArgumentException(e12.getMessage(), e12);
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else {
                throw new NullPointerException("xmss == null");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public x g(int i10) {
        x k10;
        if (i10 >= 1) {
            synchronized (this) {
                long j10 = (long) i10;
                if (j10 <= getUsagesRemaining()) {
                    k10 = new b(this.f102073c).s(this.f102074d).r(this.f102075e).p(this.f102076f).q(this.f102077g).m(i()).l(new BDSStateMap(this.f102079i, (i() + j10) - 1)).k();
                    for (int i11 = 0; i11 != i10; i11++) {
                        p();
                    }
                } else {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
            }
            return k10;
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
            maxIndex = (this.f102079i.getMaxIndex() - i()) + 1;
        }
        return maxIndex;
    }

    /* access modifiers changed from: package-private */
    public BDSStateMap h() {
        return this.f102079i;
    }

    public long i() {
        return this.f102078h;
    }

    public x j() {
        x g10;
        synchronized (this) {
            g10 = g(1);
        }
        return g10;
    }

    public w k() {
        return this.f102073c;
    }

    public byte[] l() {
        return k0.d(this.f102076f);
    }

    public byte[] m() {
        return k0.d(this.f102077g);
    }

    public byte[] n() {
        return k0.d(this.f102075e);
    }

    public byte[] o() {
        return k0.d(this.f102074d);
    }

    /* access modifiers changed from: package-private */
    public x p() {
        synchronized (this) {
            if (i() < this.f102079i.getMaxIndex()) {
                this.f102079i.updateState(this.f102073c, this.f102078h, this.f102076f, this.f102074d);
                this.f102078h++;
            } else {
                this.f102078h = this.f102079i.getMaxIndex() + 1;
                this.f102079i = new BDSStateMap(this.f102079i.getMaxIndex());
            }
            this.f102080j = false;
        }
        return this;
    }

    public byte[] r() {
        byte[] B;
        synchronized (this) {
            int g10 = this.f102073c.g();
            int a10 = (this.f102073c.a() + 7) / 8;
            byte[] bArr = new byte[(a10 + g10 + g10 + g10 + g10)];
            k0.f(bArr, k0.t(this.f102078h, a10), 0);
            int i10 = a10 + 0;
            k0.f(bArr, this.f102074d, i10);
            int i11 = i10 + g10;
            k0.f(bArr, this.f102075e, i11);
            int i12 = i11 + g10;
            k0.f(bArr, this.f102076f, i12);
            k0.f(bArr, this.f102077g, i12 + g10);
            try {
                B = org.bouncycastle.util.a.B(bArr, k0.s(this.f102079i));
            } catch (IOException e10) {
                throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
            }
        }
        return B;
    }
}
