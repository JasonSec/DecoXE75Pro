package com.tplink.lib.networktoolsbox.common.base;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/r;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "c", "Landroidx/fragment/app/Fragment;", "fragment", "d", "a", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "b", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r f54016a = new r();

    private r() {
    }

    private final boolean c(FragmentManager fragmentManager) {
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
        if (fragmentManager.B0() <= 0) {
            return false;
        }
        fragmentManager.r1();
        return true;
    }

    private final boolean d(Fragment fragment) {
        return fragment != null && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof s) && ((s) fragment).m();
    }

    public final boolean a(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        f0.o(childFragmentManager, "fragment.childFragmentManager");
        return c(childFragmentManager);
    }

    public final boolean b(@NotNull FragmentActivity fragmentActivity) {
        f0.p(fragmentActivity, "fragmentActivity");
        FragmentManager B0 = fragmentActivity.B0();
        f0.o(B0, "fragmentActivity.supportFragmentManager");
        return c(B0);
    }
}
