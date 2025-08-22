package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d1 extends w {

    /* renamed from: a  reason: collision with root package name */
    t f97238a;

    /* renamed from: b  reason: collision with root package name */
    b f97239b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.x500.d f97240c;

    /* renamed from: d  reason: collision with root package name */
    j1 f97241d;

    /* renamed from: e  reason: collision with root package name */
    j1 f97242e;

    /* renamed from: f  reason: collision with root package name */
    f0 f97243f;

    /* renamed from: g  reason: collision with root package name */
    z f97244g;

    public static class b extends w {

        /* renamed from: a  reason: collision with root package name */
        f0 f97245a;

        /* renamed from: b  reason: collision with root package name */
        z f97246b;

        private b(f0 f0Var) {
            if (f0Var.size() < 2 || f0Var.size() > 3) {
                throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
            }
            this.f97245a = f0Var;
        }

        public static b K(Object obj) {
            if (obj instanceof b) {
                return (b) obj;
            }
            if (obj != null) {
                return new b(f0.a0(obj));
            }
            return null;
        }

        public z J() {
            if (this.f97246b == null && this.f97245a.size() == 3) {
                this.f97246b = z.X(this.f97245a.c0(2));
            }
            return this.f97246b;
        }

        public j1 L() {
            return j1.K(this.f97245a.c0(1));
        }

        public t Q() {
            return t.Z(this.f97245a.c0(0));
        }

        public boolean S() {
            return this.f97245a.size() == 3;
        }

        public c0 o() {
            return this.f97245a;
        }
    }

    private class c implements Enumeration {
        private c() {
        }

        public boolean hasMoreElements() {
            return false;
        }

        public Object nextElement() {
            throw new NoSuchElementException("Empty Enumeration");
        }
    }

    private class d implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        private final Enumeration f97248j0;

        d(Enumeration enumeration) {
            this.f97248j0 = enumeration;
        }

        public boolean hasMoreElements() {
            return this.f97248j0.hasMoreElements();
        }

        public Object nextElement() {
            return b.K(this.f97248j0.nextElement());
        }
    }

    public d1(f0 f0Var) {
        if (f0Var.size() < 3 || f0Var.size() > 7) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        int i10 = 0;
        if (f0Var.c0(0) instanceof t) {
            this.f97238a = t.Z(f0Var.c0(0));
            i10 = 1;
        } else {
            this.f97238a = null;
        }
        int i11 = i10 + 1;
        this.f97239b = b.K(f0Var.c0(i10));
        int i12 = i11 + 1;
        this.f97240c = org.bouncycastle.asn1.x500.d.L(f0Var.c0(i11));
        int i13 = i12 + 1;
        this.f97241d = j1.K(f0Var.c0(i12));
        if (i13 < f0Var.size() && ((f0Var.c0(i13) instanceof q0) || (f0Var.c0(i13) instanceof o) || (f0Var.c0(i13) instanceof j1))) {
            this.f97242e = j1.K(f0Var.c0(i13));
            i13++;
        }
        if (i13 < f0Var.size() && !(f0Var.c0(i13) instanceof n0)) {
            this.f97243f = f0.a0(f0Var.c0(i13));
            i13++;
        }
        if (i13 < f0Var.size() && (f0Var.c0(i13) instanceof n0)) {
            this.f97244g = z.X(f0.b0((n0) f0Var.c0(i13), true));
        }
    }

    public static d1 K(Object obj) {
        if (obj instanceof d1) {
            return (d1) obj;
        }
        if (obj != null) {
            return new d1(f0.a0(obj));
        }
        return null;
    }

    public static d1 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public z J() {
        return this.f97244g;
    }

    public org.bouncycastle.asn1.x500.d Q() {
        return this.f97240c;
    }

    public j1 S() {
        return this.f97242e;
    }

    public Enumeration T() {
        f0 f0Var = this.f97243f;
        return f0Var == null ? new c() : new d(f0Var.d0());
    }

    public b[] V() {
        f0 f0Var = this.f97243f;
        if (f0Var == null) {
            return new b[0];
        }
        int size = f0Var.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 < size; i10++) {
            bVarArr[i10] = b.K(this.f97243f.c0(i10));
        }
        return bVarArr;
    }

    public b W() {
        return this.f97239b;
    }

    public j1 X() {
        return this.f97241d;
    }

    public t Y() {
        return this.f97238a;
    }

    public int Z() {
        t tVar = this.f97238a;
        if (tVar == null) {
            return 1;
        }
        return tVar.i0() + 1;
    }

    public c0 o() {
        i iVar = new i(7);
        t tVar = this.f97238a;
        if (tVar != null) {
            iVar.a(tVar);
        }
        iVar.a(this.f97239b);
        iVar.a(this.f97240c);
        iVar.a(this.f97241d);
        j1 j1Var = this.f97242e;
        if (j1Var != null) {
            iVar.a(j1Var);
        }
        f0 f0Var = this.f97243f;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        z zVar = this.f97244g;
        if (zVar != null) {
            iVar.a(new n2(0, zVar));
        }
        return new j2(iVar);
    }
}
