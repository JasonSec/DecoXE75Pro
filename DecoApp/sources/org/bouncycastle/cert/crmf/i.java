package org.bouncycastle.cert.crmf;

import gn.b;
import gn.l;
import gn.o;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.t;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.w;

public class i implements e {

    /* renamed from: b  reason: collision with root package name */
    public static final int f97862b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97863c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97864d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final y f97865e = b.f87676g;

    /* renamed from: a  reason: collision with root package name */
    private final o f97866a;

    public i(o oVar) {
        this.f97866a = oVar;
    }

    public int a() {
        return this.f97866a.K();
    }

    public w b() throws CRMFException {
        try {
            return new w(new n(k.f95923v4, t.L(l.J(this.f97866a.L()).K())));
        } catch (CMSException e10) {
            throw new CRMFException("CMS parsing error: " + e10.getMessage(), e10.getCause());
        } catch (Exception e11) {
            throw new CRMFException("CRMF parsing error: " + e11.getMessage(), e11);
        }
    }

    public boolean c() {
        return !l.J(this.f97866a.L()).L();
    }

    public y getType() {
        return f97865e;
    }

    public h getValue() {
        return this.f97866a;
    }
}
