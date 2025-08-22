package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.util.a;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f87634a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f87635b;

    /* renamed from: c  reason: collision with root package name */
    private final d f87636c;

    private m(f0 f0Var) {
        this.f87634a = b.K(f0Var.c0(0));
        int i10 = 1;
        if (f0Var.c0(1) instanceof n0) {
            this.f87635b = f0.a0(n0.k0(f0Var.c0(1)).m0());
            i10 = 2;
        } else {
            this.f87635b = null;
        }
        this.f87636c = u1.j0(f0Var.c0(i10));
    }

    public m(b bVar, byte[] bArr) {
        this.f87634a = bVar;
        this.f87635b = null;
        this.f87636c = new u1(a.p(bArr));
    }

    public m(b bVar, o[] oVarArr, byte[] bArr) {
        this.f87634a = bVar;
        this.f87635b = new j2((h[]) oVarArr);
        this.f87636c = new u1(a.p(bArr));
    }

    public static m K(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public o[] J() {
        f0 f0Var = this.f87635b;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        o[] oVarArr = new o[size];
        for (int i10 = 0; i10 != size; i10++) {
            oVarArr[i10] = o.K(this.f87635b.c0(i10));
        }
        return oVarArr;
    }

    public d L() {
        return new u1(this.f87636c.Z(), this.f87636c.i());
    }

    public b Q() {
        return this.f87634a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87634a);
        f0 f0Var = this.f87635b;
        if (f0Var != null) {
            iVar.a(new n2(0, f0Var));
        }
        iVar.a(this.f87636c);
        return new j2(iVar);
    }
}
