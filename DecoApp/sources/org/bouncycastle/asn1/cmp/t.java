package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private u f95787a;

    public t() {
        this.f95787a = d2.f96091b;
    }

    private t(u uVar) {
        this.f95787a = uVar;
    }

    public static t J(Object obj) {
        if (obj == null || (obj instanceof t)) {
            return (t) obj;
        }
        if (obj instanceof u) {
            return new t((u) obj);
        }
        throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public c0 o() {
        return this.f95787a;
    }
}
