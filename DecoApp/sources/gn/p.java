package gn;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class p extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final t f87730c = new t(0);

    /* renamed from: d  reason: collision with root package name */
    public static final t f87731d = new t(1);

    /* renamed from: a  reason: collision with root package name */
    private t f87732a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f87733b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public p(v vVar) {
        this(vVar != null ? new v[]{vVar} : null);
    }

    public p(BigInteger bigInteger) {
        this(new t(bigInteger));
    }

    private p(f0 f0Var) {
        this.f87732a = t.Z(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f87733b = f0.a0(f0Var.c0(1));
        }
    }

    public p(t tVar) {
        this.f87732a = tVar;
    }

    public p(v[] vVarArr) {
        this.f87732a = f87731d;
        if (vVarArr != null) {
            this.f87733b = new j2((h[]) vVarArr);
        } else {
            this.f87733b = null;
        }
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

    public t J() {
        return this.f87732a;
    }

    public v[] L() {
        f0 f0Var = this.f87733b;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        v[] vVarArr = new v[size];
        for (int i10 = 0; i10 != size; i10++) {
            vVarArr[i10] = v.J(this.f87733b.c0(i10));
        }
        return vVarArr;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87732a);
        f0 f0Var = this.f87733b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
