package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/navigation/NavController;", "a", "navigation-fragment_release"}, k = 2, mv = {1, 6, 0})
public final class f {
    @NotNull
    public static final NavController a(@NotNull Fragment fragment) {
        f0.p(fragment, "<this>");
        return NavHostFragment.f12612f.d(fragment);
    }
}
