package androidx.navigation;

import android.app.Activity;
import androidx.annotation.IdRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Landroid/app/Activity;", "", "viewId", "Landroidx/navigation/NavController;", "a", "navigation-runtime_release"}, k = 2, mv = {1, 6, 0})
public final class b {
    @NotNull
    public static final NavController a(@NotNull Activity activity, @IdRes int i10) {
        f0.p(activity, "<this>");
        return Navigation.j(activity, i10);
    }
}
