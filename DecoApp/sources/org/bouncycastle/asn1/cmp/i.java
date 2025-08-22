package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f95725a;

    /* renamed from: b  reason: collision with root package name */
    private t f95726b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f95727c;

    private i(f0 f0Var) {
        this.f95725a = z.Z(f0Var.c0(0));
        this.f95726b = t.Z(f0Var.c0(1));
        if (f0Var.size() > 2) {
            this.f95727c = b0.K(f0Var.c0(2));
        }
    }

    public i(byte[] bArr, BigInteger bigInteger) {
        this.f95725a = new f2(bArr);
        this.f95726b = new t(bigInteger);
    }

    public i(byte[] bArr, BigInteger bigInteger, b0 b0Var) {
        this.f95725a = new f2(bArr);
        this.f95726b = new t(bigInteger);
        this.f95727c = b0Var;
    }

    public static i L(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f95725a;
    }

    public t K() {
        return this.f95726b;
    }

    public b0 Q() {
        return this.f95727c;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(3);
        iVar.a(this.f95725a);
        iVar.a(this.f95726b);
        b0 b0Var = this.f95727c;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        return new j2(iVar);
    }
}
