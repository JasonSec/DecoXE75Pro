package androidx.navigation;

import androidx.annotation.IdRes;
import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\bø\u0001\u0000\u001a=\u0010\r\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\bø\u0001\u0000\u001a=\u0010\u000e\u001a\u00020\u0006*\u00020\u00052\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\bø\u0001\u0000\u001a9\u0010\u000f\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0010"}, d2 = {"Landroidx/navigation/n0;", "", "id", "startDestination", "Lkotlin/Function1;", "Landroidx/navigation/z;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/NavGraph;", "a", "", "route", "b", "c", "d", "navigation-common_release"}, k = 2, mv = {1, 6, 0})
public final class a0 {
    @NotNull
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    public static final NavGraph a(@NotNull n0 n0Var, @IdRes int i10, @IdRes int i11, @NotNull l<? super z, d1> lVar) {
        f0.p(n0Var, "<this>");
        f0.p(lVar, "builder");
        z zVar = new z(n0Var, i10, i11);
        lVar.invoke(zVar);
        return zVar.c();
    }

    @NotNull
    public static final NavGraph b(@NotNull n0 n0Var, @NotNull String str, @Nullable String str2, @NotNull l<? super z, d1> lVar) {
        f0.p(n0Var, "<this>");
        f0.p(str, "startDestination");
        f0.p(lVar, "builder");
        z zVar = new z(n0Var, str, str2);
        lVar.invoke(zVar);
        return zVar.c();
    }

    @Deprecated(message = "Use routes to build your nested NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void c(@NotNull z zVar, @IdRes int i10, @IdRes int i11, @NotNull l<? super z, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(lVar, "builder");
        z zVar2 = new z(zVar.n(), i10, i11);
        lVar.invoke(zVar2);
        zVar.m(zVar2);
    }

    public static final void d(@NotNull z zVar, @NotNull String str, @NotNull String str2, @NotNull l<? super z, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(str, "startDestination");
        f0.p(str2, "route");
        f0.p(lVar, "builder");
        z zVar2 = new z(zVar.n(), str, str2);
        lVar.invoke(zVar2);
        zVar.m(zVar2);
    }

    public static /* synthetic */ NavGraph e(n0 n0Var, int i10, int i11, l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        f0.p(n0Var, "<this>");
        f0.p(lVar, "builder");
        z zVar = new z(n0Var, i10, i11);
        lVar.invoke(zVar);
        return zVar.c();
    }

    public static /* synthetic */ NavGraph f(n0 n0Var, String str, String str2, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        f0.p(n0Var, "<this>");
        f0.p(str, "startDestination");
        f0.p(lVar, "builder");
        z zVar = new z(n0Var, str, str2);
        lVar.invoke(zVar);
        return zVar.c();
    }
}
