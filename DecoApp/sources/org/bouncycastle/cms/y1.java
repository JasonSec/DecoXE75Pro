package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.util.k;

public class y1 implements k<x1> {

    /* renamed from: a  reason: collision with root package name */
    private final List f22228a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f22229b;

    public y1(Collection<x1> collection) {
        this.f22229b = new HashMap();
        for (x1 next : collection) {
            v1 j10 = next.j();
            ArrayList arrayList = (ArrayList) this.f22229b.get(j10);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.f22229b.put(j10, arrayList);
            }
            arrayList.add(next);
        }
        this.f22228a = new ArrayList(collection);
    }

    public y1(x1 x1Var) {
        HashMap hashMap = new HashMap();
        this.f22229b = hashMap;
        ArrayList arrayList = new ArrayList(1);
        this.f22228a = arrayList;
        arrayList.add(x1Var);
        hashMap.put(x1Var.j(), arrayList);
    }

    public x1 b(v1 v1Var) {
        Collection<x1> d10 = d(v1Var);
        if (d10.size() == 0) {
            return null;
        }
        return d10.iterator().next();
    }

    public Collection<x1> c() {
        return new ArrayList(this.f22228a);
    }

    public Collection<x1> d(v1 v1Var) {
        if (v1Var instanceof h1) {
            h1 h1Var = (h1) v1Var;
            d b10 = h1Var.b();
            byte[] e10 = h1Var.e();
            if (!(b10 == null || e10 == null)) {
                ArrayList arrayList = new ArrayList();
                Collection<x1> d10 = d(new h1(b10, h1Var.d()));
                if (d10 != null) {
                    arrayList.addAll(d10);
                }
                Collection<x1> d11 = d(new h1(e10));
                if (d11 != null) {
                    arrayList.addAll(d11);
                }
                return arrayList;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f22229b.get(v1Var);
        return arrayList2 == null ? new ArrayList() : new ArrayList(arrayList2);
    }

    public Iterator<x1> iterator() {
        return c().iterator();
    }

    public int size() {
        return this.f22228a.size();
    }
}
