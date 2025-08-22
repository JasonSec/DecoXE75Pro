package androidx.navigation;

import android.content.Context;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¨\u0006\u0013"}, d2 = {"Landroidx/navigation/e0;", "Landroidx/navigation/NavController;", "Landroidx/lifecycle/x;", "owner", "Lkotlin/d1;", "P0", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "R0", "", "enabled", "x", "Landroidx/lifecycle/z0;", "viewModelStore", "S0", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public class e0 extends NavController {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e0(@NotNull Context context) {
        super(context);
        f0.p(context, "context");
    }

    public final void P0(@NotNull x xVar) {
        f0.p(xVar, "owner");
        super.P0(xVar);
    }

    public final void R0(@NotNull OnBackPressedDispatcher onBackPressedDispatcher) {
        f0.p(onBackPressedDispatcher, "dispatcher");
        super.R0(onBackPressedDispatcher);
    }

    public final void S0(@NotNull z0 z0Var) {
        f0.p(z0Var, "viewModelStore");
        super.S0(z0Var);
    }

    public final void x(boolean z10) {
        super.x(z10);
    }
}
