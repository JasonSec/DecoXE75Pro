package androidx.navigation;

import fm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\u0006\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007\u001a4\u0010\n\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\n¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\n\u001a\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\n¨\u0006\u0010"}, d2 = {"Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "T", "Landroidx/navigation/n0;", "", "name", "a", "(Landroidx/navigation/n0;Ljava/lang/String;)Landroidx/navigation/Navigator;", "Lkotlin/reflect/d;", "clazz", "b", "(Landroidx/navigation/n0;Lkotlin/reflect/d;)Landroidx/navigation/Navigator;", "navigator", "d", "Lkotlin/d1;", "c", "navigation-common_release"}, k = 2, mv = {1, 6, 0})
public final class o0 {
    @NotNull
    public static final <T extends Navigator<? extends NavDestination>> T a(@NotNull n0 n0Var, @NotNull String str) {
        f0.p(n0Var, "<this>");
        f0.p(str, "name");
        return n0Var.f(str);
    }

    @NotNull
    public static final <T extends Navigator<? extends NavDestination>> T b(@NotNull n0 n0Var, @NotNull d<T> dVar) {
        f0.p(n0Var, "<this>");
        f0.p(dVar, "clazz");
        return n0Var.e(a.e(dVar));
    }

    public static final void c(@NotNull n0 n0Var, @NotNull Navigator<? extends NavDestination> navigator) {
        f0.p(n0Var, "<this>");
        f0.p(navigator, "navigator");
        n0Var.b(navigator);
    }

    @Nullable
    public static final Navigator<? extends NavDestination> d(@NotNull n0 n0Var, @NotNull String str, @NotNull Navigator<? extends NavDestination> navigator) {
        f0.p(n0Var, "<this>");
        f0.p(str, "name");
        f0.p(navigator, "navigator");
        return n0Var.c(str, navigator);
    }
}
