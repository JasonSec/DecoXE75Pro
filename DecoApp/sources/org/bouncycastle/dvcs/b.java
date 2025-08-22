package org.bouncycastle.dvcs;

import in.k;

public class b extends h {
    b(k kVar) throws DVCSConstructionException {
        super(kVar);
        c();
    }

    private void c() throws DVCSConstructionException {
        if (this.f67752a.S() == null) {
            throw new DVCSConstructionException("DVCSRequest.data.messageImprint should be specified for CCPD service");
        }
    }

    public k b() {
        return new k(this.f67752a.S());
    }
}
