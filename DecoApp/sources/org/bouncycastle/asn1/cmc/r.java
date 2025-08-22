package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class r extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f95628a;

    /* renamed from: b  reason: collision with root package name */
    private final h f95629b;

    private r(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95628a = y.e0(f0Var.c0(0));
            this.f95629b = f0Var.c0(1);
            return;
        }
        throw new IllegalArgumentException("Sequence must be 2 elements.");
    }

    public r(y yVar, h hVar) {
        this.f95628a = yVar;
        this.f95629b = hVar;
    }

    public static r L(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof f0) {
                return new r((f0) o10);
            }
            return null;
        } else if (obj instanceof byte[]) {
            return L(f0.a0(obj));
        } else {
            return null;
        }
    }

    public y J() {
        return this.f95628a;
    }

    public h K() {
        return this.f95629b;
    }

    public c0 o() {
        return new j2(new h[]{this.f95628a, this.f95629b});
    }
}
