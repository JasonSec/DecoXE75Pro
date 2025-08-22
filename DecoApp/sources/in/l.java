package in;

import java.util.Arrays;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.s0;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private s0[] f87859a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87860b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87861c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f87862d = false;

    public l(s0[] s0VarArr) {
        this.f87859a = J(s0VarArr);
    }

    public l(s0[] s0VarArr, boolean z10, boolean z11, boolean z12) {
        this.f87859a = J(s0VarArr);
        this.f87860b = z10;
        this.f87861c = z11;
        this.f87862d = z12;
    }

    private s0[] J(s0[] s0VarArr) {
        int length = s0VarArr.length;
        s0[] s0VarArr2 = new s0[length];
        System.arraycopy(s0VarArr, 0, s0VarArr2, 0, length);
        return s0VarArr2;
    }

    private static s0[] K(f0 f0Var) {
        int size = f0Var.size();
        s0[] s0VarArr = new s0[size];
        for (int i10 = 0; i10 != size; i10++) {
            s0VarArr[i10] = s0.J(f0Var.c0(i10));
        }
        return s0VarArr;
    }

    public static l Q(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj == null) {
            return null;
        }
        f0 a02 = f0.a0(obj);
        l lVar = new l(K(f0.a0(a02.c0(0))));
        for (int i10 = 1; i10 < a02.size(); i10++) {
            h c02 = a02.c0(i10);
            if (c02 instanceof f) {
                lVar.Z(f.a0(c02).d0());
            } else if (!(c02 instanceof n0)) {
                continue;
            } else {
                n0 k02 = n0.k0(c02);
                int n10 = k02.n();
                if (n10 == 0) {
                    lVar.X(f.b0(k02, false).d0());
                } else if (n10 == 1) {
                    lVar.Y(f.b0(k02, false).d0());
                } else {
                    throw new IllegalArgumentException("Unknown tag encountered: " + k02.n());
                }
            }
        }
        return lVar;
    }

    public static l S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    private void X(boolean z10) {
        this.f87861c = z10;
    }

    private void Y(boolean z10) {
        this.f87862d = z10;
    }

    private void Z(boolean z10) {
        this.f87860b = z10;
    }

    public s0[] L() {
        return J(this.f87859a);
    }

    public boolean T() {
        return this.f87861c;
    }

    public boolean V() {
        return this.f87862d;
    }

    public boolean W() {
        return this.f87860b;
    }

    public c0 o() {
        i iVar = new i(4);
        i iVar2 = new i(this.f87859a.length);
        int i10 = 0;
        while (true) {
            s0[] s0VarArr = this.f87859a;
            if (i10 == s0VarArr.length) {
                break;
            }
            iVar2.a(s0VarArr[i10]);
            i10++;
        }
        iVar.a(new j2(iVar2));
        boolean z10 = this.f87860b;
        if (z10) {
            iVar.a(f.c0(z10));
        }
        boolean z11 = this.f87861c;
        if (z11) {
            iVar.a(new n2(false, 0, (h) f.c0(z11)));
        }
        boolean z12 = this.f87862d;
        if (z12) {
            iVar.a(new n2(false, 1, (h) f.c0(z12)));
        }
        return new j2(iVar);
    }

    public String toString() {
        return "PathProcInput: {\nacceptablePolicySet: " + Arrays.asList(this.f87859a) + "\ninhibitPolicyMapping: " + this.f87860b + "\nexplicitPolicyReqd: " + this.f87861c + "\ninhibitAnyPolicy: " + this.f87862d + "\n}\n";
    }
}
