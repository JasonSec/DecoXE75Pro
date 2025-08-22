package org.junit.rules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runners.model.h;

public class g implements l {

    /* renamed from: b  reason: collision with root package name */
    private static final g f103371b = new g(Collections.emptyList());

    /* renamed from: a  reason: collision with root package name */
    private List<l> f103372a;

    private g(List<l> list) {
        this.f103372a = list;
    }

    public static g c() {
        return f103371b;
    }

    public static g d(l lVar) {
        return c().b(lVar);
    }

    public h a(h hVar, Description description) {
        for (l a10 : this.f103372a) {
            hVar = a10.a(hVar, description);
        }
        return hVar;
    }

    public g b(l lVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(lVar);
        arrayList.addAll(this.f103372a);
        return new g(arrayList);
    }
}
