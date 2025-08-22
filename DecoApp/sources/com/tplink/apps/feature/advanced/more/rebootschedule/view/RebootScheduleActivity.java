package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.os.Bundle;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.d;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import dagger.hilt.android.AndroidEntryPoint;
import k7.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0006\u0010\b\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/view/RebootScheduleActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk7/f;", "Landroid/os/Bundle;", "savedInstanceState", "l2", "Lkotlin/d1;", "e2", "m2", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class RebootScheduleActivity extends Hilt_RebootScheduleActivity<f> {
    /* access modifiers changed from: private */
    public static final void n2(RebootScheduleActivity rebootScheduleActivity, NavController navController, NavDestination navDestination, Bundle bundle) {
        f0.p(rebootScheduleActivity, "this$0");
        f0.p(navController, "<anonymous parameter 0>");
        f0.p(navDestination, "<anonymous parameter 1>");
        ActionBar W0 = rebootScheduleActivity.W0();
        if (W0 != null) {
            W0.k0(c.f.mp_svg_nav_arrow_start);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: l2 */
    public f t1(@Nullable Bundle bundle) {
        f c10 = f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public final void m2() {
        Fragment r02 = B0().r0(c.C0293c.nav_host_fragment);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController g02 = ((NavHostFragment) r02).g0();
        d a10 = new d.a(new int[0]).a();
        if (W0() != null) {
            androidx.navigation.ui.c.b(this, g02, a10);
        }
        g02.q(new a(this));
    }
}
