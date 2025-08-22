package org.bouncycastle.oer.its;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class k1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f100722a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        List<e> f100723a = new ArrayList();

        public a a(e... eVarArr) {
            this.f100723a.addAll(Arrays.asList(eVarArr));
            return this;
        }

        public k1 b() {
            return new k1(this.f100723a);
        }
    }

    public k1(List<e> list) {
        this.f100722a = Collections.unmodifiableList(list);
    }

    public static a J() {
        return new a();
    }

    public static k1 L(Object obj) {
        if (obj instanceof k1) {
            return (k1) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        ArrayList arrayList = new ArrayList();
        while (it2.hasNext()) {
            arrayList.add(e.c(it2.next()));
        }
        return new k1(arrayList);
    }

    public List<e> K() {
        return this.f100722a;
    }

    public c0 o() {
        return i2.d(this.f100722a);
    }
}
