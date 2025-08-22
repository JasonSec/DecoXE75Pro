package gn;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f87690a;

    /* renamed from: b  reason: collision with root package name */
    private t f87691b;

    /* renamed from: c  reason: collision with root package name */
    private t f87692c;

    /* renamed from: d  reason: collision with root package name */
    private b f87693d;

    /* renamed from: e  reason: collision with root package name */
    private d f87694e;

    /* renamed from: f  reason: collision with root package name */
    private n f87695f;

    /* renamed from: g  reason: collision with root package name */
    private d f87696g;

    /* renamed from: h  reason: collision with root package name */
    private c1 f87697h;

    /* renamed from: i  reason: collision with root package name */
    private org.bouncycastle.asn1.d f87698i;

    /* renamed from: j  reason: collision with root package name */
    private org.bouncycastle.asn1.d f87699j;

    /* renamed from: k  reason: collision with root package name */
    private z f87700k;

    private g(f0 f0Var) {
        this.f87690a = f0Var;
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            switch (n0Var.n()) {
                case 0:
                    this.f87691b = t.a0(n0Var, false);
                    break;
                case 1:
                    this.f87692c = t.a0(n0Var, false);
                    break;
                case 2:
                    this.f87693d = b.L(n0Var, false);
                    break;
                case 3:
                    this.f87694e = d.Q(n0Var, true);
                    break;
                case 4:
                    this.f87695f = n.J(f0.b0(n0Var, false));
                    break;
                case 5:
                    this.f87696g = d.Q(n0Var, true);
                    break;
                case 6:
                    this.f87697h = c1.Q(n0Var, false);
                    break;
                case 7:
                    this.f87698i = org.bouncycastle.asn1.d.c0(n0Var, false);
                    break;
                case 8:
                    this.f87699j = org.bouncycastle.asn1.d.c0(n0Var, false);
                    break;
                case 9:
                    this.f87700k = z.Y(n0Var, false);
                    break;
                default:
                    throw new IllegalArgumentException("unknown tag: " + n0Var.n());
            }
        }
    }

    public static g K(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f87700k;
    }

    public d L() {
        return this.f87694e;
    }

    public org.bouncycastle.asn1.d Q() {
        return this.f87698i;
    }

    public c1 S() {
        return this.f87697h;
    }

    public t T() {
        return this.f87692c;
    }

    public b V() {
        return this.f87693d;
    }

    public d W() {
        return this.f87696g;
    }

    public org.bouncycastle.asn1.d X() {
        return this.f87699j;
    }

    public n Y() {
        return this.f87695f;
    }

    public int Z() {
        t tVar = this.f87691b;
        if (tVar != null) {
            return tVar.i0();
        }
        return -1;
    }

    public c0 o() {
        return this.f87690a;
    }
}
