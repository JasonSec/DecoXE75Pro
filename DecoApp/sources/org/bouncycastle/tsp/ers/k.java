package org.bouncycastle.tsp.ers;

import org.bouncycastle.asn1.tsp.e;
import org.bouncycastle.asn1.tsp.f;
import org.bouncycastle.asn1.tsp.g;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.TSPException;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final p f102326a;

    public k(p pVar) {
        this.f102326a = pVar;
    }

    public j a(c cVar) throws TSPException, ERSException {
        return new j(new g((e) null, (f) null, cVar.i()), this.f102326a);
    }
}
