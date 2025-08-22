package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95865a;

    /* renamed from: b  reason: collision with root package name */
    private g0 f95866b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f95867c;

    /* renamed from: d  reason: collision with root package name */
    private q f95868d;

    /* renamed from: e  reason: collision with root package name */
    private h0 f95869e;

    /* renamed from: f  reason: collision with root package name */
    private z f95870f;

    /* renamed from: g  reason: collision with root package name */
    private h0 f95871g;

    public d(g0 g0Var, h0 h0Var, q qVar, h0 h0Var2, z zVar, h0 h0Var3) {
        this.f95865a = new t(0);
        this.f95866b = g0Var;
        this.f95867c = h0Var;
        if (h0Var.size() != 0) {
            this.f95868d = qVar;
            this.f95869e = h0Var2;
            if (qVar.K().T(k.f95921t4) || !(h0Var2 == null || h0Var2.size() == 0)) {
                this.f95870f = zVar;
                this.f95871g = h0Var3;
                return;
            }
            throw new IllegalArgumentException("authAttrs must be present with non-data content");
        }
        throw new IllegalArgumentException("AuthEnvelopedData requires at least 1 RecipientInfo");
    }

    private d(f0 f0Var) {
        h0 h0Var;
        t Z = t.Z(f0Var.c0(0).o());
        this.f95865a = Z;
        if (Z.d0(0)) {
            c0 o10 = f0Var.c0(1).o();
            int i10 = 2;
            if (o10 instanceof n0) {
                this.f95866b = g0.Q((n0) o10, false);
                o10 = f0Var.c0(2).o();
                i10 = 3;
            }
            h0 Z2 = h0.Z(o10);
            this.f95867c = Z2;
            if (Z2.size() != 0) {
                int i11 = i10 + 1;
                this.f95868d = q.Q(f0Var.c0(i10).o());
                int i12 = i11 + 1;
                c0 o11 = f0Var.c0(i11).o();
                if (o11 instanceof n0) {
                    this.f95869e = h0.a0((n0) o11, false);
                    c0 o12 = f0Var.c0(i12).o();
                    i12++;
                    o11 = o12;
                } else if (!this.f95868d.K().T(k.f95921t4) && ((h0Var = this.f95869e) == null || h0Var.size() == 0)) {
                    throw new IllegalArgumentException("authAttrs must be present with non-data content");
                }
                this.f95870f = z.Z(o11);
                if (f0Var.size() > i12) {
                    this.f95871g = h0.a0((n0) f0Var.c0(i12).o(), false);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("AuthEnvelopedData requires at least 1 RecipientInfo");
        }
        throw new IllegalArgumentException("AuthEnvelopedData version number must be 0");
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public static d Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public h0 J() {
        return this.f95869e;
    }

    public q K() {
        return this.f95868d;
    }

    public z S() {
        return this.f95870f;
    }

    public g0 T() {
        return this.f95866b;
    }

    public h0 V() {
        return this.f95867c;
    }

    public h0 W() {
        return this.f95871g;
    }

    public t X() {
        return this.f95865a;
    }

    public c0 o() {
        i iVar = new i(7);
        iVar.a(this.f95865a);
        g0 g0Var = this.f95866b;
        if (g0Var != null) {
            iVar.a(new n2(false, 0, (h) g0Var));
        }
        iVar.a(this.f95867c);
        iVar.a(this.f95868d);
        h0 h0Var = this.f95869e;
        if (h0Var != null) {
            iVar.a(new n2(false, 1, (h) h0Var));
        }
        iVar.a(this.f95870f);
        h0 h0Var2 = this.f95871g;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 2, (h) h0Var2));
        }
        return new i1(iVar);
    }
}
