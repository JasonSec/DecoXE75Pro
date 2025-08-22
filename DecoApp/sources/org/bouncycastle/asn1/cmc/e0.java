package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class e0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f95530a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95531b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f95532c;

    public e0(BigInteger bigInteger, b bVar, byte[][] bArr) {
        this.f95530a = new t(bigInteger);
        this.f95531b = bVar;
        i iVar = new i(bArr.length);
        for (int i10 = 0; i10 != bArr.length; i10++) {
            iVar.a(new f2(a.p(bArr[i10])));
        }
        this.f95532c = new j2(iVar);
    }

    private e0(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95530a = t.Z(f0Var.c0(0));
            this.f95531b = b.K(f0Var.c0(1));
            this.f95532c = f0.a0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static e0 L(Object obj) {
        if (obj instanceof e0) {
            return (e0) obj;
        }
        if (obj != null) {
            return new e0(f0.a0(obj));
        }
        return null;
    }

    public byte[][] J() {
        int size = this.f95532c.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 != size; i10++) {
            bArr[i10] = a.p(z.Z(this.f95532c.c0(i10)).b0());
        }
        return bArr;
    }

    public b K() {
        return this.f95531b;
    }

    public BigInteger Q() {
        return this.f95530a.c0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95530a);
        iVar.a(this.f95531b);
        iVar.a(this.f95532c);
        return new j2(iVar);
    }
}
