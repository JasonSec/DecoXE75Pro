package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import mp.a;
import org.hamcrest.j;

class d {

    /* renamed from: a  reason: collision with root package name */
    private final List<j<?>> f103368a = new ArrayList();

    d() {
    }

    private j<Throwable> b() {
        return this.f103368a.size() == 1 ? d(this.f103368a.get(0)) : org.hamcrest.d.a(e());
    }

    private j<Throwable> d(j<?> jVar) {
        return jVar;
    }

    private List<j<? super Throwable>> e() {
        return new ArrayList(this.f103368a);
    }

    /* access modifiers changed from: package-private */
    public void a(j<?> jVar) {
        this.f103368a.add(jVar);
    }

    /* access modifiers changed from: package-private */
    public j<Throwable> c() {
        return a.j(b());
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return !this.f103368a.isEmpty();
    }
}
