package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class x0 extends w implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final List<f2> f100862a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private List<f2> f100863a = new ArrayList();

        public x0 a() {
            return new x0(this.f100863a);
        }

        public a b(List<f2> list) {
            this.f100863a = list;
            return this;
        }

        public a c(f2... f2VarArr) {
            this.f100863a.addAll(Arrays.asList(f2VarArr));
            return this;
        }
    }

    public x0(List<f2> list) {
        this.f100862a = Collections.unmodifiableList(list);
    }

    public static x0 J(Object obj) {
        if (obj instanceof x0) {
            return (x0) obj;
        }
        if (obj != null) {
            return new x0(i2.a(f2.class, f0.a0(obj)));
        }
        return null;
    }

    public List<f2> K() {
        return this.f100862a;
    }

    public c0 o() {
        return i2.d(this.f100862a);
    }
}
