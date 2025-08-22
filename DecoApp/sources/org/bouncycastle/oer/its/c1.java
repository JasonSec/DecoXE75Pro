package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.d;

public class c1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f100598a;

    /* renamed from: b  reason: collision with root package name */
    private final d f100599b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private t f100600a;

        /* renamed from: b  reason: collision with root package name */
        private d f100601b = d.f100550c;

        public c1 a() {
            return new c1(this.f100600a, this.f100601b);
        }

        public a b(long j10) {
            this.f100600a = new t(j10);
            return this;
        }

        public a c(t tVar) {
            this.f100600a = tVar;
            return this;
        }

        public a d(x1 x1Var) {
            this.f100601b = d.L(x1Var);
            return this;
        }
    }

    public c1(t tVar, d dVar) {
        this.f100598a = tVar;
        this.f100599b = dVar;
    }

    public c1(t tVar, x1 x1Var) {
        this.f100598a = tVar;
        this.f100599b = d.L(x1Var);
    }

    public static a J() {
        return new a();
    }

    public static c1 K(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof c1) {
            return (c1) obj;
        }
        f0 a02 = f0.a0(obj);
        return new c1(t.Z(a02.c0(0)), d.L(a02.c0(1)));
    }

    public t L() {
        return this.f100598a;
    }

    public d Q() {
        return this.f100599b;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f100598a);
        d dVar = this.f100599b;
        if (dVar != null) {
            iVar.a(dVar);
        }
        return new j2(iVar);
    }
}
