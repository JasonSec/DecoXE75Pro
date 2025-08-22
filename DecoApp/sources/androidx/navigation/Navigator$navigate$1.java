package androidx.navigation;

import androidx.navigation.Navigator;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/navigation/NavDestination;", "D", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "a", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/navigation/NavBackStackEntry;"}, k = 3, mv = {1, 6, 0})
final class Navigator$navigate$1 extends Lambda implements l<NavBackStackEntry, NavBackStackEntry> {
    final /* synthetic */ h0 $navOptions;
    final /* synthetic */ Navigator.a $navigatorExtras;
    final /* synthetic */ Navigator<D> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Navigator$navigate$1(Navigator<D> navigator, h0 h0Var, Navigator.a aVar) {
        super(1);
        this.this$0 = navigator;
        this.$navOptions = h0Var;
        this.$navigatorExtras = aVar;
    }

    @Nullable
    /* renamed from: a */
    public final NavBackStackEntry invoke(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        NavDestination f10 = navBackStackEntry.f();
        if (!(f10 instanceof NavDestination)) {
            f10 = null;
        }
        if (f10 == null) {
            return null;
        }
        NavDestination d10 = this.this$0.d(f10, navBackStackEntry.d(), this.$navOptions, this.$navigatorExtras);
        if (d10 == null) {
            return null;
        }
        return f0.g(d10, f10) ? navBackStackEntry : this.this$0.b().a(d10, d10.k(navBackStackEntry.d()));
    }
}
