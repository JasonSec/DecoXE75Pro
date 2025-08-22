package org.bouncycastle.cms;

import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.asn1.cms.a;
import org.bouncycastle.asn1.cms.b;
import org.bouncycastle.asn1.cms.i;
import org.bouncycastle.asn1.cms.j;
import org.bouncycastle.asn1.cms.w0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.y;

public class x0 implements d {

    /* renamed from: g  reason: collision with root package name */
    private final Hashtable f22214g;

    public x0() {
        this.f22214g = new Hashtable();
    }

    public x0(b bVar) {
        this.f22214g = bVar != null ? bVar.j() : new Hashtable();
    }

    private static Hashtable b(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    public b a(Map map) {
        return new b(c(map));
    }

    /* access modifiers changed from: protected */
    public Hashtable c(Map map) {
        y e02;
        Hashtable b10 = b(this.f22214g);
        y yVar = j.f95912a;
        if (!b10.containsKey(yVar) && (e02 = y.e0(map.get(d.f21842a))) != null) {
            a aVar = new a(yVar, new l2((h) e02));
            b10.put(aVar.J(), aVar);
        }
        y yVar2 = j.f95914c;
        if (!b10.containsKey(yVar2)) {
            a aVar2 = new a(yVar2, new l2((h) new w0(new Date())));
            b10.put(aVar2.J(), aVar2);
        }
        y yVar3 = j.f95913b;
        if (!b10.containsKey(yVar3)) {
            a aVar3 = new a(yVar3, new l2((h) new f2((byte[]) map.get(d.f21843b))));
            b10.put(aVar3.J(), aVar3);
        }
        y yVar4 = j.f95918g;
        if (!b10.contains(yVar4)) {
            a aVar4 = new a(yVar4, new l2((h) new i((org.bouncycastle.asn1.x509.b) map.get(d.f21845d), 1, (org.bouncycastle.asn1.x509.b) map.get(d.f21847f))));
            b10.put(aVar4.J(), aVar4);
        }
        return b10;
    }
}
