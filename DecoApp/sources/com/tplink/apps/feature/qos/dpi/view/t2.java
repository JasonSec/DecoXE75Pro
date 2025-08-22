package com.tplink.apps.feature.qos.dpi.view;

import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/t2;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroid/view/MotionEvent;", "ev", "", "a", "Landroidx/fragment/app/Fragment;", "fragment", "b", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class t2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t2 f38662a = new t2();

    private t2() {
    }

    @JvmStatic
    public static final boolean a(@NotNull FragmentManager fragmentManager, @Nullable MotionEvent motionEvent) {
        f0.p(fragmentManager, "fragmentManager");
        List<Fragment> I0 = fragmentManager.I0();
        f0.o(I0, "fragmentManager.fragments");
        int size = I0.size() - 1;
        if (size < 0) {
            return false;
        }
        while (true) {
            int i10 = size - 1;
            if (b(I0.get(size), motionEvent)) {
                return true;
            }
            if (i10 < 0) {
                return false;
            }
            size = i10;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        if (a(r0, r3) == false) goto L_0x0024;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean b(androidx.fragment.app.Fragment r2, android.view.MotionEvent r3) {
        /*
            if (r2 == 0) goto L_0x0032
            boolean r0 = r2.isVisible()
            if (r0 == 0) goto L_0x0032
            boolean r0 = r2.getUserVisibleHint()
            if (r0 == 0) goto L_0x0032
            boolean r0 = r2 instanceof androidx.navigation.fragment.NavHostFragment
            if (r0 == 0) goto L_0x0024
            r0 = r2
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            androidx.fragment.app.FragmentManager r0 = r0.getChildFragmentManager()
            java.lang.String r1 = "fragment.childFragmentManager"
            kotlin.jvm.internal.f0.o(r0, r1)
            boolean r0 = a(r0, r3)
            if (r0 != 0) goto L_0x0030
        L_0x0024:
            boolean r0 = r2 instanceof com.tplink.apps.feature.qos.dpi.view.u2
            if (r0 == 0) goto L_0x0032
            com.tplink.apps.feature.qos.dpi.view.u2 r2 = (com.tplink.apps.feature.qos.dpi.view.u2) r2
            boolean r2 = r2.c0(r3)
            if (r2 == 0) goto L_0x0032
        L_0x0030:
            r2 = 1
            goto L_0x0033
        L_0x0032:
            r2 = 0
        L_0x0033:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.t2.b(androidx.fragment.app.Fragment, android.view.MotionEvent):boolean");
    }
}
