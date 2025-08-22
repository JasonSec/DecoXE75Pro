package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f97057a;

    private i(f0 f0Var) {
        int i10 = 0;
        while (i10 != f0Var.size()) {
            if (f0Var.c0(i10) instanceof f2) {
                i10++;
            } else {
                throw new IllegalArgumentException("unknown object in constructor: " + f0Var.c0(i10).getClass().getName());
            }
        }
        this.f97057a = f0Var;
    }

    public i(byte[] bArr) {
        this(new byte[][]{bArr});
    }

    public i(byte[][] bArr) {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(bArr.length);
        for (int i10 = 0; i10 != bArr.length; i10++) {
            iVar.a(new f2(a.p(bArr[i10])));
        }
        this.f97057a = new j2(iVar);
    }

    public static i K(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public boolean J(byte[] bArr) {
        Enumeration d02 = this.f97057a.d0();
        while (d02.hasMoreElements()) {
            if (a.I(bArr, z.Z(d02.nextElement()).b0())) {
                return true;
            }
        }
        return false;
    }

    public int L() {
        return this.f97057a.size();
    }

    public byte[][] Q() {
        int size = this.f97057a.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 != size; i10++) {
            bArr[i10] = a.p(z.Z(this.f97057a.c0(i10)).b0());
        }
        return bArr;
    }

    public c0 o() {
        return this.f97057a;
    }
}
