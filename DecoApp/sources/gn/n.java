package gn;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.j1;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private j1 f87724a;

    /* renamed from: b  reason: collision with root package name */
    private j1 f87725b;

    private n(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            int n10 = n0Var.n();
            j1 L = j1.L(n0Var, true);
            if (n10 == 0) {
                this.f87724a = L;
            } else {
                this.f87725b = L;
            }
        }
    }

    public n(j1 j1Var, j1 j1Var2) {
        if (j1Var == null && j1Var2 == null) {
            throw new IllegalArgumentException("at least one of notBefore/notAfter must not be null.");
        }
        this.f87724a = j1Var;
        this.f87725b = j1Var2;
    }

    public static n J(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public j1 K() {
        return this.f87725b;
    }

    public j1 L() {
        return this.f87724a;
    }

    public c0 o() {
        i iVar = new i(2);
        j1 j1Var = this.f87724a;
        if (j1Var != null) {
            iVar.a(new n2(true, 0, (h) j1Var));
        }
        j1 j1Var2 = this.f87725b;
        if (j1Var2 != null) {
            iVar.a(new n2(true, 1, (h) j1Var2));
        }
        return new j2(iVar);
    }
}
