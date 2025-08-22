package in;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class i extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private b f87852a;

    /* renamed from: b  reason: collision with root package name */
    private d f87853b;

    public i(b bVar) {
        this.f87852a = bVar;
    }

    public i(d dVar) {
        this.f87853b = dVar;
    }

    public static i L(Object obj) {
        if (obj == null || (obj instanceof i)) {
            return (i) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return L(c0.V((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        } else if (obj instanceof f0) {
            return new i(b.S(obj));
        } else {
            if (obj instanceof n0) {
                return new i(d.K(n0.k0(obj), false));
            }
            throw new IllegalArgumentException("Couldn't convert from object to DVCSResponse: " + obj.getClass().getName());
        }
    }

    public static i Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f87852a;
    }

    public d K() {
        return this.f87853b;
    }

    public c0 o() {
        b bVar = this.f87852a;
        return bVar != null ? bVar.o() : new n2(false, 0, (h) this.f87853b);
    }

    public String toString() {
        StringBuilder sb2;
        String dVar;
        if (this.f87852a != null) {
            sb2 = new StringBuilder();
            sb2.append("DVCSResponse {\ndvCertInfo: ");
            dVar = this.f87852a.toString();
        } else {
            sb2 = new StringBuilder();
            sb2.append("DVCSResponse {\ndvErrorNote: ");
            dVar = this.f87853b.toString();
        }
        sb2.append(dVar);
        sb2.append("}\n");
        return sb2.toString();
    }
}
