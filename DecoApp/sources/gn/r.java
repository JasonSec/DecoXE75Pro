package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class r extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f87736c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f87737d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f87738e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f87739f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f87740g = 4;

    /* renamed from: a  reason: collision with root package name */
    private int f87741a;

    /* renamed from: b  reason: collision with root package name */
    private h f87742b;

    public r(q qVar) {
        this.f87741a = 3;
        this.f87742b = qVar;
    }

    public r(w wVar) {
        this.f87741a = 1;
        this.f87742b = wVar;
    }

    private r(n0 n0Var) {
        h hVar;
        int n10 = n0Var.n();
        this.f87741a = n10;
        if (n10 != 0) {
            if (n10 == 1) {
                hVar = w.n0(t.a0(n0Var, false).i0());
            } else if (n10 != 2) {
                if (n10 == 3) {
                    hVar = q.L(n0Var, false);
                } else if (n10 == 4) {
                    hVar = org.bouncycastle.asn1.cms.t.Q(n0Var, false);
                } else {
                    throw new IllegalArgumentException("unknown tag in POPOPrivKey");
                }
            }
            this.f87742b = hVar;
        }
        hVar = u1.k0(n0Var, false);
        this.f87742b = hVar;
    }

    public static r J(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(n0.k0(obj));
        }
        return null;
    }

    public static r K(n0 n0Var, boolean z10) {
        return J(n0.l0(n0Var, true));
    }

    public int L() {
        return this.f87741a;
    }

    public h Q() {
        return this.f87742b;
    }

    public c0 o() {
        return new n2(false, this.f87741a, this.f87742b);
    }
}
