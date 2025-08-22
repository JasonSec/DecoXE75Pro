package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDestinationDsl;
import androidx.navigation.fragment.g;
import androidx.navigation.x;
import fm.a;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\r\u0010\u000eB)\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\r\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Landroidx/navigation/fragment/h;", "Landroidx/navigation/x;", "Landroidx/navigation/fragment/g$b;", "k", "Lkotlin/reflect/d;", "Landroidx/fragment/app/Fragment;", "h", "Lkotlin/reflect/d;", "fragmentClass", "Landroidx/navigation/fragment/g;", "navigator", "", "id", "<init>", "(Landroidx/navigation/fragment/g;ILkotlin/reflect/d;)V", "", "route", "(Landroidx/navigation/fragment/g;Ljava/lang/String;Lkotlin/reflect/d;)V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public final class h extends x<g.b> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private d<? extends Fragment> f12642h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your FragmentNavigatorDestination instead", replaceWith = @ReplaceWith(expression = "FragmentNavigatorDestinationBuilder(navigator, route = id.toString(), fragmentClass) ", imports = {}))
    public h(@NotNull g gVar, @IdRes int i10, @NotNull d<? extends Fragment> dVar) {
        super(gVar, i10);
        f0.p(gVar, "navigator");
        f0.p(dVar, "fragmentClass");
        this.f12642h = dVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull g gVar, @NotNull String str, @NotNull d<? extends Fragment> dVar) {
        super(gVar, str);
        f0.p(gVar, "navigator");
        f0.p(str, "route");
        f0.p(dVar, "fragmentClass");
        this.f12642h = dVar;
    }

    @NotNull
    /* renamed from: k */
    public g.b c() {
        g.b bVar = (g.b) super.c();
        String name = a.e(this.f12642h).getName();
        f0.o(name, "fragmentClass.java.name");
        bVar.g0(name);
        return bVar;
    }
}
