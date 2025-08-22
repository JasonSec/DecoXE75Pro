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

public class p1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<c1> f100765a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<c1> f100766a = new ArrayList<>();

        public a a(c1... c1VarArr) {
            this.f100766a.addAll(Arrays.asList(c1VarArr));
            return this;
        }

        public p1 b() {
            return new p1(this.f100766a);
        }
    }

    public p1(List<c1> list) {
        this.f100765a = Collections.unmodifiableList(list);
    }

    public static a J() {
        return new a();
    }

    public static p1 K(Object obj) {
        if (obj instanceof p1) {
            return (p1) obj;
        }
        Enumeration d02 = f0.a0(obj).d0();
        ArrayList arrayList = new ArrayList();
        while (d02.hasMoreElements()) {
            arrayList.add(c1.K(d02.nextElement()));
        }
        return new p1(arrayList);
    }

    public c0 o() {
        i iVar = new i();
        for (c1 a10 : this.f100765a) {
            iVar.a(a10);
        }
        return new j2(iVar);
    }
}
