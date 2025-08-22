package org.bouncycastle.oer.its;

import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class l1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final List<j0> f100739a;

    public l1(List<j0> list) {
        this.f100739a = Collections.unmodifiableList(list);
    }

    public static l1 K(Object obj) {
        return obj instanceof l1 ? (l1) obj : new l1(i2.a(j0.class, f0.a0(obj)));
    }

    public List<j0> J() {
        return this.f100739a;
    }

    public c0 o() {
        return new j2((h[]) this.f100739a.toArray(new h[0]));
    }
}
