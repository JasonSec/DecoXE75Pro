package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class f0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.f0 f95711a;

    public f0(BigInteger bigInteger) {
        this(new t(bigInteger));
    }

    private f0(org.bouncycastle.asn1.f0 f0Var) {
        this.f95711a = f0Var;
    }

    public f0(t tVar) {
        this((org.bouncycastle.asn1.f0) new j2((h) new j2((h) tVar)));
    }

    public f0(BigInteger[] bigIntegerArr) {
        this(Q(bigIntegerArr));
    }

    public f0(t[] tVarArr) {
        this((org.bouncycastle.asn1.f0) new j2((h[]) S(tVarArr)));
    }

    public static f0 L(Object obj) {
        if (obj instanceof f0) {
            return (f0) obj;
        }
        if (obj != null) {
            return new f0(org.bouncycastle.asn1.f0.a0(obj));
        }
        return null;
    }

    private static t[] Q(BigInteger[] bigIntegerArr) {
        int length = bigIntegerArr.length;
        t[] tVarArr = new t[length];
        for (int i10 = 0; i10 != length; i10++) {
            tVarArr[i10] = new t(bigIntegerArr[i10]);
        }
        return tVarArr;
    }

    private static j2[] S(t[] tVarArr) {
        int length = tVarArr.length;
        j2[] j2VarArr = new j2[length];
        for (int i10 = 0; i10 != length; i10++) {
            j2VarArr[i10] = new j2((h) tVarArr[i10]);
        }
        return j2VarArr;
    }

    private static t[] T(org.bouncycastle.asn1.f0 f0Var) {
        int size = f0Var.size();
        t[] tVarArr = new t[size];
        for (int i10 = 0; i10 != size; i10++) {
            tVarArr[i10] = t.Z(f0Var.c0(i10));
        }
        return tVarArr;
    }

    public BigInteger[] J() {
        int size = this.f95711a.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i10 = 0; i10 != size; i10++) {
            bigIntegerArr[i10] = t.Z(org.bouncycastle.asn1.f0.a0(this.f95711a.c0(i10)).c0(0)).c0();
        }
        return bigIntegerArr;
    }

    public t[][] K() {
        int size = this.f95711a.size();
        t[][] tVarArr = new t[size][];
        for (int i10 = 0; i10 != size; i10++) {
            tVarArr[i10] = T((org.bouncycastle.asn1.f0) this.f95711a.c0(i10));
        }
        return tVarArr;
    }

    public c0 o() {
        return this.f95711a;
    }
}
