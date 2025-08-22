package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f87683a;

    public d(e eVar) {
        this.f87683a = new j2((h) eVar);
    }

    private d(f0 f0Var) {
        this.f87683a = f0Var;
    }

    public d(e[] eVarArr) {
        this.f87683a = new j2((h[]) eVarArr);
    }

    public static d J(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public e[] K() {
        int size = this.f87683a.size();
        e[] eVarArr = new e[size];
        for (int i10 = 0; i10 != size; i10++) {
            eVarArr[i10] = e.L(this.f87683a.c0(i10));
        }
        return eVarArr;
    }

    public c0 o() {
        return this.f87683a;
    }
}
