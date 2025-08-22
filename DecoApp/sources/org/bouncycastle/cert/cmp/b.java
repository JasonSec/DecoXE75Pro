package org.bouncycastle.cert.cmp;

import org.bouncycastle.asn1.cmp.e;
import org.bouncycastle.asn1.cmp.i;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.n;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private n f97811a;

    /* renamed from: b  reason: collision with root package name */
    private e f97812b;

    public b(e eVar) {
        this(eVar, new j());
    }

    public b(e eVar, n nVar) {
        this.f97811a = nVar;
        this.f97812b = eVar;
    }

    public d[] a() {
        i[] K = this.f97812b.K();
        int length = K.length;
        d[] dVarArr = new d[length];
        for (int i10 = 0; i10 != length; i10++) {
            dVarArr[i10] = new d(this.f97811a, K[i10]);
        }
        return dVarArr;
    }

    public e b() {
        return this.f97812b;
    }
}
