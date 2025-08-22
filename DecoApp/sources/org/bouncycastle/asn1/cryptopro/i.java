package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f96076a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f96077b;

    private i(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96076a = y.e0(f0Var.c0(0));
            this.f96077b = z.Z(f0Var.c0(1)).b0();
        } else if (f0Var.size() == 1) {
            this.f96076a = y.e0(f0Var.c0(0));
            this.f96077b = null;
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + f0Var.size());
        }
    }

    public i(y yVar) {
        this(yVar, (byte[]) null);
    }

    public i(y yVar, byte[] bArr) {
        this.f96076a = yVar;
        this.f96077b = a.p(bArr);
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

    public y J() {
        return this.f96076a;
    }

    public byte[] L() {
        return a.p(this.f96077b);
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(2);
        iVar.a(this.f96076a);
        if (this.f96077b != null) {
            iVar.a(new f2(this.f96077b));
        }
        return new j2(iVar);
    }
}
