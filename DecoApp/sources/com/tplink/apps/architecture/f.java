package com.tplink.apps.architecture;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/architecture/f;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "b", "a", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "c", "d", "<init>", "()V", "architecture_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f f28098a = new f();

    private f() {
    }

    @JvmStatic
    public static final boolean a(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        f0.o(childFragmentManager, "fragment.childFragmentManager");
        return b(fragment, childFragmentManager);
    }

    @JvmStatic
    private static final boolean b(Fragment fragment, FragmentManager fragmentManager) {
        List<Fragment> I0 = fragmentManager.I0();
        f0.o(I0, "fragmentManager.fragments");
        int size = I0.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                if (d(I0.get(size))) {
                    return true;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        if ((fragment instanceof NavHostFragment) || fragmentManager.B0() <= 0) {
            return false;
        }
        fragmentManager.r1();
        return true;
    }

    @JvmStatic
    public static final boolean c(@NotNull FragmentActivity fragmentActivity) {
        f0.p(fragmentActivity, "fragmentActivity");
        FragmentManager B0 = fragmentActivity.B0();
        f0.o(B0, "fragmentActivity.supportFragmentManager");
        return b((Fragment) null, B0);
    }

    @JvmStatic
    private static final boolean d(Fragment fragment) {
        if (fragment != null && fragment.isVisible() && fragment.getUserVisibleHint()) {
            if (!(fragment instanceof g) || !((g) fragment).m()) {
                if (fragment instanceof NavHostFragment) {
                    FragmentManager childFragmentManager = ((NavHostFragment) fragment).getChildFragmentManager();
                    f0.o(childFragmentManager, "fragment.childFragmentManager");
                    if (b(fragment, childFragmentManager)) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
