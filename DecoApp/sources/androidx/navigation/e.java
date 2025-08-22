package androidx.navigation;

import androidx.core.app.i;
import androidx.navigation.ActivityNavigator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Landroidx/core/app/i;", "activityOptions", "", "flags", "Landroidx/navigation/ActivityNavigator$c;", "a", "navigation-runtime_release"}, k = 2, mv = {1, 6, 0})
public final class e {
    @NotNull
    public static final ActivityNavigator.c a(@Nullable i iVar, int i10) {
        ActivityNavigator.c.a aVar = new ActivityNavigator.c.a();
        if (iVar != null) {
            aVar.c(iVar);
        }
        aVar.a(i10);
        return aVar.b();
    }

    public static /* synthetic */ ActivityNavigator.c b(i iVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = null;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return a(iVar, i10);
    }
}
