package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

class SingleGeneratedAdapterObserver implements u {

    /* renamed from: a  reason: collision with root package name */
    private final o f11940a;

    SingleGeneratedAdapterObserver(o oVar) {
        this.f11940a = oVar;
    }

    public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        this.f11940a.a(xVar, event, false, (e0) null);
        this.f11940a.a(xVar, event, true, (e0) null);
    }
}
