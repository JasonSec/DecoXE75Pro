package androidx.navigation.ui;

import androidx.customview.widget.c;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfigurationKt;
import androidx.navigation.ui.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Landroidx/navigation/NavController;", "Landroidx/customview/widget/c;", "drawerLayout", "", "a", "Landroidx/navigation/ui/d;", "appBarConfiguration", "b", "navigation-ui_release"}, k = 2, mv = {1, 6, 0})
public final class i {
    public static final boolean a(@NotNull NavController navController, @Nullable c cVar) {
        f0.p(navController, "<this>");
        return p.k(navController, new d.a(navController.K()).d(cVar).c(new AppBarConfigurationKt.a(AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE)).a());
    }

    public static final boolean b(@NotNull NavController navController, @NotNull d dVar) {
        f0.p(navController, "<this>");
        f0.p(dVar, "appBarConfiguration");
        return p.k(navController, dVar);
    }
}
