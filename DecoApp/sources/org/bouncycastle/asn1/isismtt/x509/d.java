package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d extends w implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final int f96447b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f96448c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f96449d = 2;

    /* renamed from: a  reason: collision with root package name */
    private n0 f96450a;

    public d(int i10) {
        this.f96450a = new n2(false, 0, (h) new t((long) i10));
    }

    private d(n0 n0Var) {
        if (n0Var.n() <= 2) {
            this.f96450a = n0Var;
            return;
        }
        throw new IllegalArgumentException("Bad tag number: " + n0Var.n());
    }

    public d(o oVar) {
        this.f96450a = new n2(false, 2, (h) oVar);
    }

    public d(boolean z10, String str) {
        if (str.length() > 2) {
            throw new IllegalArgumentException("country can only be 2 characters");
        } else if (z10) {
            this.f96450a = new n2(false, 1, (h) new j2((h) new i2(str, true)));
        } else {
            i iVar = new i(2);
            iVar.a(f.f96347e);
            iVar.a(new i2(str, true));
            this.f96450a = new n2(false, 1, (h) new j2(iVar));
        }
    }

    public static d L(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (obj instanceof n0) {
            return new d((n0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public f0 J() {
        if (this.f96450a.n() != 1) {
            return null;
        }
        return f0.b0(this.f96450a, false);
    }

    public o K() {
        if (this.f96450a.n() != 2) {
            return null;
        }
        return o.e0(this.f96450a, false);
    }

    public int Q() {
        return this.f96450a.n();
    }

    public int S() {
        if (this.f96450a.n() != 0) {
            return -1;
        }
        return t.a0(this.f96450a, false).i0();
    }

    public c0 o() {
        return this.f96450a;
    }
}
