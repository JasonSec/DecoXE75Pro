package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96781a;

    /* renamed from: b  reason: collision with root package name */
    z f96782b;

    private o(f0 f0Var) {
        this.f96782b = (z) f0Var.c0(0);
        this.f96781a = (t) f0Var.c0(1);
    }

    public o(byte[] bArr, int i10) {
        if (bArr.length == 8) {
            this.f96782b = new f2(bArr);
            this.f96781a = new t((long) i10);
            return;
        }
        throw new IllegalArgumentException("salt length must be 8");
    }

    public static o J(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(f0.a0(obj));
        }
        return null;
    }

    public BigInteger K() {
        return this.f96781a.c0();
    }

    public byte[] L() {
        return this.f96782b.b0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96782b);
        iVar.a(this.f96781a);
        return new j2(iVar);
    }
}
