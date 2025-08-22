package dn;

import java.util.Iterator;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.a;
import org.bouncycastle.util.k;

public class g extends w implements k<h> {

    /* renamed from: a  reason: collision with root package name */
    private final h[] f87616a;

    private g(f0 f0Var) {
        this.f87616a = new h[f0Var.size()];
        int i10 = 0;
        while (true) {
            h[] hVarArr = this.f87616a;
            if (i10 != hVarArr.length) {
                hVarArr[i10] = f.S(f0Var.c0(i10));
                i10++;
            } else {
                return;
            }
        }
    }

    public g(f[] fVarArr) {
        h[] hVarArr = new h[fVarArr.length];
        this.f87616a = hVarArr;
        System.arraycopy(fVarArr, 0, hVarArr, 0, fVarArr.length);
    }

    public static g J(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public Iterator<h> iterator() {
        return new a.C0693a(this.f87616a);
    }

    public c0 o() {
        return new j2(this.f87616a);
    }
}
