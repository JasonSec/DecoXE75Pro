package fn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.h0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private h0 f87666a;

    /* renamed from: b  reason: collision with root package name */
    private z f87667b;

    public b(h0 h0Var, z zVar) {
        if (h0Var != null) {
            this.f87666a = h0Var;
            this.f87667b = zVar;
            return;
        }
        throw new IllegalArgumentException("Ephemeral public key cannot be null");
    }

    private b(f0 f0Var) {
        if (f0Var.size() == 1 || f0Var.size() == 2) {
            this.f87666a = h0.K(f0Var.c0(0));
            if (f0Var.size() > 1) {
                this.f87667b = z.a0((n0) f0Var.c0(1), true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Sequence has incorrect number of elements");
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public static b Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public z J() {
        return this.f87667b;
    }

    public h0 K() {
        return this.f87666a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87666a);
        z zVar = this.f87667b;
        if (zVar != null) {
            iVar.a(new n2(true, 0, (h) zVar));
        }
        return new j2(iVar);
    }
}
