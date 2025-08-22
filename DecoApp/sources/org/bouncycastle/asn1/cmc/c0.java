package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class c0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f95507a;

    /* renamed from: b  reason: collision with root package name */
    private final o f95508b;

    private c0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95507a = a.p(z.Z(f0Var.c0(0)).b0());
            this.f95508b = o.d0(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public c0(byte[] bArr, o oVar) {
        this.f95507a = a.p(bArr);
        this.f95508b = oVar;
    }

    public static c0 J(Object obj) {
        if (obj instanceof c0) {
            return (c0) obj;
        }
        if (obj != null) {
            return new c0(f0.a0(obj));
        }
        return null;
    }

    public o K() {
        return this.f95508b;
    }

    public byte[] L() {
        return a.p(this.f95507a);
    }

    public org.bouncycastle.asn1.c0 o() {
        i iVar = new i(2);
        iVar.a(new f2(this.f95507a));
        iVar.a(this.f95508b);
        return new j2(iVar);
    }
}
