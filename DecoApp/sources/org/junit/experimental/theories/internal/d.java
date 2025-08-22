package org.junit.experimental.theories.internal;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.experimental.theories.a;
import org.junit.experimental.theories.b;

public class d extends b {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f103284a;

    public d(Class<?> cls) {
        this.f103284a = cls;
    }

    public List<PotentialAssignment> a(a aVar) {
        Object[] enumConstants = this.f103284a.getEnumConstants();
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumConstants) {
            arrayList.add(PotentialAssignment.a(obj.toString(), obj));
        }
        return arrayList;
    }
}
