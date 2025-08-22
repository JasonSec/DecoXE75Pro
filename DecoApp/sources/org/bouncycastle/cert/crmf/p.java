package org.bouncycastle.cert.crmf;

import gn.b;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.y;

public class p implements e {

    /* renamed from: b  reason: collision with root package name */
    private static final y f97916b = b.f87673d;

    /* renamed from: a  reason: collision with root package name */
    private final r0 f97917a;

    public p(String str) {
        this.f97917a = new p2(str);
    }

    public p(r0 r0Var) {
        this.f97917a = r0Var;
    }

    public y getType() {
        return f97916b;
    }

    public h getValue() {
        return this.f97917a;
    }
}
