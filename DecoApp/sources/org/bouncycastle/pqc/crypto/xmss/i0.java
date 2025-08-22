package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.pqc.crypto.xmss.h0;
import org.bouncycastle.util.a;
import zo.g;

public class i0 implements g {

    /* renamed from: a  reason: collision with root package name */
    private e0 f102017a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f102018b;

    /* renamed from: c  reason: collision with root package name */
    private d0 f102019c;

    /* renamed from: d  reason: collision with root package name */
    private h f102020d;

    /* renamed from: e  reason: collision with root package name */
    private e f102021e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f102022f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f102023g;

    private m f(byte[] bArr, g gVar) {
        if (bArr.length != this.f102019c.h()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (gVar != null) {
            h hVar = this.f102020d;
            hVar.l(hVar.k(this.f102017a.o(), gVar), this.f102017a.l());
            return this.f102020d.m(bArr, gVar);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }

    public void a(boolean z10, k kVar) {
        d0 d0Var;
        if (z10) {
            this.f102022f = true;
            this.f102023g = false;
            e0 e0Var = (e0) kVar;
            this.f102017a = e0Var;
            d0Var = e0Var.k();
        } else {
            this.f102022f = false;
            f0 f0Var = (f0) kVar;
            this.f102018b = f0Var;
            d0Var = f0Var.g();
        }
        this.f102019c = d0Var;
        h i10 = this.f102019c.i();
        this.f102020d = i10;
        this.f102021e = i10.d();
    }

    public byte[] b(byte[] bArr) {
        byte[] r10;
        if (bArr == null) {
            throw new NullPointerException("message == null");
        } else if (this.f102022f) {
            e0 e0Var = this.f102017a;
            if (e0Var != null) {
                synchronized (e0Var) {
                    if (this.f102017a.getUsagesRemaining() <= 0) {
                        throw new ExhaustedPrivateKeyException("no usages of private key remaining");
                    } else if (!this.f102017a.h().getAuthenticationPath().isEmpty()) {
                        try {
                            int i10 = this.f102017a.i();
                            this.f102023g = true;
                            long j10 = (long) i10;
                            byte[] d10 = this.f102021e.d(this.f102017a.n(), k0.t(j10, 32));
                            r10 = new h0.b(this.f102019c).l(i10).m(d10).h(f(this.f102021e.c(a.C(d10, this.f102017a.m(), k0.t(j10, this.f102019c.h())), bArr), (g) new g.b().p(i10).e())).f(this.f102017a.h().getAuthenticationPath()).e().r();
                        } finally {
                            this.f102017a.h().markUsed();
                            this.f102017a.p();
                        }
                    } else {
                        throw new IllegalStateException("not initialized");
                    }
                }
                return r10;
            }
            throw new IllegalStateException("signing key no longer usable");
        } else {
            throw new IllegalStateException("signer not initialized for signature generation");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.crypto.params.c c() {
        /*
            r3 = this;
            org.bouncycastle.pqc.crypto.xmss.e0 r0 = r3.f102017a
            monitor-enter(r0)
            boolean r1 = r3.f102023g     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x000e
            org.bouncycastle.pqc.crypto.xmss.e0 r1 = r3.f102017a     // Catch:{ all -> 0x001a }
            r2 = 0
            r3.f102017a = r2     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r1
        L_0x000e:
            org.bouncycastle.pqc.crypto.xmss.e0 r1 = r3.f102017a     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0018
            org.bouncycastle.pqc.crypto.xmss.e0 r2 = r1.j()     // Catch:{ all -> 0x001a }
            r3.f102017a = r2     // Catch:{ all -> 0x001a }
        L_0x0018:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r1
        L_0x001a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.xmss.i0.c():org.bouncycastle.crypto.params.c");
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        h0 k10 = new h0.b(this.f102019c).n(bArr2).e();
        int d10 = k10.d();
        this.f102020d.l(new byte[this.f102019c.h()], this.f102018b.h());
        long j10 = (long) d10;
        byte[] c10 = this.f102021e.c(a.C(k10.e(), this.f102018b.i(), k0.t(j10, this.f102019c.h())), bArr);
        int b10 = this.f102019c.b();
        int k11 = k0.k(j10, b10);
        return a.I(l0.a(this.f102020d, b10, c10, k10, (g) new g.b().p(d10).e(), k11).getValue(), this.f102018b.i());
    }

    public long e() {
        return this.f102017a.getUsagesRemaining();
    }
}
