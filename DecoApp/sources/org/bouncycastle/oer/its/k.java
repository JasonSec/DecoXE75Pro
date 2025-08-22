package org.bouncycastle.oer.its;

import java.util.Iterator;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final h2 f100711a;

    /* renamed from: b  reason: collision with root package name */
    private final u1 f100712b;

    public k(h2 h2Var, u1 u1Var) {
        this.f100711a = h2Var;
        this.f100712b = u1Var;
    }

    public k J(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        return new k(h2.J(it2.next()), u1.L(it2.next()));
    }

    public h2 K() {
        return this.f100711a;
    }

    public u1 L() {
        return this.f100712b;
    }

    public c0 o() {
        return i2.e(this.f100711a, this.f100712b);
    }
}
