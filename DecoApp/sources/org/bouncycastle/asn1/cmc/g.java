package org.bouncycastle.asn1.cmc;

import gn.p;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f95565a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95566b;

    /* renamed from: c  reason: collision with root package name */
    private final p f95567c;

    private g(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95565a = b.K(f0Var.c0(0));
            this.f95566b = f0.a0(f0Var.c0(1));
            this.f95567c = p.K(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public g(b bVar, byte[][] bArr, p pVar) {
        this.f95565a = bVar;
        i iVar = new i(bArr.length);
        for (int i10 = 0; i10 != bArr.length; i10++) {
            iVar.a(new f2(a.p(bArr[i10])));
        }
        this.f95566b = new j2(iVar);
        this.f95567c = pVar;
    }

    public static g L(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public byte[][] J() {
        int size = this.f95566b.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 != size; i10++) {
            bArr[i10] = a.p(z.Z(this.f95566b.c0(i10)).b0());
        }
        return bArr;
    }

    public b K() {
        return this.f95565a;
    }

    public p Q() {
        return this.f95567c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95565a);
        iVar.a(this.f95566b);
        iVar.a(this.f95567c);
        return new j2(iVar);
    }
}
