package androidx.navigation.fragment;

import android.view.View;
import androidx.navigation.fragment.g;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Lkotlin/Pair;", "Landroid/view/View;", "", "sharedElements", "Landroidx/navigation/fragment/g$c;", "a", "([Lkotlin/Pair;)Landroidx/navigation/fragment/g$c;", "navigation-fragment_release"}, k = 2, mv = {1, 6, 0})
public final class j {
    @NotNull
    public static final g.c a(@NotNull Pair<? extends View, String>... pairArr) {
        f0.p(pairArr, "sharedElements");
        g.c.a aVar = new g.c.a();
        for (Pair<? extends View, String> pair : pairArr) {
            aVar.a((View) pair.component1(), pair.component2());
        }
        return aVar.c();
    }
}
