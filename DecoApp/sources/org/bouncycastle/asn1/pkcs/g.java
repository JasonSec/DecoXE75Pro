package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z2;

public class g extends w implements s {

    /* renamed from: a  reason: collision with root package name */
    private y f96764a;

    /* renamed from: b  reason: collision with root package name */
    private h f96765b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f96766c = true;

    private g(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96764a = (y) d02.nextElement();
        if (d02.hasMoreElements()) {
            this.f96765b = ((n0) d02.nextElement()).m0();
        }
        this.f96766c = f0Var instanceof i1;
    }

    public g(y yVar, h hVar) {
        this.f96764a = yVar;
        this.f96765b = hVar;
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

    public h J() {
        return this.f96765b;
    }

    public y K() {
        return this.f96764a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96764a);
        h hVar = this.f96765b;
        if (hVar != null) {
            iVar.a(new n1(true, 0, hVar));
        }
        return this.f96766c ? new i1(iVar) : new z2(iVar);
    }
}
