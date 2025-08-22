package androidx.activity;

import android.view.View;
import androidx.activity.t;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/activity/q;", "onBackPressedDispatcherOwner", "Lkotlin/d1;", "b", "(Landroid/view/View;Landroidx/activity/q;)V", "a", "(Landroid/view/View;)Landroidx/activity/q;", "activity_release"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "ViewTreeOnBackPressedDispatcherOwner")
public final class ViewTreeOnBackPressedDispatcherOwner {
    @Nullable
    @JvmName(name = "get")
    public static final q a(@NotNull View view) {
        f0.p(view, "<this>");
        return (q) SequencesKt___SequencesKt.F0(SequencesKt___SequencesKt.p1(SequencesKt__SequencesKt.n(view, ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1.f95a), ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2.f96a));
    }

    @JvmName(name = "set")
    public static final void b(@NotNull View view, @NotNull q qVar) {
        f0.p(view, "<this>");
        f0.p(qVar, "onBackPressedDispatcherOwner");
        view.setTag(t.a.view_tree_on_back_pressed_dispatcher_owner, qVar);
    }
}
