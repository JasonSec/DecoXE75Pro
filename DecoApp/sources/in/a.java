package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.ess.c;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.ocsp.b;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.y;

public class a extends w implements g {

    /* renamed from: d  reason: collision with root package name */
    public static final int f87766d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f87767e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f87768f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f87769g = 3;

    /* renamed from: h  reason: collision with root package name */
    public static final int f87770h = 4;

    /* renamed from: i  reason: collision with root package name */
    public static final int f87771i = 5;

    /* renamed from: j  reason: collision with root package name */
    public static final int f87772j = 6;

    /* renamed from: k  reason: collision with root package name */
    public static final int f87773k = 7;

    /* renamed from: l  reason: collision with root package name */
    public static final int f87774l = 8;

    /* renamed from: m  reason: collision with root package name */
    private static final boolean[] f87775m = {false, true, false, true, false, true, false, false, true};

    /* renamed from: a  reason: collision with root package name */
    private int f87776a;

    /* renamed from: b  reason: collision with root package name */
    private h f87777b;

    /* renamed from: c  reason: collision with root package name */
    private y f87778c;

    public a(int i10, h hVar) {
        this.f87776a = i10;
        this.f87777b = hVar;
    }

    private a(n0 n0Var) {
        h hVar;
        int n10 = n0Var.n();
        this.f87776a = n10;
        switch (n10) {
            case 0:
                hVar = o.L(n0Var, false);
                break;
            case 1:
                hVar = c.K(n0Var.m0());
                break;
            case 2:
                hVar = b0.L(n0Var, false);
                break;
            case 3:
                hVar = n.L(n0Var.m0());
                break;
            case 4:
                hVar = p.K(n0Var, false);
                break;
            case 5:
                hVar = org.bouncycastle.asn1.ocsp.c.J(n0Var.m0());
                break;
            case 6:
                hVar = b.L(n0Var, false);
                break;
            case 7:
                hVar = org.bouncycastle.asn1.ocsp.g.K(n0Var, false);
                break;
            case 8:
                hVar = wn.b.K(n0Var.m0());
                break;
            default:
                throw new IllegalArgumentException("Unknown tag: " + this.f87776a);
        }
        this.f87777b = hVar;
    }

    public a(y yVar) {
        this.f87776a = -1;
        this.f87778c = yVar;
    }

    public static a[] J(f0 f0Var) {
        int size = f0Var.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = L(f0Var.c0(i10));
        }
        return aVarArr;
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj instanceof n0) {
            return new a((n0) obj);
        }
        if (obj != null) {
            return new a(y.S(obj));
        }
        return null;
    }

    public y K() {
        return this.f87778c;
    }

    public h Q() {
        return this.f87777b;
    }

    public int n() {
        return this.f87776a;
    }

    public c0 o() {
        y yVar = this.f87778c;
        if (yVar != null) {
            return yVar.o();
        }
        boolean[] zArr = f87775m;
        int i10 = this.f87776a;
        return new n2(zArr[i10], i10, this.f87777b);
    }

    public String toString() {
        return "CertEtcToken {\n" + this.f87777b + "}\n";
    }
}
