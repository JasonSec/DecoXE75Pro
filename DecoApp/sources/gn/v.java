package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class v extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final t f87755c = new t(0);

    /* renamed from: d  reason: collision with root package name */
    public static final t f87756d = new t(1);

    /* renamed from: e  reason: collision with root package name */
    public static final t f87757e = new t(2);

    /* renamed from: f  reason: collision with root package name */
    public static final t f87758f = new t(3);

    /* renamed from: a  reason: collision with root package name */
    private t f87759a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f87760b;

    private v(f0 f0Var) {
        this.f87759a = t.Z(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f87760b = b0.K(f0Var.c0(1));
        }
    }

    public v(t tVar, b0 b0Var) {
        this.f87759a = tVar;
        this.f87760b = b0Var;
    }

    public static v J(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(f0.a0(obj));
        }
        return null;
    }

    public b0 K() {
        return this.f87760b;
    }

    public t L() {
        return this.f87759a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87759a);
        b0 b0Var = this.f87760b;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        return new j2(iVar);
    }
}
