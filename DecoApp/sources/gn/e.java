package gn;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private f f87684a;

    /* renamed from: b  reason: collision with root package name */
    private u f87685b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f87686c;

    public e(f fVar, u uVar, a[] aVarArr) {
        if (fVar != null) {
            this.f87684a = fVar;
            this.f87685b = uVar;
            if (aVarArr != null) {
                this.f87686c = new j2((h[]) aVarArr);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("'certReq' cannot be null");
    }

    private e(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f87684a = f.Q(d02.nextElement());
        while (d02.hasMoreElements()) {
            Object nextElement = d02.nextElement();
            if ((nextElement instanceof n0) || (nextElement instanceof u)) {
                this.f87685b = u.J(nextElement);
            } else {
                this.f87686c = f0.a0(nextElement);
            }
        }
    }

    private void J(i iVar, h hVar) {
        if (hVar != null) {
            iVar.a(hVar);
        }
    }

    public static e L(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public static e Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public f K() {
        return this.f87684a;
    }

    public u S() {
        return this.f87685b;
    }

    public u T() {
        return this.f87685b;
    }

    public a[] V() {
        f0 f0Var = this.f87686c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.J(this.f87686c.c0(i10));
        }
        return aVarArr;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87684a);
        J(iVar, this.f87685b);
        J(iVar, this.f87686c);
        return new j2(iVar);
    }
}
