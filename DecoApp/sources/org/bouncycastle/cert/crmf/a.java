package org.bouncycastle.cert.crmf;

import gn.b;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.y;

public class a implements e {

    /* renamed from: b  reason: collision with root package name */
    private static final y f97826b = b.f87674e;

    /* renamed from: a  reason: collision with root package name */
    private final r0 f97827a;

    public a(String str) {
        this.f97827a = new p2(str);
    }

    public a(r0 r0Var) {
        this.f97827a = r0Var;
    }

    public y getType() {
        return f97826b;
    }

    public h getValue() {
        return this.f97827a;
    }
}
