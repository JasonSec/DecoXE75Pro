package gn;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f87681a;

    /* renamed from: b  reason: collision with root package name */
    private t f87682b;

    private c(f0 f0Var) {
        this.f87681a = b0.K(f0Var.c0(0));
        this.f87682b = t.Z(f0Var.c0(1));
    }

    public c(b0 b0Var, BigInteger bigInteger) {
        this(b0Var, new t(bigInteger));
    }

    public c(b0 b0Var, t tVar) {
        this.f87681a = b0Var;
        this.f87682b = tVar;
    }

    public static c J(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public static c K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public b0 L() {
        return this.f87681a;
    }

    public t Q() {
        return this.f87682b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87681a);
        iVar.a(this.f87682b);
        return new j2(iVar);
    }
}
