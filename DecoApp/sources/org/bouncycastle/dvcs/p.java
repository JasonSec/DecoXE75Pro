package org.bouncycastle.dvcs;

import in.k;
import in.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class p extends h {

    /* renamed from: b  reason: collision with root package name */
    private List f67760b;

    p(k kVar) throws DVCSConstructionException {
        super(kVar);
        n[] J = kVar.J();
        if (J != null) {
            this.f67760b = new ArrayList(J.length);
            for (int i10 = 0; i10 != J.length; i10++) {
                this.f67760b.add(new n(J[i10]));
            }
            return;
        }
        throw new DVCSConstructionException("DVCSRequest.data.certs should be specified for VPKC service");
    }

    public List b() {
        return Collections.unmodifiableList(this.f67760b);
    }
}
