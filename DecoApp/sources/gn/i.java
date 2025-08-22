package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f87711a;

    public i(a aVar) {
        this.f87711a = new j2((h) aVar);
    }

    private i(f0 f0Var) {
        this.f87711a = f0Var;
    }

    public i(a[] aVarArr) {
        this.f87711a = new j2((h[]) aVarArr);
    }

    public static i J(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public a[] K() {
        int size = this.f87711a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.J(this.f87711a.c0(i10));
        }
        return aVarArr;
    }

    public c0 o() {
        return this.f87711a;
    }
}
