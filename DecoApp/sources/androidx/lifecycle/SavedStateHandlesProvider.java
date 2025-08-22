package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/SavedStateHandlesProvider;", "Landroidx/savedstate/c$c;", "Landroid/os/Bundle;", "a", "Lkotlin/d1;", "d", "", "key", "b", "Landroidx/savedstate/c;", "Landroidx/savedstate/c;", "savedStateRegistry", "", "Z", "restored", "c", "Landroid/os/Bundle;", "restoredState", "Landroidx/lifecycle/n0;", "Lkotlin/p;", "()Landroidx/lifecycle/n0;", "viewModel", "Landroidx/lifecycle/a1;", "viewModelStoreOwner", "<init>", "(Landroidx/savedstate/c;Landroidx/lifecycle/a1;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
public final class SavedStateHandlesProvider implements c.C0137c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f11936a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11937b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Bundle f11938c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f11939d;

    public SavedStateHandlesProvider(@NotNull c cVar, @NotNull a1 a1Var) {
        f0.p(cVar, "savedStateRegistry");
        f0.p(a1Var, "viewModelStoreOwner");
        this.f11936a = cVar;
        this.f11939d = r.a(new SavedStateHandlesProvider$viewModel$2(a1Var));
    }

    private final n0 c() {
        return (n0) this.f11939d.getValue();
    }

    @NotNull
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f11938c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry next : c().b().entrySet()) {
            String str = (String) next.getKey();
            Bundle a10 = ((m0) next.getValue()).o().a();
            if (!f0.g(a10, Bundle.EMPTY)) {
                bundle.putBundle(str, a10);
            }
        }
        this.f11937b = false;
        return bundle;
    }

    @Nullable
    public final Bundle b(@NotNull String str) {
        f0.p(str, "key");
        d();
        Bundle bundle = this.f11938c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f11938c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f11938c;
        boolean z10 = false;
        if (bundle4 != null && bundle4.isEmpty()) {
            z10 = true;
        }
        if (z10) {
            this.f11938c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (!this.f11937b) {
            this.f11938c = this.f11936a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            this.f11937b = true;
            c();
        }
    }
}
