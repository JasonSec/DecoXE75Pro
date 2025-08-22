package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.z;

public class k extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private z f87856a;

    /* renamed from: b  reason: collision with root package name */
    private t f87857b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f87858c;

    public k(n nVar) {
        this.f87858c = new j2((h) nVar);
    }

    private k(f0 f0Var) {
        this.f87858c = f0Var;
    }

    public k(t tVar) {
        this.f87857b = tVar;
    }

    public k(z zVar) {
        this.f87856a = zVar;
    }

    public k(byte[] bArr) {
        this.f87856a = new f2(bArr);
    }

    public k(n[] nVarArr) {
        this.f87858c = new j2((h[]) nVarArr);
    }

    public static k K(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj instanceof z) {
            return new k((z) obj);
        }
        if (obj instanceof f0) {
            return new k(t.L(obj));
        }
        if (obj instanceof n0) {
            return new k(f0.b0((n0) obj, false));
        }
        throw new IllegalArgumentException("Unknown object submitted to getInstance: " + obj.getClass().getName());
    }

    public static k L(n0 n0Var, boolean z10) {
        return K(n0Var.m0());
    }

    public n[] J() {
        f0 f0Var = this.f87858c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        n[] nVarArr = new n[size];
        for (int i10 = 0; i10 != size; i10++) {
            nVarArr[i10] = n.Q(this.f87858c.c0(i10));
        }
        return nVarArr;
    }

    public z Q() {
        return this.f87856a;
    }

    public t S() {
        return this.f87857b;
    }

    public c0 o() {
        z zVar = this.f87856a;
        if (zVar != null) {
            return zVar.o();
        }
        t tVar = this.f87857b;
        return tVar != null ? tVar.o() : new n2(false, 0, (h) this.f87858c);
    }

    public String toString() {
        StringBuilder sb2;
        Object obj;
        if (this.f87856a != null) {
            sb2 = new StringBuilder();
            sb2.append("Data {\n");
            obj = this.f87856a;
        } else if (this.f87857b != null) {
            sb2 = new StringBuilder();
            sb2.append("Data {\n");
            obj = this.f87857b;
        } else {
            sb2 = new StringBuilder();
            sb2.append("Data {\n");
            obj = this.f87858c;
        }
        sb2.append(obj);
        sb2.append("}\n");
        return sb2.toString();
    }
}
