package in;

import java.util.Date;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class j extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private final o f87854a;

    /* renamed from: b  reason: collision with root package name */
    private final n f87855b;

    public j(Date date) {
        this(new o(date));
    }

    public j(n nVar) {
        this.f87854a = null;
        this.f87855b = nVar;
    }

    public j(o oVar) {
        this.f87854a = oVar;
        this.f87855b = null;
    }

    public static j K(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof o) {
            return new j(o.d0(obj));
        }
        if (obj != null) {
            return new j(n.L(obj));
        }
        return null;
    }

    public static j L(n0 n0Var, boolean z10) {
        return K(n0Var.m0());
    }

    public o J() {
        return this.f87854a;
    }

    public n Q() {
        return this.f87855b;
    }

    public c0 o() {
        o oVar = this.f87854a;
        return oVar != null ? oVar : this.f87855b.o();
    }

    public String toString() {
        o oVar = this.f87854a;
        return oVar != null ? oVar.toString() : this.f87855b.toString();
    }
}
