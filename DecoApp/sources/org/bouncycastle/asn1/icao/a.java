package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.o;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f96430a = new t(0);

    /* renamed from: b  reason: collision with root package name */
    private o[] f96431b;

    private a(f0 f0Var) {
        if (f0Var == null || f0Var.size() == 0) {
            throw new IllegalArgumentException("null or empty sequence passed.");
        } else if (f0Var.size() == 2) {
            int i10 = 0;
            this.f96430a = t.Z(f0Var.c0(0));
            h0 Z = h0.Z(f0Var.c0(1));
            this.f96431b = new o[Z.size()];
            while (true) {
                o[] oVarArr = this.f96431b;
                if (i10 < oVarArr.length) {
                    oVarArr[i10] = o.K(Z.b0(i10));
                    i10++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Incorrect sequence size: " + f0Var.size());
        }
    }

    public a(o[] oVarArr) {
        this.f96431b = J(oVarArr);
    }

    private o[] J(o[] oVarArr) {
        int length = oVarArr.length;
        o[] oVarArr2 = new o[length];
        for (int i10 = 0; i10 != length; i10++) {
            oVarArr2[i10] = oVarArr[i10];
        }
        return oVarArr2;
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public o[] K() {
        return J(this.f96431b);
    }

    public int Q() {
        return this.f96430a.i0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96430a);
        iVar.a(new l2((h[]) this.f96431b));
        return new j2(iVar);
    }
}
