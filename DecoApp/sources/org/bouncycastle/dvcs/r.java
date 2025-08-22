package org.bouncycastle.dvcs;

import in.k;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.l0;

public class r extends h {

    /* renamed from: b  reason: collision with root package name */
    private l0 f67761b;

    r(k kVar) throws DVCSConstructionException {
        super(kVar);
        d();
    }

    private void d() throws DVCSConstructionException {
        if (this.f67761b != null) {
            return;
        }
        if (this.f67752a.Q() != null) {
            try {
                this.f67761b = new l0(this.f67752a.Q().b0());
            } catch (CMSException e10) {
                throw new DVCSConstructionException("Can't read CMS SignedData from input", e10);
            }
        } else {
            throw new DVCSConstructionException("DVCSRequest.data.message should be specified for VSD service");
        }
    }

    public byte[] b() {
        return this.f67752a.Q().b0();
    }

    public l0 c() {
        return this.f67761b;
    }
}
