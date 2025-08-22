package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.c;
import androidx.savedstate.e;

class LegacySavedStateHandleController {

    /* renamed from: a  reason: collision with root package name */
    static final String f11881a = "androidx.lifecycle.savedstate.vm.tag";

    static final class a implements c.a {
        a() {
        }

        public void a(@NonNull e eVar) {
            if (eVar instanceof a1) {
                z0 viewModelStore = ((a1) eVar).getViewModelStore();
                c savedStateRegistry = eVar.getSavedStateRegistry();
                for (String b10 : viewModelStore.c()) {
                    LegacySavedStateHandleController.a(viewModelStore.b(b10), savedStateRegistry, eVar.getLifecycle());
                }
                if (!viewModelStore.c().isEmpty()) {
                    savedStateRegistry.k(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
        }
    }

    private LegacySavedStateHandleController() {
    }

    static void a(u0 u0Var, c cVar, Lifecycle lifecycle) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) u0Var.getTag(f11881a);
        if (savedStateHandleController != null && !savedStateHandleController.d()) {
            savedStateHandleController.b(cVar, lifecycle);
            c(cVar, lifecycle);
        }
    }

    static SavedStateHandleController b(c cVar, Lifecycle lifecycle, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, m0.g(cVar.b(str), bundle));
        savedStateHandleController.b(cVar, lifecycle);
        c(cVar, lifecycle);
        return savedStateHandleController;
    }

    private static void c(final c cVar, final Lifecycle lifecycle) {
        Lifecycle.State b10 = lifecycle.b();
        if (b10 == Lifecycle.State.INITIALIZED || b10.isAtLeast(Lifecycle.State.STARTED)) {
            cVar.k(a.class);
        } else {
            lifecycle.a(new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        Lifecycle.this.c(this);
                        cVar.k(a.class);
                    }
                }
            });
        }
    }
}
