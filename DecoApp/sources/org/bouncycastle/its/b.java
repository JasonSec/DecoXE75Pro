package org.bouncycastle.its;

import org.bouncycastle.asn1.t;
import org.bouncycastle.oer.its.a1;
import org.bouncycastle.oer.its.b1;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.oer.its.e0;
import org.bouncycastle.oer.its.n;
import org.bouncycastle.oer.its.n1;
import org.bouncycastle.oer.its.o1;

public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final d2.a f16360a;

    /* renamed from: b  reason: collision with root package name */
    protected final a f16361b;

    /* renamed from: c  reason: collision with root package name */
    protected t f16362c;

    /* renamed from: d  reason: collision with root package name */
    protected e0 f16363d;

    /* renamed from: e  reason: collision with root package name */
    protected n f16364e;

    public b(a aVar, d2.a aVar2) {
        this.f16362c = new t(3);
        this.f16363d = new e0.c(new byte[3]);
        this.f16364e = new n(0);
        this.f16361b = aVar;
        this.f16360a = aVar2;
        aVar2.h(this.f16363d);
        aVar2.i(this.f16364e);
    }

    public b(d2.a aVar) {
        this((a) null, aVar);
    }

    public a a() {
        return this.f16361b;
    }

    public b b(b1... b1VarArr) {
        o1.a J = o1.J();
        for (int i10 = 0; i10 != b1VarArr.length; i10++) {
            J.b(b1VarArr[i10]);
        }
        this.f16360a.b(J.a());
        return this;
    }

    public b c(a1... a1VarArr) {
        this.f16360a.e(n1.J().a(a1VarArr).b());
        return this;
    }

    public b d(byte[] bArr) {
        e0.c cVar = new e0.c(bArr);
        this.f16363d = cVar;
        this.f16360a.h(cVar);
        return this;
    }

    public b e(int i10) {
        n nVar = new n(i10);
        this.f16364e = nVar;
        this.f16360a.i(nVar);
        return this;
    }

    public b f(ITSValidityPeriod iTSValidityPeriod) {
        this.f16360a.l(iTSValidityPeriod.c());
        return this;
    }

    public b g(int i10) {
        this.f16362c = new t((long) i10);
        return this;
    }
}
