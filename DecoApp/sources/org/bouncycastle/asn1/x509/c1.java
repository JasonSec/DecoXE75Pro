package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class c1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f97233a;

    /* renamed from: b  reason: collision with root package name */
    private d f97234b;

    public c1(f0 f0Var) {
        if (f0Var.size() == 2) {
            Enumeration d02 = f0Var.d0();
            this.f97233a = b.K(d02.nextElement());
            this.f97234b = u1.j0(d02.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public c1(b bVar, h hVar) throws IOException {
        this.f97234b = new u1(hVar);
        this.f97233a = bVar;
    }

    public c1(b bVar, byte[] bArr) {
        this.f97234b = new u1(bArr);
        this.f97233a = bVar;
    }

    public static c1 L(Object obj) {
        if (obj instanceof c1) {
            return (c1) obj;
        }
        if (obj != null) {
            return new c1(f0.a0(obj));
        }
        return null;
    }

    public static c1 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f97233a;
    }

    public b K() {
        return this.f97233a;
    }

    public c0 S() throws IOException {
        return c0.V(this.f97234b.d0());
    }

    public d T() {
        return this.f97234b;
    }

    public c0 V() throws IOException {
        return c0.V(this.f97234b.d0());
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97233a);
        iVar.a(this.f97234b);
        return new j2(iVar);
    }
}
