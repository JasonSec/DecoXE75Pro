package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.n0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.j2;
import org.bouncycastle.crypto.params.n1;

public class t implements a0 {

    /* renamed from: b  reason: collision with root package name */
    public static final int f50628b = 256;

    /* renamed from: c  reason: collision with root package name */
    public static final int f50629c = 512;

    /* renamed from: d  reason: collision with root package name */
    public static final int f50630d = 1024;

    /* renamed from: a  reason: collision with root package name */
    private n0 f50631a;

    public t(int i10, int i11) {
        this.f50631a = new n0(i10, i11);
    }

    public t(t tVar) {
        this.f50631a = new n0(tVar.f50631a);
    }

    public void a(k kVar) throws IllegalArgumentException {
        j2 j2Var;
        if (kVar instanceof j2) {
            j2Var = (j2) kVar;
        } else if (kVar instanceof n1) {
            j2Var = new j2.b().c(((n1) kVar).a()).a();
        } else {
            throw new IllegalArgumentException("Invalid parameter passed to Skein MAC init - " + kVar.getClass().getName());
        }
        if (j2Var.b() != null) {
            this.f50631a.j(j2Var);
            return;
        }
        throw new IllegalArgumentException("Skein MAC requires a key parameter.");
    }

    public String b() {
        return "Skein-MAC-" + (this.f50631a.g() * 8) + "-" + (this.f50631a.h() * 8);
    }

    public int c() {
        return this.f50631a.h();
    }

    public int doFinal(byte[] bArr, int i10) {
        return this.f50631a.f(bArr, i10);
    }

    public void reset() {
        this.f50631a.n();
    }

    public void update(byte b10) {
        this.f50631a.s(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f50631a.t(bArr, i10, i11);
    }
}
