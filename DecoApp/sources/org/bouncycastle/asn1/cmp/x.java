package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.z;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private t f95827a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f95828b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f95829c;

    /* renamed from: d  reason: collision with root package name */
    private o f95830d;

    /* renamed from: e  reason: collision with root package name */
    private b f95831e;

    /* renamed from: f  reason: collision with root package name */
    private z f95832f;

    /* renamed from: g  reason: collision with root package name */
    private z f95833g;

    /* renamed from: h  reason: collision with root package name */
    private z f95834h;

    /* renamed from: i  reason: collision with root package name */
    private z f95835i;

    /* renamed from: j  reason: collision with root package name */
    private z f95836j;

    /* renamed from: k  reason: collision with root package name */
    private v f95837k;

    /* renamed from: l  reason: collision with root package name */
    private f0 f95838l;

    public x(int i10, b0 b0Var, b0 b0Var2) {
        this(new t((long) i10), b0Var, b0Var2);
    }

    private x(t tVar, b0 b0Var, b0 b0Var2) {
        this.f95827a = tVar;
        this.f95828b = b0Var;
        this.f95829c = b0Var2;
    }

    private void a(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    private static f0 c(o oVar) {
        return new j2((h) oVar);
    }

    private static f0 d(o[] oVarArr) {
        if (oVarArr != null) {
            return new j2((h[]) oVarArr);
        }
        return null;
    }

    public w b() {
        i iVar = new i(12);
        iVar.a(this.f95827a);
        iVar.a(this.f95828b);
        iVar.a(this.f95829c);
        a(iVar, 0, this.f95830d);
        a(iVar, 1, this.f95831e);
        a(iVar, 2, this.f95832f);
        a(iVar, 3, this.f95833g);
        a(iVar, 4, this.f95834h);
        a(iVar, 5, this.f95835i);
        a(iVar, 6, this.f95836j);
        a(iVar, 7, this.f95837k);
        a(iVar, 8, this.f95838l);
        this.f95830d = null;
        this.f95831e = null;
        this.f95832f = null;
        this.f95833g = null;
        this.f95834h = null;
        this.f95835i = null;
        this.f95836j = null;
        this.f95837k = null;
        this.f95838l = null;
        return w.Q(new j2(iVar));
    }

    public x e(v vVar) {
        this.f95837k = vVar;
        return this;
    }

    public x f(f0 f0Var) {
        this.f95838l = f0Var;
        return this;
    }

    public x g(o oVar) {
        return f(c(oVar));
    }

    public x h(o[] oVarArr) {
        return f(d(oVarArr));
    }

    public x i(o oVar) {
        this.f95830d = oVar;
        return this;
    }

    public x j(b bVar) {
        this.f95831e = bVar;
        return this;
    }

    public x k(z zVar) {
        this.f95833g = zVar;
        return this;
    }

    public x l(byte[] bArr) {
        return k(bArr == null ? null : new f2(bArr));
    }

    public x m(z zVar) {
        this.f95836j = zVar;
        return this;
    }

    public x n(byte[] bArr) {
        return m(bArr == null ? null : new f2(bArr));
    }

    public x o(z zVar) {
        this.f95832f = zVar;
        return this;
    }

    public x p(byte[] bArr) {
        return o(bArr == null ? null : new f2(bArr));
    }

    public x q(z zVar) {
        this.f95835i = zVar;
        return this;
    }

    public x r(byte[] bArr) {
        return q(bArr == null ? null : new f2(bArr));
    }

    public x s(z zVar) {
        this.f95834h = zVar;
        return this;
    }

    public x t(byte[] bArr) {
        return s(bArr == null ? null : new f2(bArr));
    }
}
