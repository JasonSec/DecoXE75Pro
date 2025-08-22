package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.e;

public class h extends d {

    /* renamed from: c  reason: collision with root package name */
    private int f101548c;

    /* renamed from: d  reason: collision with root package name */
    private int f101549d;

    /* renamed from: e  reason: collision with root package name */
    private e f101550e;

    public h(int i10, int i11, e eVar, String str) {
        super(false, str);
        this.f101548c = i10;
        this.f101549d = i11;
        this.f101550e = new e(eVar);
    }

    public e g() {
        return this.f101550e;
    }

    public int h() {
        return this.f101550e.d();
    }

    public int i() {
        return this.f101548c;
    }

    public int j() {
        return this.f101549d;
    }
}
