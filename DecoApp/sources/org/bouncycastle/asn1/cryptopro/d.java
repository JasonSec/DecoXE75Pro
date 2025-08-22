package org.bouncycastle.asn1.cryptopro;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f96058a;

    /* renamed from: b  reason: collision with root package name */
    private y f96059b;

    private d(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96058a = (z) d02.nextElement();
        this.f96059b = (y) d02.nextElement();
    }

    public d(byte[] bArr, y yVar) {
        this.f96058a = new f2(bArr);
        this.f96059b = yVar;
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public static d Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public y J() {
        return this.f96059b;
    }

    public byte[] K() {
        return a.p(this.f96058a.b0());
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96058a);
        iVar.a(this.f96059b);
        return new j2(iVar);
    }
}
