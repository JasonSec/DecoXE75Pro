package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.its.e0;

public class s0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final e0.c f100792a;

    /* renamed from: b  reason: collision with root package name */
    private final n f100793b;

    public s0(e0.c cVar, n nVar) {
        this.f100792a = cVar;
        this.f100793b = nVar;
    }

    public static s0 L(Object obj) {
        if (obj instanceof s0) {
            return (s0) obj;
        }
        f0 a02 = f0.a0(obj);
        return new s0((e0.c) e0.J(a02.c0(0)), n.L(a02.c0(1)));
    }

    public e0.c J() {
        return this.f100792a;
    }

    public n K() {
        return this.f100793b;
    }

    public c0 o() {
        return i2.e(this.f100792a, this.f100793b);
    }
}
