package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class d1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a2 f100617a;

    /* renamed from: b  reason: collision with root package name */
    private final b f100618b;

    public d1(a2 a2Var, b bVar) {
        this.f100617a = a2Var;
        this.f100618b = bVar;
    }

    public static d1 K(Object obj) {
        if (obj instanceof d1) {
            return (d1) obj;
        }
        f0 a02 = f0.a0(obj);
        return new d1(a2.f0(a02.c0(0)), b.K(a02.c0(1)));
    }

    public b J() {
        return this.f100618b;
    }

    public a2 L() {
        return this.f100617a;
    }

    public c0 o() {
        return i2.e(this.f100617a, this.f100618b);
    }
}
