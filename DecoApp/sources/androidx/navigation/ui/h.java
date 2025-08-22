package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Landroid/view/MenuItem;", "Landroidx/navigation/NavController;", "navController", "", "a", "navigation-ui_release"}, k = 2, mv = {1, 6, 0})
public final class h {
    public static final boolean a(@NotNull MenuItem menuItem, @NotNull NavController navController) {
        f0.p(menuItem, "<this>");
        f0.p(navController, "navController");
        return p.l(menuItem, navController);
    }
}
