package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class m1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[][] f100740a;

    private m1(f0 f0Var) {
        this.f100740a = K(f0Var);
    }

    public static m1 J(Object obj) {
        if (obj instanceof m1) {
            return (m1) obj;
        }
        if (obj != null) {
            return new m1(f0.a0(obj));
        }
        return null;
    }

    static byte[][] K(f0 f0Var) {
        byte[][] bArr = new byte[f0Var.size()][];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            bArr[i10] = z.Z(f0Var.c0(i10)).b0();
        }
        return bArr;
    }

    public c0 o() {
        i iVar = new i();
        for (int i10 = 0; i10 != this.f100740a.length; i10++) {
            iVar.a(new f2(a.p(this.f100740a[i10])));
        }
        return new j2(iVar);
    }

    public int size() {
        return this.f100740a.length;
    }
}
