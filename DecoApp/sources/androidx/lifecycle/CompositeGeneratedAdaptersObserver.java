package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

class CompositeGeneratedAdaptersObserver implements u {

    /* renamed from: a  reason: collision with root package name */
    private final o[] f11869a;

    CompositeGeneratedAdaptersObserver(o[] oVarArr) {
        this.f11869a = oVarArr;
    }

    public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        e0 e0Var = new e0();
        for (o a10 : this.f11869a) {
            a10.a(xVar, event, false, e0Var);
        }
        for (o a11 : this.f11869a) {
            a11.a(xVar, event, true, e0Var);
        }
    }
}
