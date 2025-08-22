package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class l extends w implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final m f100731a;

    /* renamed from: b  reason: collision with root package name */
    private final List<h1> f100732b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private m f100733a;

        /* renamed from: b  reason: collision with root package name */
        private List<h1> f100734b = new ArrayList();

        public a a(h1 h1Var) {
            this.f100734b.add(h1Var);
            return this;
        }

        public l b() {
            return new l(this.f100733a, this.f100734b);
        }

        public a c(m mVar) {
            this.f100733a = mVar;
            return this;
        }

        public a d(List<h1> list) {
            this.f100734b.addAll(list);
            return this;
        }
    }

    public l(m mVar, List<h1> list) {
        this.f100731a = mVar;
        this.f100732b = Collections.unmodifiableList(list);
    }

    public static a J() {
        return new a();
    }

    public static l L(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        f0 a02 = f0.a0(obj);
        return new l(m.L(a02.c0(0)), i2.a(h1.class, f0.a0(a02.c0(1))));
    }

    public m K() {
        return this.f100731a;
    }

    public List<h1> Q() {
        return this.f100732b;
    }

    public c0 o() {
        return i2.e(this.f100731a, i2.d(this.f100732b));
    }
}
