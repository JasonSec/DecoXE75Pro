package androidx.navigation;

import gm.l;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "entry", "Lkotlin/d1;", "a", "(Landroidx/navigation/NavBackStackEntry;)V"}, k = 3, mv = {1, 6, 0})
final class NavController$popBackStackInternal$2 extends Lambda implements l<NavBackStackEntry, d1> {
    final /* synthetic */ Ref.BooleanRef $popped;
    final /* synthetic */ Ref.BooleanRef $receivedPop;
    final /* synthetic */ boolean $saveState;
    final /* synthetic */ i<NavBackStackEntryState> $savedState;
    final /* synthetic */ NavController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavController$popBackStackInternal$2(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, NavController navController, boolean z10, i<NavBackStackEntryState> iVar) {
        super(1);
        this.$receivedPop = booleanRef;
        this.$popped = booleanRef2;
        this.this$0 = navController;
        this.$saveState = z10;
        this.$savedState = iVar;
    }

    public final void a(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "entry");
        this.$receivedPop.element = true;
        this.$popped.element = true;
        this.this$0.D0(navBackStackEntry, this.$saveState, this.$savedState);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((NavBackStackEntry) obj);
        return d1.f92397a;
    }
}
