package org.bouncycastle.cert.dane;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.e;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public class h implements s {

    /* renamed from: a  reason: collision with root package name */
    private final Map f97941a;

    h(List list) {
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            hashMap.put(bVar.b(), bVar);
        }
        this.f97941a = Collections.unmodifiableMap(hashMap);
    }

    public s a() {
        Collection<b> b10 = b((q) null);
        ArrayList arrayList = new ArrayList(b10.size());
        for (b a10 : b10) {
            arrayList.add(a10.a());
        }
        return new e(arrayList);
    }

    public Collection b(q qVar) throws StoreException {
        if (qVar == null) {
            return this.f97941a.values();
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f97941a.values()) {
            if (qVar.h8(next)) {
                arrayList.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
