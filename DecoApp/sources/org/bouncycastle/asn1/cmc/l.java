package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final h f95603a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95604b;

    /* renamed from: c  reason: collision with root package name */
    private r0 f95605c;

    /* renamed from: d  reason: collision with root package name */
    private z f95606d;

    public l(h hVar, a aVar) {
        this.f95603a = hVar;
        this.f95604b = new j2((h) aVar);
    }

    public l(h hVar, a[] aVarArr) {
        this.f95603a = hVar;
        this.f95604b = new j2((h[]) aVarArr);
    }

    public k a() {
        return new k(this.f95603a, this.f95604b, this.f95605c, this.f95606d);
    }

    public l b(e eVar) {
        this.f95606d = new z(eVar);
        return this;
    }

    public l c(r rVar) {
        this.f95606d = new z(rVar);
        return this;
    }

    public l d(c0 c0Var) {
        this.f95606d = new z(c0Var);
        return this;
    }

    public l e(String str) {
        this.f95605c = new p2(str);
        return this;
    }
}
