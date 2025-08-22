package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f95901a;

    /* renamed from: b  reason: collision with root package name */
    private int f95902b;

    private h(f0 f0Var) {
        this.f95901a = z.Z(f0Var.c0(0)).b0();
        this.f95902b = f0Var.size() == 2 ? t.Z(f0Var.c0(1)).i0() : 12;
    }

    public h(byte[] bArr, int i10) {
        this.f95901a = a.p(bArr);
        this.f95902b = i10;
    }

    public static h K(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f95902b;
    }

    public byte[] L() {
        return a.p(this.f95901a);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new f2(this.f95901a));
        if (this.f95902b != 12) {
            iVar.a(new t((long) this.f95902b));
        }
        return new j2(iVar);
    }
}
