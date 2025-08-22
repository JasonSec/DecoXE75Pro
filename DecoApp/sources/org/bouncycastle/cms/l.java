package org.bouncycastle.cms;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.a;

public class l extends a0 {

    /* renamed from: y  reason: collision with root package name */
    protected d f22088y;

    /* renamed from: z  reason: collision with root package name */
    protected d f22089z;

    /* access modifiers changed from: protected */
    public Map d(y yVar, b bVar, b bVar2, byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put(d.f21842a, yVar);
        hashMap.put(d.f21845d, bVar);
        hashMap.put(d.f21843b, a.p(bArr));
        hashMap.put(d.f21846e, bVar2);
        return hashMap;
    }

    public void e(d dVar) {
        this.f22088y = dVar;
    }

    public void f(d dVar) {
        this.f22089z = dVar;
    }
}
