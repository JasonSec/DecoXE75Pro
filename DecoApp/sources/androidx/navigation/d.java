package androidx.navigation;

import androidx.annotation.IdRes;
import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a1\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\f"}, d2 = {"Landroidx/navigation/z;", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/c;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "builder", "a", "", "route", "b", "navigation-runtime_release"}, k = 2, mv = {1, 6, 0})
public final class d {
    @Deprecated(message = "Use routes to build your ActivityDestination instead", replaceWith = @ReplaceWith(expression = "activity(route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void a(@NotNull z zVar, @IdRes int i10, @NotNull l<? super c, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(lVar, "builder");
        c cVar = new c((ActivityNavigator) zVar.n().e(ActivityNavigator.class), i10);
        lVar.invoke(cVar);
        zVar.m(cVar);
    }

    public static final void b(@NotNull z zVar, @NotNull String str, @NotNull l<? super c, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(str, "route");
        f0.p(lVar, "builder");
        c cVar = new c((ActivityNavigator) zVar.n().e(ActivityNavigator.class), str);
        lVar.invoke(cVar);
        zVar.m(cVar);
    }
}
