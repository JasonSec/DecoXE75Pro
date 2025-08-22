package org.bouncycastle.oer.its;

import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class r1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<g1> f100787a;

    public r1(List<g1> list) {
        this.f100787a = Collections.unmodifiableList(list);
    }

    public static r1 J(Object obj) {
        return obj instanceof r1 ? (r1) obj : new r1(i2.a(g1.class, f0.a0(obj)));
    }

    public List<g1> K() {
        return this.f100787a;
    }

    public c0 o() {
        return i2.d(this.f100787a);
    }
}
