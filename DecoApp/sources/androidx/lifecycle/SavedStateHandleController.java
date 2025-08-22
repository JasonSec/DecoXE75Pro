package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.c;

final class SavedStateHandleController implements u {

    /* renamed from: a  reason: collision with root package name */
    private final String f11927a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11928b = false;

    /* renamed from: c  reason: collision with root package name */
    private final m0 f11929c;

    SavedStateHandleController(String str, m0 m0Var) {
        this.f11927a = str;
        this.f11929c = m0Var;
    }

    /* access modifiers changed from: package-private */
    public void b(c cVar, Lifecycle lifecycle) {
        if (!this.f11928b) {
            this.f11928b = true;
            lifecycle.a(this);
            cVar.j(this.f11927a, this.f11929c.o());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* access modifiers changed from: package-private */
    public m0 c() {
        return this.f11929c;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f11928b;
    }

    public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f11928b = false;
            xVar.getLifecycle().c(this);
        }
    }
}
