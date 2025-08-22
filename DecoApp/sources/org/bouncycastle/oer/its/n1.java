package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class n1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<a1> f100749a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private List<a1> f100750a = new ArrayList();

        public a a(a1... a1VarArr) {
            this.f100750a.addAll(Arrays.asList(a1VarArr));
            return this;
        }

        public n1 b() {
            return new n1(this.f100750a);
        }

        public a c(List<a1> list) {
            this.f100750a.addAll(list);
            return this;
        }
    }

    public n1(List<a1> list) {
        this.f100749a = Collections.unmodifiableList(list);
    }

    public static a J() {
        return new a();
    }

    public static n1 K(Object obj) {
        if (obj instanceof n1) {
            return (n1) obj;
        }
        f0 a02 = f0.a0(obj);
        ArrayList arrayList = new ArrayList();
        Enumeration d02 = a02.d0();
        while (d02.hasMoreElements()) {
            arrayList.add(a1.Q(d02.nextElement()));
        }
        return new a().c(arrayList).b();
    }

    public c0 o() {
        return new j2((h[]) this.f100749a.toArray(new a1[0]));
    }
}
