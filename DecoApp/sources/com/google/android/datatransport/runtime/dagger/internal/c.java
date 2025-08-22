package com.google.android.datatransport.runtime.dagger.internal;

import sl.a;

public final class c<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private a<T> f21137a;

    public static <T> void b(a<T> aVar, a<T> aVar2) {
        k.b(aVar2);
        c cVar = (c) aVar;
        if (cVar.f21137a == null) {
            cVar.f21137a = aVar2;
            return;
        }
        throw new IllegalStateException();
    }

    /* access modifiers changed from: package-private */
    public a<T> a() {
        return (a) k.b(this.f21137a);
    }

    @Deprecated
    public void c(a<T> aVar) {
        b(this, aVar);
    }

    public T get() {
        a<T> aVar = this.f21137a;
        if (aVar != null) {
            return aVar.get();
        }
        throw new IllegalStateException();
    }
}
