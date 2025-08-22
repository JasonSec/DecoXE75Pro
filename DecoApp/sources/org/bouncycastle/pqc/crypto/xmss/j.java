package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.s;

final class j {

    /* renamed from: a  reason: collision with root package name */
    private final c0 f102024a;

    /* renamed from: b  reason: collision with root package name */
    private final int f102025b;

    /* renamed from: c  reason: collision with root package name */
    private final int f102026c;

    /* renamed from: d  reason: collision with root package name */
    private final int f102027d;

    /* renamed from: e  reason: collision with root package name */
    private final int f102028e;

    /* renamed from: f  reason: collision with root package name */
    private final int f102029f;

    /* renamed from: g  reason: collision with root package name */
    private final y f102030g;

    protected j(y yVar) {
        if (yVar != null) {
            this.f102030g = yVar;
            s a10 = c.a(yVar);
            int j10 = k0.j(a10);
            this.f102025b = j10;
            this.f102026c = 16;
            int ceil = (int) Math.ceil(((double) (j10 * 8)) / ((double) k0.q(16)));
            this.f102028e = ceil;
            int floor = ((int) Math.floor((double) (k0.q((16 - 1) * ceil) / k0.q(16)))) + 1;
            this.f102029f = floor;
            int i10 = ceil + floor;
            this.f102027d = i10;
            i c10 = i.c(a10.b(), j10, 16, i10);
            this.f102024a = c10;
            if (c10 == null) {
                throw new IllegalArgumentException("cannot find OID for digest algorithm: " + a10.b());
            }
            return;
        }
        throw new NullPointerException("treeDigest == null");
    }

    /* access modifiers changed from: protected */
    public int a() {
        return this.f102027d;
    }

    /* access modifiers changed from: protected */
    public int b() {
        return this.f102028e;
    }

    /* access modifiers changed from: protected */
    public int c() {
        return this.f102029f;
    }

    /* access modifiers changed from: protected */
    public c0 d() {
        return this.f102024a;
    }

    public y e() {
        return this.f102030g;
    }

    /* access modifiers changed from: protected */
    public int f() {
        return this.f102025b;
    }

    /* access modifiers changed from: protected */
    public int g() {
        return this.f102026c;
    }
}
