package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class g0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95568a;

    /* renamed from: b  reason: collision with root package name */
    private final y f95569b;

    /* renamed from: c  reason: collision with root package name */
    private final h0 f95570c;

    public g0(a aVar, y yVar, h0 h0Var) {
        this.f95568a = aVar;
        this.f95569b = yVar;
        this.f95570c = h0Var;
    }

    private g0(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95568a = a.L(f0Var.c0(0));
            this.f95569b = y.e0(f0Var.c0(1));
            this.f95570c = h0.Z(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static g0 Q(Object obj) {
        if (obj instanceof g0) {
            return (g0) obj;
        }
        if (obj != null) {
            return new g0(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f95569b;
    }

    public h0 K() {
        return this.f95570c;
    }

    public a L() {
        return this.f95568a;
    }

    public c0 o() {
        return new j2(new h[]{this.f95568a, this.f95569b, this.f95570c});
    }
}
