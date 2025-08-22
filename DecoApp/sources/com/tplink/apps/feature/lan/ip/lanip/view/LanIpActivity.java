package com.tplink.apps.feature.lan.ip.lanip.view;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.d;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.design.topbar.TPMaterialToolBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanIpActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ls7/b;", "Landroid/os/Bundle;", "savedInstanceState", "l2", "Lkotlin/d1;", "e2", "onCreate", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "S", "Lkotlin/p;", "m2", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class LanIpActivity extends Hilt_LanIpActivity<b> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(LanIpViewModel.class), new LanIpActivity$special$$inlined$viewModels$default$2(this), new LanIpActivity$special$$inlined$viewModels$default$1(this), new LanIpActivity$special$$inlined$viewModels$default$3((a) null, this));

    private final LanIpViewModel m2() {
        return (LanIpViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n2(LanIpActivity lanIpActivity, NavController navController, NavDestination navDestination, Bundle bundle) {
        f0.p(lanIpActivity, "this$0");
        f0.p(navController, "<anonymous parameter 0>");
        f0.p(navDestination, "<anonymous parameter 1>");
        ActionBar W0 = lanIpActivity.W0();
        if (W0 != null) {
            W0.k0(c.f.mp_svg_nav_arrow_start);
        }
    }

    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        if (!(motionEvent != null && motionEvent.getAction() == 0)) {
            return getWindow().superDispatchTouchEvent(motionEvent) || onTouchEvent(motionEvent);
        }
        View currentFocus = getCurrentFocus();
        Object systemService = getSystemService("input_method");
        f0.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: l2 */
    public b t1(@Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Fragment r02 = B0().r0(c.b.lan_ip_container);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController g02 = ((NavHostFragment) r02).g0();
        int i10 = 0;
        d a10 = new d.a(new int[0]).a();
        if (W0() != null) {
            androidx.navigation.ui.c.b(this, g02, a10);
        }
        g02.q(new j(this));
        TPMaterialToolBar tPMaterialToolBar = ((b) J1()).f34814c.f22378b;
        if (!m2().g0()) {
            i10 = 8;
        }
        tPMaterialToolBar.setVisibility(i10);
    }
}
