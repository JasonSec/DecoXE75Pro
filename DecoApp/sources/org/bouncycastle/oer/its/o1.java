package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class o1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<b1> f100760a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private List<b1> f100761a = new ArrayList();

        public o1 a() {
            return new o1(this.f100761a);
        }

        public a b(b1... b1VarArr) {
            for (int i10 = 0; i10 != b1VarArr.length; i10++) {
                this.f100761a.add(b1VarArr[i10]);
            }
            return this;
        }

        public a c(List<b1> list) {
            this.f100761a = list;
            return this;
        }
    }

    public o1(List<b1> list) {
        this.f100760a = Collections.unmodifiableList(list);
    }

    public static a J() {
        return new a();
    }

    public static o1 K(Object obj) {
        if (obj instanceof o1) {
            return (o1) obj;
        }
        Enumeration d02 = f0.a0(obj).d0();
        ArrayList arrayList = new ArrayList();
        while (d02.hasMoreElements()) {
            arrayList.add(b1.K(d02.nextElement()));
        }
        return new a().c(arrayList).a();
    }

    public List<b1> L() {
        return this.f100760a;
    }

    public c0 o() {
        i iVar = new i();
        for (b1 a10 : this.f100760a) {
            iVar.a(a10);
        }
        return new j2(iVar);
    }
}
