package l8;

import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "currentDestination", "targetDestination", "Landroid/os/Bundle;", "bundle", "Lkotlin/d1;", "a", "dpi_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final void a(@NotNull Fragment fragment, @IdRes int i10, @IdRes int i11, @Nullable Bundle bundle) {
        f0.p(fragment, "<this>");
        boolean z10 = true;
        if (bundle == null) {
            NavDestination I = f.a(fragment).I();
            if (I == null || I.w() != i10) {
                z10 = false;
            }
            if (z10) {
                f.a(fragment).V(i11);
                return;
            }
            return;
        }
        NavDestination I2 = f.a(fragment).I();
        if (I2 == null || I2.w() != i10) {
            z10 = false;
        }
        if (z10) {
            f.a(fragment).W(i11, bundle);
        }
    }

    public static /* synthetic */ void b(Fragment fragment, int i10, int i11, Bundle bundle, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            bundle = null;
        }
        a(fragment, i10, i11, bundle);
    }
}
