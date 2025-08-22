package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class o0 extends w {

    /* renamed from: e  reason: collision with root package name */
    public static final int f97420e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97421f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97422g = 2;

    /* renamed from: a  reason: collision with root package name */
    k f97423a;

    /* renamed from: b  reason: collision with root package name */
    y f97424b;

    /* renamed from: c  reason: collision with root package name */
    b f97425c;

    /* renamed from: d  reason: collision with root package name */
    d f97426d;

    public o0(int i10, y yVar, b bVar, byte[] bArr) {
        this.f97423a = new k(i10);
        if (i10 == 2) {
            this.f97424b = yVar;
        }
        this.f97425c = bVar;
        this.f97426d = new u1(bArr);
    }

    private o0(f0 f0Var) {
        if (f0Var.size() > 4 || f0Var.size() < 3) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        int i10 = 0;
        this.f97423a = k.Z(f0Var.c0(0));
        if (f0Var.size() == 4) {
            i10 = 1;
            this.f97424b = y.e0(f0Var.c0(1));
        }
        this.f97425c = b.K(f0Var.c0(i10 + 1));
        this.f97426d = u1.j0(f0Var.c0(i10 + 2));
    }

    public static o0 L(Object obj) {
        if (obj instanceof o0) {
            return (o0) obj;
        }
        if (obj != null) {
            return new o0(f0.a0(obj));
        }
        return null;
    }

    public static o0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f97425c;
    }

    public k K() {
        return this.f97423a;
    }

    public d S() {
        return this.f97426d;
    }

    public y T() {
        return this.f97424b;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f97423a);
        y yVar = this.f97424b;
        if (yVar != null) {
            iVar.a(yVar);
        }
        iVar.a(this.f97425c);
        iVar.a(this.f97426d);
        return new j2(iVar);
    }
}
