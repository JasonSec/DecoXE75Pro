package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;

@Deprecated
class ReflectiveGenericLifecycleObserver implements u {

    /* renamed from: a  reason: collision with root package name */
    private final Object f11917a;

    /* renamed from: b  reason: collision with root package name */
    private final e.a f11918b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f11917a = obj;
        this.f11918b = e.f11965c.c(obj.getClass());
    }

    public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        this.f11918b.a(xVar, event, this.f11917a);
    }
}
