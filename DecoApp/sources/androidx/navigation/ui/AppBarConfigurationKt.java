package androidx.navigation.ui;

import android.view.Menu;
import androidx.customview.widget.c;
import androidx.navigation.NavGraph;
import androidx.navigation.ui.d;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.f0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\u001a0\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\n\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u001a0\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\n\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u001a6\u0010\u000f\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\n\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0010"}, d2 = {"Landroidx/navigation/NavGraph;", "navGraph", "Landroidx/customview/widget/c;", "drawerLayout", "Lkotlin/Function0;", "", "fallbackOnNavigateUpListener", "Landroidx/navigation/ui/d;", "b", "Landroid/view/Menu;", "topLevelMenu", "a", "", "", "topLevelDestinationIds", "c", "navigation-ui_release"}, k = 2, mv = {1, 6, 0})
public final class AppBarConfigurationKt {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class a implements d.b, a0 {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ gm.a f12746a;

        public a(gm.a aVar) {
            this.f12746a = aVar;
        }

        @NotNull
        public final k<?> a() {
            return this.f12746a;
        }

        public final /* synthetic */ boolean b() {
            return ((Boolean) this.f12746a.invoke()).booleanValue();
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof d.b) || !(obj instanceof a0)) {
                return false;
            }
            return f0.g(a(), ((a0) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    @NotNull
    public static final d a(@NotNull Menu menu, @Nullable c cVar, @NotNull gm.a<Boolean> aVar) {
        f0.p(menu, "topLevelMenu");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a(menu).d(cVar).c(new a(aVar)).a();
    }

    @NotNull
    public static final d b(@NotNull NavGraph navGraph, @Nullable c cVar, @NotNull gm.a<Boolean> aVar) {
        f0.p(navGraph, "navGraph");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a(navGraph).d(cVar).c(new a(aVar)).a();
    }

    @NotNull
    public static final d c(@NotNull Set<Integer> set, @Nullable c cVar, @NotNull gm.a<Boolean> aVar) {
        f0.p(set, "topLevelDestinationIds");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a(set).d(cVar).c(new a(aVar)).a();
    }

    public static /* synthetic */ d d(Menu menu, c cVar, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar = AppBarConfigurationKt$AppBarConfiguration$2.INSTANCE;
        }
        f0.p(menu, "topLevelMenu");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a(menu).d(cVar).c(new a(aVar)).a();
    }

    public static /* synthetic */ d e(NavGraph navGraph, c cVar, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar = AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
        }
        f0.p(navGraph, "navGraph");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a(navGraph).d(cVar).c(new a(aVar)).a();
    }

    public static /* synthetic */ d f(Set set, c cVar, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar = AppBarConfigurationKt$AppBarConfiguration$3.INSTANCE;
        }
        f0.p(set, "topLevelDestinationIds");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new d.a((Set<Integer>) set).d(cVar).c(new a(aVar)).a();
    }
}
