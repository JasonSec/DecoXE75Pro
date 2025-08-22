package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96519a;

    /* renamed from: b  reason: collision with root package name */
    z f96520b;

    private a(f0 f0Var) {
        this.f96520b = (z) f0Var.c0(0);
        this.f96519a = (t) f0Var.c0(1);
    }

    public a(byte[] bArr, int i10) {
        this.f96520b = new f2(org.bouncycastle.util.a.p(bArr));
        this.f96519a = new t((long) i10);
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return org.bouncycastle.util.a.p(this.f96520b.b0());
    }

    public int L() {
        return this.f96519a.i0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96520b);
        iVar.a(this.f96519a);
        return new j2(iVar);
    }
}
