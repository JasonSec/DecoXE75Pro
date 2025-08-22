package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.util.k;

public class e2 implements k<d2> {

    /* renamed from: a  reason: collision with root package name */
    private List f21877a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Map f21878b = new HashMap();

    public e2(Collection<d2> collection) {
        for (d2 next : collection) {
            a2 m10 = next.m();
            ArrayList arrayList = (ArrayList) this.f21878b.get(m10);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.f21878b.put(m10, arrayList);
            }
            arrayList.add(next);
        }
        this.f21877a = new ArrayList(collection);
    }

    public e2(d2 d2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.f21877a = arrayList;
        arrayList.add(d2Var);
        this.f21878b.put(d2Var.m(), this.f21877a);
    }

    public d2 b(a2 a2Var) {
        Collection<d2> d10 = d(a2Var);
        if (d10.size() == 0) {
            return null;
        }
        return d10.iterator().next();
    }

    public Collection<d2> c() {
        return new ArrayList(this.f21877a);
    }

    public Collection<d2> d(a2 a2Var) {
        if (a2Var.a() == null || a2Var.d() == null) {
            ArrayList arrayList = (ArrayList) this.f21878b.get(a2Var);
            return arrayList == null ? new ArrayList() : new ArrayList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Collection<d2> d10 = d(new a2(a2Var.a(), a2Var.b()));
        if (d10 != null) {
            arrayList2.addAll(d10);
        }
        Collection<d2> d11 = d(new a2(a2Var.d()));
        if (d11 != null) {
            arrayList2.addAll(d11);
        }
        return arrayList2;
    }

    public Iterator<d2> iterator() {
        return c().iterator();
    }

    public int size() {
        return this.f21877a.size();
    }
}
