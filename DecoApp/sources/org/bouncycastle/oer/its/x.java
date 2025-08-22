package org.bouncycastle.oer.its;

import java.util.Iterator;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    private final g0 f100860a;

    /* renamed from: b  reason: collision with root package name */
    private final z f100861b;

    public x(g0 g0Var, z zVar) {
        this.f100860a = g0Var;
        this.f100861b = zVar;
    }

    public static x L(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        g0 n02 = g0.n0(it2.next());
        return it2.hasNext() ? new x(n02, z.Z(it2.next())) : new x(n02, (z) null);
    }

    public g0 J() {
        return this.f100860a;
    }

    public z K() {
        return this.f100861b;
    }

    public c0 o() {
        return i2.e(this.f100860a, this.f100861b);
    }
}
