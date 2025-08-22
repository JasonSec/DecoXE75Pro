package org.bouncycastle.asn1.esf;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private d f96270a;

    /* renamed from: b  reason: collision with root package name */
    private q0 f96271b;

    /* renamed from: c  reason: collision with root package name */
    private t f96272c;

    private e(f0 f0Var) {
        if (f0Var.size() < 2 || f0Var.size() > 3) {
            throw new IllegalArgumentException();
        }
        this.f96270a = d.L(f0Var.c0(0));
        this.f96271b = q0.c0(f0Var.c0(1));
        if (f0Var.size() > 2) {
            this.f96272c = t.Z(f0Var.c0(2));
        }
    }

    public e(d dVar, q0 q0Var) {
        this(dVar, q0Var, (BigInteger) null);
    }

    public e(d dVar, q0 q0Var, BigInteger bigInteger) {
        this.f96270a = dVar;
        this.f96271b = q0Var;
        if (bigInteger != null) {
            this.f96272c = new t(bigInteger);
        }
    }

    public static e Q(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public q0 J() {
        return this.f96271b;
    }

    public d K() {
        return this.f96270a;
    }

    public BigInteger L() {
        t tVar = this.f96272c;
        if (tVar == null) {
            return null;
        }
        return tVar.c0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96270a.o());
        iVar.a(this.f96271b);
        t tVar = this.f96272c;
        if (tVar != null) {
            iVar.a(tVar);
        }
        return new j2(iVar);
    }
}
