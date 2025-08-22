package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.u;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: a  reason: collision with root package name */
    private v f96318a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f96319b = true;

    public w() {
    }

    public w(v vVar) {
        this.f96318a = vVar;
    }

    public static w J(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if ((obj instanceof u) || org.bouncycastle.asn1.w.H(obj, 5)) {
            return new w();
        }
        if (obj != null) {
            return new w(v.J(obj));
        }
        return null;
    }

    public v K() {
        return this.f96318a;
    }

    public boolean L() {
        return this.f96319b;
    }

    public c0 o() {
        return this.f96319b ? d2.f96091b : this.f96318a.o();
    }
}
