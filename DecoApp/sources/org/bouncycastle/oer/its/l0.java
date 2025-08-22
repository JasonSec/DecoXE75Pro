package org.bouncycastle.oer.its;

import java.util.Iterator;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class l0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final h2 f100735a;

    /* renamed from: b  reason: collision with root package name */
    private final k0 f100736b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private h2 f100737a;

        /* renamed from: b  reason: collision with root package name */
        private k0 f100738b;

        public l0 a() {
            return new l0(this.f100737a, this.f100738b);
        }

        public a b(k0 k0Var) {
            this.f100738b = k0Var;
            return this;
        }

        public a c(h2 h2Var) {
            this.f100737a = h2Var;
            return this;
        }
    }

    public l0(h2 h2Var, k0 k0Var) {
        this.f100735a = h2Var;
        this.f100736b = k0Var;
    }

    public static a J() {
        return new a();
    }

    public static l0 L(Object obj) {
        if (obj instanceof l0) {
            return (l0) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        return new l0(h2.J(it2.next()), k0.L(it2.next()));
    }

    public k0 K() {
        return this.f100736b;
    }

    public h2 Q() {
        return this.f100735a;
    }

    public c0 o() {
        return i2.e(this.f100735a, this.f100736b);
    }
}
