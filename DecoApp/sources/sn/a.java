package sn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.c1;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f98252a;

    /* renamed from: b  reason: collision with root package name */
    private c1 f98253b;

    /* renamed from: c  reason: collision with root package name */
    private r f98254c;

    private a(f0 f0Var) {
        this.f98252a = f0Var;
        this.f98253b = c1.L(f0Var.c0(0));
        this.f98254c = r.Z(f0Var.c0(1));
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public c2 J() {
        r rVar = this.f98254c;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f98254c.getString(), false);
    }

    public r K() {
        return this.f98254c;
    }

    public c1 Q() {
        return this.f98253b;
    }

    public c0 o() {
        return this.f98252a;
    }
}
