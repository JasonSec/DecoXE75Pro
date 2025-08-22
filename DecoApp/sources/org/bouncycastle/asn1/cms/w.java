package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f96005a;

    /* renamed from: b  reason: collision with root package name */
    private int f96006b;

    private w(f0 f0Var) {
        this.f96005a = z.Z(f0Var.c0(0)).b0();
        this.f96006b = f0Var.size() == 2 ? t.Z(f0Var.c0(1)).i0() : 12;
    }

    public w(byte[] bArr, int i10) {
        this.f96005a = a.p(bArr);
        this.f96006b = i10;
    }

    public static w K(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f96006b;
    }

    public byte[] L() {
        return a.p(this.f96005a);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new f2(this.f96005a));
        if (this.f96006b != 12) {
            iVar.a(new t((long) this.f96006b));
        }
        return new j2(iVar);
    }
}
