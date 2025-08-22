package org.bouncycastle.cms;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.asn1.cms.a;
import org.bouncycastle.asn1.cms.b;
import org.bouncycastle.asn1.cms.i;
import org.bouncycastle.asn1.cms.j;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.y;

public class u0 implements d {

    /* renamed from: g  reason: collision with root package name */
    private final Hashtable f22198g;

    public u0() {
        this.f22198g = new Hashtable();
    }

    public u0(b bVar) {
        this.f22198g = bVar != null ? bVar.j() : new Hashtable();
    }

    public b a(Map map) {
        return new b(b(map));
    }

    /* access modifiers changed from: protected */
    public Hashtable b(Map map) {
        Hashtable hashtable = new Hashtable();
        Enumeration keys = this.f22198g.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable.put(nextElement, this.f22198g.get(nextElement));
        }
        y yVar = j.f95912a;
        if (!hashtable.containsKey(yVar)) {
            a aVar = new a(yVar, new l2((h) y.e0(map.get(d.f21842a))));
            hashtable.put(aVar.J(), aVar);
        }
        y yVar2 = j.f95913b;
        if (!hashtable.containsKey(yVar2)) {
            a aVar2 = new a(yVar2, new l2((h) new f2((byte[]) map.get(d.f21843b))));
            hashtable.put(aVar2.J(), aVar2);
        }
        y yVar3 = j.f95918g;
        if (!hashtable.contains(yVar3)) {
            a aVar3 = new a(yVar3, new l2((h) new i((org.bouncycastle.asn1.x509.b) map.get(d.f21845d), 2, (org.bouncycastle.asn1.x509.b) map.get(d.f21846e))));
            hashtable.put(aVar3.J(), aVar3);
        }
        return hashtable;
    }
}
