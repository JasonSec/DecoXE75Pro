package org.bouncycastle.oer.its;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class i1 extends w implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final h1 f100693a;

    /* renamed from: b  reason: collision with root package name */
    private final List<g2> f100694b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private h1 f100695a;

        /* renamed from: b  reason: collision with root package name */
        private List<g2> f100696b;

        public i1 a() {
            return new i1(this.f100695a, this.f100696b);
        }

        public a b(h1 h1Var) {
            this.f100695a = h1Var;
            return this;
        }

        public a c(g2... g2VarArr) {
            this.f100696b.addAll(Arrays.asList(g2VarArr));
            return this;
        }

        public a d(List<g2> list) {
            this.f100696b = list;
            return this;
        }
    }

    public i1(h1 h1Var, List<g2> list) {
        this.f100693a = h1Var;
        this.f100694b = Collections.unmodifiableList(list);
    }

    public static i1 J(Object obj) {
        if (obj instanceof i1) {
            return (i1) obj;
        }
        f0 a02 = f0.a0(0);
        a aVar = new a();
        aVar.b(h1.L(a02.c0(0)));
        Iterator<h> it2 = f0.a0(a02.c0(1)).iterator();
        while (it2.hasNext()) {
            aVar.c(g2.J(it2.next()));
        }
        return aVar.a();
    }

    public c0 o() {
        return i2.e(this.f100693a, i2.d(this.f100694b));
    }
}
