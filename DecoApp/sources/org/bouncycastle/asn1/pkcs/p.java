package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class p extends w implements s {

    /* renamed from: a  reason: collision with root package name */
    private m f96783a;

    /* renamed from: b  reason: collision with root package name */
    private k f96784b;

    private p(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        f0 a02 = f0.a0(((h) d02.nextElement()).o());
        h c02 = a02.c0(0);
        y yVar = s.f96867z5;
        if (c02.equals(yVar)) {
            this.f96783a = new m(yVar, q.J(a02.c0(1)));
        } else {
            this.f96783a = m.K(a02);
        }
        this.f96784b = k.K(d02.nextElement());
    }

    public p(m mVar, k kVar) {
        this.f96783a = mVar;
        this.f96784b = kVar;
    }

    public static p K(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public k J() {
        return this.f96784b;
    }

    public m L() {
        return this.f96783a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96783a);
        iVar.a(this.f96784b);
        return new j2(iVar);
    }
}
