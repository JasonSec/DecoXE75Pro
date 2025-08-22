package androidx.navigation.fragment;

import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.navigation.l;
import androidx.navigation.m;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\b¨\u0006\u0005"}, d2 = {"Landroidx/navigation/l;", "Args", "Landroidx/fragment/app/Fragment;", "Landroidx/navigation/m;", "a", "navigation-fragment_release"}, k = 2, mv = {1, 6, 0})
public final class FragmentNavArgsLazyKt {
    @MainThread
    public static final /* synthetic */ <Args extends l> m<Args> a(Fragment fragment) {
        f0.p(fragment, "<this>");
        f0.y(4, "Args");
        return new m<>(n0.d(l.class), new FragmentNavArgsLazyKt$navArgs$1(fragment));
    }
}
