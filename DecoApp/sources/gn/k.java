package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final u f87714a;

    /* renamed from: b  reason: collision with root package name */
    private final h f87715b;

    private k(f0 f0Var) {
        h hVar;
        this.f87714a = u.K(f0Var.c0(0));
        if (f0Var.size() > 1) {
            boolean z10 = f0Var.c0(1) instanceof r0;
            hVar = f0Var.c0(1);
            if (!z10) {
                hVar = b0.K(hVar);
            }
        } else {
            hVar = null;
        }
        this.f87715b = hVar;
    }

    public k(u uVar) {
        this.f87714a = uVar;
        this.f87715b = null;
    }

    public k(u uVar, r0 r0Var) {
        this.f87714a = uVar;
        this.f87715b = r0Var;
    }

    public k(u uVar, b0 b0Var) {
        this.f87714a = uVar;
        this.f87715b = b0Var;
    }

    public static k K(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public h J() {
        return this.f87715b;
    }

    public u L() {
        return this.f87714a;
    }

    public boolean Q() {
        return this.f87715b != null;
    }

    public boolean S() {
        return this.f87715b instanceof r0;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87714a);
        h hVar = this.f87715b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
