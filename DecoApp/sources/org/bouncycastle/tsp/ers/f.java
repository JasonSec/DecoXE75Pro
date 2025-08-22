package org.bouncycastle.tsp.ers;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.o;

public abstract class f implements g {

    /* renamed from: a  reason: collision with root package name */
    private Map<b, byte[]> f102321a = new HashMap();

    public byte[] a(o oVar) {
        b a10 = oVar.a();
        if (this.f102321a.containsKey(a10)) {
            return this.f102321a.get(a10);
        }
        byte[] b10 = b(oVar);
        this.f102321a.put(a10, b10);
        return b10;
    }

    /* access modifiers changed from: protected */
    public abstract byte[] b(o oVar);
}
