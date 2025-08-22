package org.bouncycastle.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class e<T> implements s<T>, k<T> {

    /* renamed from: a  reason: collision with root package name */
    private Collection<T> f102387a;

    public e(Collection<T> collection) {
        this.f102387a = new ArrayList(collection);
    }

    public Collection<T> b(q<T> qVar) {
        if (qVar == null) {
            return new ArrayList(this.f102387a);
        }
        ArrayList arrayList = new ArrayList();
        for (T next : this.f102387a) {
            if (qVar.h8(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public Iterator<T> iterator() {
        return b((q) null).iterator();
    }
}
