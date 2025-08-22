package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.h f87617a;

    /* renamed from: b  reason: collision with root package name */
    private final j f87618b;

    public h(b bVar, j jVar) {
        this.f87617a = bVar;
        this.f87618b = jVar;
    }

    public h(i iVar, j jVar) {
        this.f87617a = iVar;
        this.f87618b = jVar;
    }

    private h(f0 f0Var) {
        if (f0Var.size() == 2) {
            org.bouncycastle.asn1.h c02 = f0Var.c0(0);
            if (!(c02 instanceof b) && !(c02 instanceof i)) {
                f0 a02 = f0.a0(c02);
                c02 = a02.size() == 2 ? b.L(a02) : i.L(a02);
            }
            this.f87617a = c02;
            this.f87618b = j.J(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("malformed sequence");
    }

    public static h J(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public j K() {
        return this.f87618b;
    }

    public org.bouncycastle.asn1.h L() {
        return this.f87617a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87617a);
        iVar.a(this.f87618b);
        return new j2(iVar);
    }
}
