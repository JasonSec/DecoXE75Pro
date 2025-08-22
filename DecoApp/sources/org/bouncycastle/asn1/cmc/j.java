package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.cmc.i;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final h f95590a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95591b;

    /* renamed from: c  reason: collision with root package name */
    private r0 f95592c;

    /* renamed from: d  reason: collision with root package name */
    private i.a f95593d;

    public j(h hVar, a aVar) {
        this.f95590a = hVar;
        this.f95591b = new j2((h) aVar);
    }

    public j(h hVar, a[] aVarArr) {
        this.f95590a = hVar;
        this.f95591b = new j2((h[]) aVarArr);
    }

    public i a() {
        return new i(this.f95590a, this.f95591b, this.f95592c, this.f95593d);
    }

    public j b(e eVar) {
        this.f95593d = new i.a(eVar);
        return this;
    }

    public j c(c0 c0Var) {
        this.f95593d = new i.a(c0Var);
        return this;
    }

    public j d(String str) {
        this.f95592c = new p2(str);
        return this;
    }
}
