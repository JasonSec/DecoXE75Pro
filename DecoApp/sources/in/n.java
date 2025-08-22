package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private a f87868a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f87869b;

    /* renamed from: c  reason: collision with root package name */
    private l f87870c;

    public n(a aVar) {
        this(aVar, (a[]) null, (l) null);
    }

    public n(a aVar, l lVar) {
        this(aVar, (a[]) null, lVar);
    }

    public n(a aVar, a[] aVarArr) {
        this(aVar, aVarArr, (l) null);
    }

    public n(a aVar, a[] aVarArr, l lVar) {
        this.f87868a = aVar;
        if (aVarArr != null) {
            this.f87869b = new j2((h[]) aVarArr);
        }
        this.f87870c = lVar;
    }

    private n(f0 f0Var) {
        this.f87868a = a.L(f0Var.c0(0));
        if (f0Var.size() > 1) {
            h c02 = f0Var.c0(1);
            if (c02 instanceof n0) {
                K(c02);
                return;
            }
            this.f87869b = f0.a0(c02);
            if (f0Var.size() > 2) {
                K(f0Var.c0(2));
            }
        }
    }

    public static n[] J(f0 f0Var) {
        int size = f0Var.size();
        n[] nVarArr = new n[size];
        for (int i10 = 0; i10 != size; i10++) {
            nVarArr[i10] = Q(f0Var.c0(i10));
        }
        return nVarArr;
    }

    private void K(h hVar) {
        n0 k02 = n0.k0(hVar);
        if (k02.n() == 0) {
            this.f87870c = l.S(k02, false);
            return;
        }
        throw new IllegalArgumentException("Unknown tag encountered: " + k02.n());
    }

    public static n Q(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public static n S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public a[] L() {
        f0 f0Var = this.f87869b;
        if (f0Var != null) {
            return a.J(f0Var);
        }
        return null;
    }

    public l T() {
        return this.f87870c;
    }

    public a V() {
        return this.f87868a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87868a);
        f0 f0Var = this.f87869b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        l lVar = this.f87870c;
        if (lVar != null) {
            iVar.a(new n2(false, 0, (h) lVar));
        }
        return new j2(iVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TargetEtcChain {\n");
        stringBuffer.append("target: " + this.f87868a + "\n");
        if (this.f87869b != null) {
            stringBuffer.append("chain: " + this.f87869b + "\n");
        }
        if (this.f87870c != null) {
            stringBuffer.append("pathProcInput: " + this.f87870c + "\n");
        }
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }
}
