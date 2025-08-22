package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.params.j2;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.m;

public class m0 implements v, m {

    /* renamed from: b  reason: collision with root package name */
    public static final int f34400b = 256;

    /* renamed from: c  reason: collision with root package name */
    public static final int f34401c = 512;

    /* renamed from: d  reason: collision with root package name */
    public static final int f34402d = 1024;

    /* renamed from: a  reason: collision with root package name */
    private n0 f34403a;

    public m0(int i10, int i11) {
        this.f34403a = new n0(i10, i11);
        a((j2) null);
    }

    public m0(m0 m0Var) {
        this.f34403a = new n0(m0Var.f34403a);
    }

    public void a(j2 j2Var) {
        this.f34403a.j(j2Var);
    }

    public String b() {
        return "Skein-" + (this.f34403a.g() * 8) + "-" + (this.f34403a.h() * 8);
    }

    public m copy() {
        return new m0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        return this.f34403a.f(bArr, i10);
    }

    public int e() {
        return this.f34403a.h();
    }

    public int h() {
        return this.f34403a.g();
    }

    public void i(m mVar) {
        this.f34403a.i(((m0) mVar).f34403a);
    }

    public void reset() {
        this.f34403a.n();
    }

    public void update(byte b10) {
        this.f34403a.s(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f34403a.t(bArr, i10, i11);
    }
}
