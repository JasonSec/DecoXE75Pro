package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;
import org.bouncycastle.util.a;

public final class y0 implements k {

    /* renamed from: a  reason: collision with root package name */
    private final n1 f51183a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51184b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f51185c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f51186d;

    public y0(n1 n1Var, int i10, byte[] bArr) {
        this(n1Var, i10, bArr, false);
    }

    public y0(n1 n1Var, int i10, byte[] bArr, boolean z10) {
        this.f51183a = n1Var;
        this.f51184b = i10;
        this.f51185c = a.p(bArr);
        this.f51186d = z10;
    }

    public n1 a() {
        return this.f51183a;
    }

    public int b() {
        return this.f51184b;
    }

    public byte[] c() {
        return a.p(this.f51185c);
    }

    public boolean d() {
        return this.f51186d;
    }
}
