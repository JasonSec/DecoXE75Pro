package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0016J*\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Landroidx/navigation/c0;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Lkotlin/d1;", "m", "l", "", "entries", "e", "Landroidx/navigation/n0;", "c", "Landroidx/navigation/n0;", "navigatorProvider", "<init>", "(Landroidx/navigation/n0;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@Navigator.Name("navigation")
public class c0 extends Navigator<NavGraph> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final n0 f12601c;

    public c0(@NotNull n0 n0Var) {
        f0.p(n0Var, "navigatorProvider");
        this.f12601c = n0Var;
    }

    private final void m(NavBackStackEntry navBackStackEntry, h0 h0Var, Navigator.a aVar) {
        NavGraph navGraph = (NavGraph) navBackStackEntry.f();
        Bundle d10 = navBackStackEntry.d();
        int r02 = navGraph.r0();
        String s02 = navGraph.s0();
        if ((r02 == 0 && s02 == null) ? false : true) {
            NavDestination m02 = s02 != null ? navGraph.m0(s02, false) : navGraph.k0(r02, false);
            if (m02 != null) {
                this.f12601c.f(m02.G()).e(u.l(b().a(m02, m02.k(d10))), h0Var, aVar);
                return;
            }
            String p02 = navGraph.p0();
            throw new IllegalArgumentException("navigation destination " + p02 + " is not a direct child of this NavGraph");
        }
        throw new IllegalStateException(("no start destination defined via app:startDestination for " + navGraph.t()).toString());
    }

    public void e(@NotNull List<NavBackStackEntry> list, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(list, "entries");
        for (NavBackStackEntry m10 : list) {
            m(m10, h0Var, aVar);
        }
    }

    @NotNull
    /* renamed from: l */
    public NavGraph a() {
        return new NavGraph(this);
    }
}
