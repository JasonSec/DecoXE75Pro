package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private final h f95582a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95583b;

    /* renamed from: c  reason: collision with root package name */
    private final r0 f95584c;

    /* renamed from: d  reason: collision with root package name */
    private final a f95585d;

    public static class a extends w implements g {

        /* renamed from: a  reason: collision with root package name */
        private final e f95586a;

        /* renamed from: b  reason: collision with root package name */
        private final c0 f95587b;

        a(c0 c0Var) {
            this((e) null, c0Var);
        }

        a(e eVar) {
            this(eVar, (c0) null);
        }

        private a(e eVar, c0 c0Var) {
            this.f95586a = eVar;
            this.f95587b = c0Var;
        }

        /* access modifiers changed from: private */
        public static a K(Object obj) {
            if (obj instanceof a) {
                return (a) obj;
            }
            if (obj instanceof h) {
                c0 o10 = ((h) obj).o();
                if (o10 instanceof t) {
                    return new a(e.J(o10));
                }
                if (o10 instanceof f0) {
                    return new a(c0.J(o10));
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
        }

        public boolean L() {
            return this.f95586a != null;
        }

        public c0 o() {
            c0 c0Var = this.f95587b;
            return c0Var != null ? c0Var.o() : this.f95586a.o();
        }
    }

    i(h hVar, f0 f0Var, r0 r0Var, a aVar) {
        this.f95582a = hVar;
        this.f95583b = f0Var;
        this.f95584c = r0Var;
        this.f95585d = aVar;
    }

    private i(f0 f0Var) {
        h c02;
        if (f0Var.size() < 2 || f0Var.size() > 4) {
            throw new IllegalArgumentException("incorrect sequence size");
        }
        this.f95582a = h.J(f0Var.c0(0));
        this.f95583b = f0.a0(f0Var.c0(1));
        if (f0Var.size() > 3) {
            this.f95584c = r0.Z(f0Var.c0(2));
            c02 = f0Var.c0(3);
        } else {
            if (f0Var.size() <= 2) {
                this.f95584c = null;
            } else if (f0Var.c0(2) instanceof r0) {
                this.f95584c = r0.Z(f0Var.c0(2));
            } else {
                this.f95584c = null;
                c02 = f0Var.c0(2);
            }
            this.f95585d = null;
            return;
        }
        this.f95585d = a.K(c02);
    }

    public static i L(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public a[] J() {
        return k0.c(this.f95583b);
    }

    public h K() {
        return this.f95582a;
    }

    public a Q() {
        return this.f95585d;
    }

    public p2 S() {
        r0 r0Var = this.f95584c;
        return (r0Var == null || (r0Var instanceof p2)) ? (p2) r0Var : new p2(this.f95584c.getString());
    }

    public r0 T() {
        return this.f95584c;
    }

    public boolean V() {
        return this.f95585d != null;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(4);
        iVar.a(this.f95582a);
        iVar.a(this.f95583b);
        r0 r0Var = this.f95584c;
        if (r0Var != null) {
            iVar.a(r0Var);
        }
        a aVar = this.f95585d;
        if (aVar != null) {
            iVar.a(aVar);
        }
        return new j2(iVar);
    }
}
