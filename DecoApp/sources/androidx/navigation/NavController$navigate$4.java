package androidx.navigation;

import android.os.Bundle;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "it", "Lkotlin/d1;", "a", "(Landroidx/navigation/NavBackStackEntry;)V"}, k = 3, mv = {1, 6, 0})
final class NavController$navigate$4 extends Lambda implements l<NavBackStackEntry, d1> {
    final /* synthetic */ Bundle $finalArgs;
    final /* synthetic */ Ref.BooleanRef $navigated;
    final /* synthetic */ NavDestination $node;
    final /* synthetic */ NavController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavController$navigate$4(Ref.BooleanRef booleanRef, NavController navController, NavDestination navDestination, Bundle bundle) {
        super(1);
        this.$navigated = booleanRef;
        this.this$0 = navController;
        this.$node = navDestination;
        this.$finalArgs = bundle;
    }

    public final void a(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "it");
        this.$navigated.element = true;
        NavController.p(this.this$0, this.$node, this.$finalArgs, navBackStackEntry, (List) null, 8, (Object) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((NavBackStackEntry) obj);
        return d1.f92397a;
    }
}
