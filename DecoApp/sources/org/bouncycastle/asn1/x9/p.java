package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class p extends w implements r {

    /* renamed from: a  reason: collision with root package name */
    private y f97766a;

    /* renamed from: b  reason: collision with root package name */
    private c0 f97767b;

    public p(int i10, int i11) {
        this(i10, i11, 0, 0);
    }

    public p(int i10, int i11, int i12, int i13) {
        this.f97766a = r.N8;
        i iVar = new i(3);
        iVar.a(new t((long) i10));
        if (i12 == 0) {
            if (i13 == 0) {
                iVar.a(r.P8);
                iVar.a(new t((long) i11));
            } else {
                throw new IllegalArgumentException("inconsistent k values");
            }
        } else if (i12 <= i11 || i13 <= i12) {
            throw new IllegalArgumentException("inconsistent k values");
        } else {
            iVar.a(r.Q8);
            i iVar2 = new i(3);
            iVar2.a(new t((long) i11));
            iVar2.a(new t((long) i12));
            iVar2.a(new t((long) i13));
            iVar.a(new j2(iVar2));
        }
        this.f97767b = new j2(iVar);
    }

    public p(BigInteger bigInteger) {
        this.f97766a = r.M8;
        this.f97767b = new t(bigInteger);
    }

    private p(f0 f0Var) {
        this.f97766a = y.e0(f0Var.c0(0));
        this.f97767b = f0Var.c0(1).o();
    }

    public static p K(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f97766a;
    }

    public c0 L() {
        return this.f97767b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97766a);
        iVar.a(this.f97767b);
        return new j2(iVar);
    }
}
