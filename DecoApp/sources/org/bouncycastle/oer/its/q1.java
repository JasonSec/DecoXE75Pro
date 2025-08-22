package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class q1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<f1> f100776a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private List<f1> f100777a;

        public a a(f1... f1VarArr) {
            if (this.f100777a == null) {
                this.f100777a = new ArrayList();
            }
            this.f100777a.addAll(Arrays.asList(f1VarArr));
            return this;
        }

        public q1 b() {
            return new q1(this.f100777a);
        }

        public a c(List<f1> list) {
            this.f100777a = list;
            return this;
        }
    }

    public q1(List<f1> list) {
        this.f100776a = Collections.unmodifiableList(list);
    }

    public static q1 J(Object obj) {
        if (obj instanceof q1) {
            return (q1) obj;
        }
        Enumeration d02 = f0.a0(obj).d0();
        ArrayList arrayList = new ArrayList();
        while (d02.hasMoreElements()) {
            arrayList.add(f1.a(d02.nextElement()));
        }
        return new a().c(arrayList).b();
    }

    public List<f1> K() {
        return this.f100776a;
    }

    public c0 o() {
        return new j2(new i());
    }
}
