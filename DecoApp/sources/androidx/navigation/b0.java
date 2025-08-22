package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\n\u001a\u0015\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\n\u001a\u0017\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0015\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0015\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\n\u001a\u0015\u0010\u000f\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\n\u001a\u0015\u0010\u0010\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\n¨\u0006\u0011"}, d2 = {"Landroidx/navigation/NavGraph;", "", "id", "Landroidx/navigation/NavDestination;", "c", "", "route", "d", "", "a", "b", "node", "Lkotlin/d1;", "f", "other", "g", "e", "navigation-common_release"}, k = 2, mv = {1, 6, 0})
public final class b0 {
    public static final boolean a(@NotNull NavGraph navGraph, @IdRes int i10) {
        f0.p(navGraph, "<this>");
        return navGraph.j0(i10) != null;
    }

    public static final boolean b(@NotNull NavGraph navGraph, @NotNull String str) {
        f0.p(navGraph, "<this>");
        f0.p(str, "route");
        return navGraph.l0(str) != null;
    }

    @NotNull
    public static final NavDestination c(@NotNull NavGraph navGraph, @IdRes int i10) {
        f0.p(navGraph, "<this>");
        NavDestination j02 = navGraph.j0(i10);
        if (j02 != null) {
            return j02;
        }
        throw new IllegalArgumentException("No destination for " + i10 + " was found in " + navGraph);
    }

    @NotNull
    public static final NavDestination d(@NotNull NavGraph navGraph, @NotNull String str) {
        f0.p(navGraph, "<this>");
        f0.p(str, "route");
        NavDestination l02 = navGraph.l0(str);
        if (l02 != null) {
            return l02;
        }
        throw new IllegalArgumentException("No destination for " + str + " was found in " + navGraph);
    }

    public static final void e(@NotNull NavGraph navGraph, @NotNull NavDestination navDestination) {
        f0.p(navGraph, "<this>");
        f0.p(navDestination, "node");
        navGraph.t0(navDestination);
    }

    public static final void f(@NotNull NavGraph navGraph, @NotNull NavDestination navDestination) {
        f0.p(navGraph, "<this>");
        f0.p(navDestination, "node");
        navGraph.g0(navDestination);
    }

    public static final void g(@NotNull NavGraph navGraph, @NotNull NavGraph navGraph2) {
        f0.p(navGraph, "<this>");
        f0.p(navGraph2, "other");
        navGraph.f0(navGraph2);
    }
}
