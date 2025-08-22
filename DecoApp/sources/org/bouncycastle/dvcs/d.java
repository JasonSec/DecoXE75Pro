package org.bouncycastle.dvcs;

import in.k;

public class d extends h {
    d(k kVar) throws DVCSConstructionException {
        super(kVar);
        c();
    }

    private void c() throws DVCSConstructionException {
        if (this.f67752a.Q() == null) {
            throw new DVCSConstructionException("DVCSRequest.data.message should be specified for CPD service");
        }
    }

    public byte[] b() {
        return this.f67752a.Q().b0();
    }
}
