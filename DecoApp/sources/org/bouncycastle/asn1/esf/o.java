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

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96302a;

    /* renamed from: b  reason: collision with root package name */
    private h f96303b;

    private o(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96302a = new y(((y) f0Var.c0(0)).d0());
            try {
                this.f96303b = c0.V(f0Var.c0(1).o().G(j.f96487a));
            } catch (IOException unused) {
                throw new IllegalStateException();
            }
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
    }

    public o(y yVar, h hVar) {
        this.f96302a = yVar;
        this.f96303b = hVar;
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

    public y K() {
        return this.f96302a;
    }

    public h L() {
        return this.f96303b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96302a);
        iVar.a(this.f96303b);
        return new j2(iVar);
    }
}
