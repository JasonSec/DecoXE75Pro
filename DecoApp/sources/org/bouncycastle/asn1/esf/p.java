package org.bouncycastle.asn1.esf;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96304a;

    /* renamed from: b  reason: collision with root package name */
    private h f96305b;

    private p(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96304a = (y) f0Var.c0(0);
            try {
                this.f96305b = c0.V(f0Var.c0(1).o().G(j.f96487a));
            } catch (IOException unused) {
                throw new IllegalStateException();
            }
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
    }

    public p(y yVar, h hVar) {
        this.f96304a = yVar;
        this.f96305b = hVar;
    }

    public static p J(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f96304a;
    }

    public h L() {
        return this.f96305b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96304a);
        iVar.a(this.f96305b);
        return new j2(iVar);
    }
}
