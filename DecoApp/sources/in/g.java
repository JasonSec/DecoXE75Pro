package in;

import java.math.BigInteger;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.z;

public class g extends w {

    /* renamed from: j  reason: collision with root package name */
    private static final int f87821j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f87822k = 0;

    /* renamed from: l  reason: collision with root package name */
    private static final int f87823l = 1;

    /* renamed from: m  reason: collision with root package name */
    private static final int f87824m = 2;

    /* renamed from: n  reason: collision with root package name */
    private static final int f87825n = 3;

    /* renamed from: o  reason: collision with root package name */
    private static final int f87826o = 4;

    /* renamed from: a  reason: collision with root package name */
    private int f87827a = 1;

    /* renamed from: b  reason: collision with root package name */
    private m f87828b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f87829c;

    /* renamed from: d  reason: collision with root package name */
    private j f87830d;

    /* renamed from: e  reason: collision with root package name */
    private c0 f87831e;

    /* renamed from: f  reason: collision with root package name */
    private s0 f87832f;

    /* renamed from: g  reason: collision with root package name */
    private c0 f87833g;

    /* renamed from: h  reason: collision with root package name */
    private c0 f87834h;

    /* renamed from: i  reason: collision with root package name */
    private z f87835i;

    private g(f0 f0Var) {
        int i10;
        if (f0Var.c0(0) instanceof t) {
            this.f87827a = t.Z(f0Var.c0(0)).i0();
            i10 = 1;
        } else {
            this.f87827a = 1;
            i10 = 0;
        }
        this.f87828b = m.J(f0Var.c0(i10));
        for (int i11 = i10 + 1; i11 < f0Var.size(); i11++) {
            h c02 = f0Var.c0(i11);
            if (c02 instanceof t) {
                this.f87829c = t.Z(c02).c0();
            } else if (!(c02 instanceof o) && (c02 instanceof n0)) {
                n0 k02 = n0.k0(c02);
                int n10 = k02.n();
                if (n10 == 0) {
                    this.f87831e = c0.Q(k02, false);
                } else if (n10 == 1) {
                    this.f87832f = s0.J(f0.b0(k02, false));
                } else if (n10 == 2) {
                    this.f87833g = c0.Q(k02, false);
                } else if (n10 == 3) {
                    this.f87834h = c0.Q(k02, false);
                } else if (n10 == 4) {
                    this.f87835i = z.Y(k02, false);
                } else {
                    throw new IllegalArgumentException("unknown tag number encountered: " + n10);
                }
            } else {
                this.f87830d = j.K(c02);
            }
        }
    }

    public static g Q(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public static g S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public c0 J() {
        return this.f87833g;
    }

    public c0 K() {
        return this.f87834h;
    }

    public z L() {
        return this.f87835i;
    }

    public BigInteger T() {
        return this.f87829c;
    }

    public s0 V() {
        return this.f87832f;
    }

    public j W() {
        return this.f87830d;
    }

    public c0 X() {
        return this.f87831e;
    }

    public m Y() {
        return this.f87828b;
    }

    public int Z() {
        return this.f87827a;
    }

    public org.bouncycastle.asn1.c0 o() {
        i iVar = new i(9);
        if (this.f87827a != 1) {
            iVar.a(new t((long) this.f87827a));
        }
        iVar.a(this.f87828b);
        if (this.f87829c != null) {
            iVar.a(new t(this.f87829c));
        }
        j jVar = this.f87830d;
        if (jVar != null) {
            iVar.a(jVar);
        }
        int[] iArr = {0, 1, 2, 3, 4};
        h[] hVarArr = {this.f87831e, this.f87832f, this.f87833g, this.f87834h, this.f87835i};
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            h hVar = hVarArr[i10];
            if (hVar != null) {
                iVar.a(new n2(false, i11, hVar));
            }
        }
        return new j2(iVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DVCSRequestInformation {\n");
        if (this.f87827a != 1) {
            stringBuffer.append("version: " + this.f87827a + "\n");
        }
        stringBuffer.append("service: " + this.f87828b + "\n");
        if (this.f87829c != null) {
            stringBuffer.append("nonce: " + this.f87829c + "\n");
        }
        if (this.f87830d != null) {
            stringBuffer.append("requestTime: " + this.f87830d + "\n");
        }
        if (this.f87831e != null) {
            stringBuffer.append("requester: " + this.f87831e + "\n");
        }
        if (this.f87832f != null) {
            stringBuffer.append("requestPolicy: " + this.f87832f + "\n");
        }
        if (this.f87833g != null) {
            stringBuffer.append("dvcs: " + this.f87833g + "\n");
        }
        if (this.f87834h != null) {
            stringBuffer.append("dataLocations: " + this.f87834h + "\n");
        }
        if (this.f87835i != null) {
            stringBuffer.append("extensions: " + this.f87835i + "\n");
        }
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }
}
