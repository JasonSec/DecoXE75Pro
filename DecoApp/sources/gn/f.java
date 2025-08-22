package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f87687a;

    /* renamed from: b  reason: collision with root package name */
    private g f87688b;

    /* renamed from: c  reason: collision with root package name */
    private i f87689c;

    public f(int i10, g gVar, i iVar) {
        this(new t((long) i10), gVar, iVar);
    }

    private f(f0 f0Var) {
        this.f87687a = new t(t.Z(f0Var.c0(0)).c0());
        this.f87688b = g.K(f0Var.c0(1));
        if (f0Var.size() > 2) {
            this.f87689c = i.J(f0Var.c0(2));
        }
    }

    public f(t tVar, g gVar, i iVar) {
        this.f87687a = tVar;
        this.f87688b = gVar;
        this.f87689c = iVar;
    }

    public static f Q(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public t J() {
        return this.f87687a;
    }

    public g K() {
        return this.f87688b;
    }

    public i L() {
        return this.f87689c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87687a);
        iVar.a(this.f87688b);
        i iVar2 = this.f87689c;
        if (iVar2 != null) {
            iVar.a(iVar2);
        }
        return new j2(iVar);
    }
}
