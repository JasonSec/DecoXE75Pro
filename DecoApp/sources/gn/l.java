package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.t;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class l extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private t f87716a;

    /* renamed from: b  reason: collision with root package name */
    private m f87717b;

    public l(m mVar) {
        this.f87717b = mVar;
    }

    public l(t tVar) {
        this.f87716a = tVar;
    }

    public static l J(Object obj) {
        return obj instanceof l ? (l) obj : obj instanceof n0 ? new l(t.Q((n0) obj, false)) : obj instanceof m ? new l((m) obj) : new l(m.Q(obj));
    }

    public h K() {
        m mVar = this.f87717b;
        return mVar != null ? mVar : this.f87716a;
    }

    public boolean L() {
        return this.f87717b != null;
    }

    public c0 o() {
        m mVar = this.f87717b;
        return mVar != null ? mVar.o() : new n2(false, 0, (h) this.f87716a);
    }
}
