package androidx.navigation;

import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/d1;", "a", "(Landroidx/navigation/NavOptionsBuilder;)V"}, k = 3, mv = {1, 6, 0})
final class NavController$handleDeepLink$2 extends Lambda implements l<NavOptionsBuilder, d1> {
    final /* synthetic */ NavDestination $node;
    final /* synthetic */ NavController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavController$handleDeepLink$2(NavDestination navDestination, NavController navController) {
        super(1);
        this.$node = navDestination;
        this.this$0 = navController;
    }

    public final void a(@NotNull NavOptionsBuilder navOptionsBuilder) {
        boolean z10;
        f0.p(navOptionsBuilder, "$this$navOptions");
        navOptionsBuilder.a(AnonymousClass1.f12523a);
        NavDestination navDestination = this.$node;
        boolean z11 = false;
        if (navDestination instanceof NavGraph) {
            m<NavDestination> c10 = NavDestination.f12551j.c(navDestination);
            NavController navController = this.this$0;
            Iterator<NavDestination> it2 = c10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                NavDestination next = it2.next();
                NavDestination I = navController.I();
                if (f0.g(next, I != null ? I.H() : null)) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                z11 = true;
            }
        }
        if (z11 && NavController.U) {
            navOptionsBuilder.i(NavGraph.f12568p.a(this.this$0.K()).w(), AnonymousClass2.f12524a);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((NavOptionsBuilder) obj);
        return d1.f92397a;
    }
}
