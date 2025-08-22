package org.bouncycastle.cms;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cms.l0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.j;

public class t1 extends x1 {

    /* renamed from: i  reason: collision with root package name */
    static Map f22195i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    static Map f22196j;

    /* renamed from: h  reason: collision with root package name */
    private l0 f22197h;

    static {
        HashMap hashMap = new HashMap();
        f22196j = hashMap;
        y yVar = c.f21800b;
        hashMap.put(yVar, j.g(8));
        Map map = f22196j;
        y yVar2 = c.f21808f;
        map.put(yVar2, j.g(16));
        Map map2 = f22196j;
        y yVar3 = c.f21810g;
        map2.put(yVar3, j.g(16));
        Map map3 = f22196j;
        y yVar4 = c.f21812h;
        map3.put(yVar4, j.g(16));
        f22195i.put(yVar, j.g(192));
        f22195i.put(yVar2, j.g(128));
        f22195i.put(yVar3, j.g(192));
        f22195i.put(yVar4, j.g(256));
    }

    t1(l0 l0Var, b bVar, i0 i0Var, a aVar) {
        super(l0Var.S(), bVar, i0Var, aVar);
        this.f22197h = l0Var;
        this.f22215a = new r1();
    }

    /* access modifiers changed from: protected */
    public z1 k(u1 u1Var) throws CMSException, IOException {
        q1 q1Var = (q1) u1Var;
        b K = b.K(b.K(this.f22197h.S()).Q());
        return q1Var.b(K, this.f22217c, q1Var.c(q1Var.e(), n(), ((Integer) f22195i.get(K.J())).intValue()), this.f22197h.J().b0());
    }

    public String l() {
        if (this.f22197h.Q() != null) {
            return this.f22197h.Q().J().d0();
        }
        return null;
    }

    public byte[] m() {
        h Q;
        try {
            if (this.f22197h.Q() == null || (Q = this.f22197h.Q().Q()) == null) {
                return null;
            }
            return Q.o().getEncoded();
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public b n() {
        return this.f22197h.Q();
    }
}
