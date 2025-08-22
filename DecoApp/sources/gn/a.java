package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f87668a;

    /* renamed from: b  reason: collision with root package name */
    private h f87669b;

    public a(String str, h hVar) {
        this(new y(str), hVar);
    }

    private a(f0 f0Var) {
        this.f87668a = (y) f0Var.c0(0);
        this.f87669b = f0Var.c0(1);
    }

    public a(y yVar, h hVar) {
        this.f87668a = yVar;
        this.f87669b = hVar;
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f87668a;
    }

    public h L() {
        return this.f87669b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87668a);
        iVar.a(this.f87669b);
        return new j2(iVar);
    }
}
