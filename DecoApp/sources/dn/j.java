package dn;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class j extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f87625c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f87626d = 1;

    /* renamed from: a  reason: collision with root package name */
    private final int f87627a;

    /* renamed from: b  reason: collision with root package name */
    private final w f87628b;

    public j(k kVar) {
        this((h) kVar);
    }

    public j(m mVar) {
        this((h) new n2(0, mVar));
    }

    private j(h hVar) {
        w wVar;
        if ((hVar instanceof f0) || (hVar instanceof k)) {
            this.f87627a = 0;
            wVar = k.J(hVar);
        } else if (hVar instanceof n0) {
            this.f87627a = 1;
            wVar = m.K(((n0) hVar).m0());
        } else {
            throw new IllegalArgumentException("Unknown check object in integrity check.");
        }
        this.f87628b = wVar;
    }

    public static j J(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return new j((h) c0.V((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Unable to parse integrity check details.");
            }
        } else if (obj != null) {
            return new j((h) obj);
        } else {
            return null;
        }
    }

    public w K() {
        return this.f87628b;
    }

    public int L() {
        return this.f87627a;
    }

    public c0 o() {
        w wVar = this.f87628b;
        return wVar instanceof m ? new n2(0, wVar) : wVar.o();
    }
}
