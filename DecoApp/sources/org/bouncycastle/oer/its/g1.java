package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class g1 extends w implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final f2 f100681a;

    /* renamed from: b  reason: collision with root package name */
    private final f2 f100682b;

    public g1(f2 f2Var, f2 f2Var2) {
        this.f100681a = f2Var;
        this.f100682b = f2Var2;
    }

    public static g1 J(Object obj) {
        if (obj instanceof g1) {
            return (g1) obj;
        }
        f0 a02 = f0.a0(obj);
        return new g1(f2.J(a02.c0(0)), f2.J(a02.c0(1)));
    }

    public f2 K() {
        return this.f100681a;
    }

    public f2 L() {
        return this.f100682b;
    }

    public c0 o() {
        return new j2(new h[]{this.f100681a, this.f100682b});
    }
}
