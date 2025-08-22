package org.bouncycastle.cms;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;

public class w0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    protected static final Set f22212a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Map f22213b;

    static {
        HashSet hashSet = new HashSet();
        f22212a = hashSet;
        HashMap hashMap = new HashMap();
        f22213b = hashMap;
        hashSet.add(s.f96792a5);
        hashSet.add(s.f96795b5);
        hashSet.add(s.f96798c5);
        hashSet.add(s.f96801d5);
        hashSet.add(b.f96694c);
        hashSet.add(b.f96692a);
        hashSet.add(b.f96693b);
        hashSet.add(b.f96702k);
        hashSet.add(org.bouncycastle.asn1.teletrust.b.f97013g);
        hashSet.add(org.bouncycastle.asn1.teletrust.b.f97012f);
        hashSet.add(org.bouncycastle.asn1.teletrust.b.f97014h);
        y yVar = a.f96037o;
        y yVar2 = a.f96035m;
        d2 d2Var = d2.f96091b;
        hashMap.put(yVar, new org.bouncycastle.asn1.x509.b(yVar2, d2Var));
        hashMap.put(vn.a.f98440i, new org.bouncycastle.asn1.x509.b(vn.a.f98438g, d2Var));
        hashMap.put(vn.a.f98441j, new org.bouncycastle.asn1.x509.b(vn.a.f98439h, d2Var));
    }

    public org.bouncycastle.asn1.x509.b a(org.bouncycastle.asn1.x509.b bVar) {
        if (f22212a.contains(bVar.J())) {
            return new org.bouncycastle.asn1.x509.b(s.Z4, d2.f96091b);
        }
        Map map = f22213b;
        return map.containsKey(bVar.J()) ? (org.bouncycastle.asn1.x509.b) map.get(bVar.J()) : bVar;
    }
}
