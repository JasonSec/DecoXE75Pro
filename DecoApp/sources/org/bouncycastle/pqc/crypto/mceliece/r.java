package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.e;

public class r extends m {

    /* renamed from: c  reason: collision with root package name */
    private int f101614c;

    /* renamed from: d  reason: collision with root package name */
    private int f101615d;

    /* renamed from: e  reason: collision with root package name */
    private e f101616e;

    public r(int i10, int i11, e eVar) {
        super(false, (o) null);
        this.f101614c = i10;
        this.f101615d = i11;
        this.f101616e = new e(eVar);
    }

    public e g() {
        return this.f101616e;
    }

    public int h() {
        return this.f101616e.d();
    }

    public int i() {
        return this.f101614c;
    }

    public int j() {
        return this.f101615d;
    }
}
