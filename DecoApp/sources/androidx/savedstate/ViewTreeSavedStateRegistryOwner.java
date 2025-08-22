package androidx.savedstate;

import android.view.View;
import androidx.savedstate.a;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/savedstate/e;", "owner", "Lkotlin/d1;", "b", "(Landroid/view/View;Landroidx/savedstate/e;)V", "a", "(Landroid/view/View;)Landroidx/savedstate/e;", "savedstate_release"}, k = 2, mv = {1, 6, 0})
@JvmName(name = "ViewTreeSavedStateRegistryOwner")
public final class ViewTreeSavedStateRegistryOwner {
    @Nullable
    @JvmName(name = "get")
    public static final e a(@NotNull View view) {
        f0.p(view, "<this>");
        return (e) SequencesKt___SequencesKt.F0(SequencesKt___SequencesKt.p1(SequencesKt__SequencesKt.n(view, ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1.f14199a), ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2.f14200a));
    }

    @JvmName(name = "set")
    public static final void b(@NotNull View view, @Nullable e eVar) {
        f0.p(view, "<this>");
        view.setTag(a.C0136a.view_tree_saved_state_registry_owner, eVar);
    }
}
