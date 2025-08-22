package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class a extends w {

    /* renamed from: d  reason: collision with root package name */
    protected static final int f97033d = 1;

    /* renamed from: e  reason: collision with root package name */
    protected static final int f97034e = 999;

    /* renamed from: f  reason: collision with root package name */
    protected static final int f97035f = 1;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f97036g = 999;

    /* renamed from: a  reason: collision with root package name */
    t f97037a;

    /* renamed from: b  reason: collision with root package name */
    t f97038b;

    /* renamed from: c  reason: collision with root package name */
    t f97039c;

    protected a() {
    }

    private a(f0 f0Var) {
        this.f97037a = null;
        this.f97038b = null;
        this.f97039c = null;
        for (int i10 = 0; i10 < f0Var.size(); i10++) {
            if (f0Var.c0(i10) instanceof t) {
                this.f97037a = (t) f0Var.c0(i10);
            } else if (!(f0Var.c0(i10) instanceof n0)) {
                continue;
            } else {
                n0 n0Var = (n0) f0Var.c0(i10);
                int n10 = n0Var.n();
                if (n10 == 0) {
                    t a02 = t.a0(n0Var, false);
                    this.f97038b = a02;
                    int i02 = a02.i0();
                    if (i02 < 1 || i02 > 999) {
                        throw new IllegalArgumentException("Invalid millis field : not in (1..999)");
                    }
                } else if (n10 == 1) {
                    t a03 = t.a0(n0Var, false);
                    this.f97039c = a03;
                    int i03 = a03.i0();
                    if (i03 < 1 || i03 > 999) {
                        throw new IllegalArgumentException("Invalid micros field : not in (1..999)");
                    }
                } else {
                    throw new IllegalArgumentException("Invalid tag number");
                }
            }
        }
    }

    public a(t tVar, t tVar2, t tVar3) {
        int i02;
        int i03;
        if (tVar2 != null && ((i03 = tVar2.i0()) < 1 || i03 > 999)) {
            throw new IllegalArgumentException("Invalid millis field : not in (1..999)");
        } else if (tVar3 == null || ((i02 = tVar3.i0()) >= 1 && i02 <= 999)) {
            this.f97037a = tVar;
            this.f97038b = tVar2;
            this.f97039c = tVar3;
        } else {
            throw new IllegalArgumentException("Invalid micros field : not in (1..999)");
        }
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public t K() {
        return this.f97039c;
    }

    public t L() {
        return this.f97038b;
    }

    public t Q() {
        return this.f97037a;
    }

    public c0 o() {
        i iVar = new i(3);
        t tVar = this.f97037a;
        if (tVar != null) {
            iVar.a(tVar);
        }
        t tVar2 = this.f97038b;
        if (tVar2 != null) {
            iVar.a(new n2(false, 0, (h) tVar2));
        }
        t tVar3 = this.f97039c;
        if (tVar3 != null) {
            iVar.a(new n2(false, 1, (h) tVar3));
        }
        return new j2(iVar);
    }
}
