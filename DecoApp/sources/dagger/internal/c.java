package dagger.internal;

import sl.a;

public final class c<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private a<T> f80258a;

    public static <T> void b(a<T> aVar, a<T> aVar2) {
        j.b(aVar2);
        c cVar = (c) aVar;
        if (cVar.f80258a == null) {
            cVar.f80258a = aVar2;
            return;
        }
        throw new IllegalStateException();
    }

    /* access modifiers changed from: package-private */
    public a<T> a() {
        return (a) j.b(this.f80258a);
    }

    @Deprecated
    public void c(a<T> aVar) {
        b(this, aVar);
    }

    public T get() {
        a<T> aVar = this.f80258a;
        if (aVar != null) {
            return aVar.get();
        }
        throw new IllegalStateException();
    }
}
