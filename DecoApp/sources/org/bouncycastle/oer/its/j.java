package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private final g0 f100699a;

    /* renamed from: b  reason: collision with root package name */
    private final List<x> f100700b;

    public j(g0 g0Var, List<x> list) {
        this.f100699a = g0Var;
        this.f100700b = list;
    }

    public static j L(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        g0 n02 = g0.n0(it2.next());
        ArrayList arrayList = new ArrayList();
        while (it2.hasNext()) {
            arrayList.add(x.L(it2.next()));
        }
        return new j(n02, arrayList);
    }

    public g0 J() {
        return this.f100699a;
    }

    public List<x> K() {
        return this.f100700b;
    }

    public c0 o() {
        return i2.e(this.f100699a, i2.d(this.f100700b));
    }
}
