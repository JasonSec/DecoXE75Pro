package com.tplink.lib.networktoolsbox.ui.permission.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.y;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.permission.viewModel.PermissionViewModel;
import gm.l;
import ic.b2;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J(\u0010\u000b\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/b2;", "Lkotlin/d1;", "T0", "V0", "R0", "Z0", "Lkotlin/Function0;", "successBlock", "errorBlock", "U0", "P0", "S0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "O0", "G0", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "f", "Lkotlin/p;", "Q0", "()Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "mViewModel", "<init>", "()V", "g", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferPermissionFragment extends BaseFragment<b2> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f54464g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static c f54465h;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54466f = r.a(new WifiInterferPermissionFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WifiInterferPermissionFragment a() {
            return new WifiInterferPermissionFragment();
        }
    }

    public static final /* synthetic */ b2 M0(WifiInterferPermissionFragment wifiInterferPermissionFragment) {
        return (b2) wifiInterferPermissionFragment.u0();
    }

    /* access modifiers changed from: private */
    public final void P0() {
        FragmentActivity fragmentActivity;
        int from = Q0().getFrom();
        if (from == 0) {
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.WifiInterfer.PAGER_MAIN).navigation();
            fragmentActivity = getActivity();
            if (fragmentActivity == null) {
                return;
            }
        } else if (from == 1) {
            com.alibaba.android.arouter.launcher.a.j().d("/wifi/Main").navigation(requireActivity());
            fragmentActivity = getActivity();
            if (fragmentActivity == null) {
                return;
            }
        } else {
            return;
        }
        fragmentActivity.finish();
    }

    /* access modifiers changed from: private */
    public final PermissionViewModel Q0() {
        return (PermissionViewModel) this.f54466f.getValue();
    }

    private final void R0() {
        int i10 = 0;
        int intExtra = requireActivity().getIntent().getIntExtra("from", 0);
        Q0().setFrom(intExtra);
        Q0().showTips(intExtra);
        b2 b2Var = (b2) u0();
        b2Var.f66277i.setText(Q0().getTitle());
        b2Var.f66275g.setText(Q0().getContent());
        b2Var.f66272d.setText(Q0().getNoWifiContent());
        TPUnderlineButton tPUnderlineButton = b2Var.f66271c;
        if (!Q0().getShowContinueWithoutPermission()) {
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        td.a.f(Q0().getTitle());
    }

    private final void S0() {
        if (getActivity() instanceof AppCompatActivity) {
            setHasOptionsMenu(true);
            F0(((b2) u0()).f66279k);
            FragmentActivity activity = getActivity();
            ActionBar actionBar = null;
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                actionBar = appCompatActivity.W0();
            }
            if (actionBar != null) {
                actionBar.A0("");
            }
        }
    }

    private final void T0() {
        S0();
        y.a(this).d(new WifiInterferPermissionFragment$initView$1(this, (kotlin.coroutines.c<? super WifiInterferPermissionFragment$initView$1>) null));
        V0();
    }

    private final void U0(gm.a<d1> aVar, gm.a<d1> aVar2) {
        ExtensionKt.i(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new WifiInterferPermissionFragment$requestLocationPermission$1(aVar)).c(new WifiInterferPermissionFragment$requestLocationPermission$2(this, shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"), aVar2));
    }

    private final void V0() {
        ((b2) u0()).f66274f.setOnClickListener(new c(this));
        ((b2) u0()).f66271c.setOnClickListener(new d(this));
        ((b2) u0()).f66278j.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void W0(WifiInterferPermissionFragment wifiInterferPermissionFragment, View view) {
        if (f54465h == null) {
            f54465h = new c();
        }
        if (!f54465h.b(d.b("com/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment", "setOnClick$lambda$0", new Object[]{view}))) {
            f0.p(wifiInterferPermissionFragment, "this$0");
            if (wifiInterferPermissionFragment.Q0().isLocationEnable(wifiInterferPermissionFragment.getContext())) {
                wifiInterferPermissionFragment.U0(new WifiInterferPermissionFragment$setOnClick$1$1(wifiInterferPermissionFragment), WifiInterferPermissionFragment$setOnClick$1$2.f54467a);
            } else {
                wifiInterferPermissionFragment.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 0);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(WifiInterferPermissionFragment wifiInterferPermissionFragment, View view) {
        if (f54465h == null) {
            f54465h = new c();
        }
        if (!f54465h.b(d.b("com/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment", "setOnClick$lambda$1", new Object[]{view}))) {
            f0.p(wifiInterferPermissionFragment, "this$0");
            wifiInterferPermissionFragment.P0();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(WifiInterferPermissionFragment wifiInterferPermissionFragment, View view) {
        if (f54465h == null) {
            f54465h = new c();
        }
        if (!f54465h.b(d.b("com/tplink/lib/networktoolsbox/ui/permission/view/WifiInterferPermissionFragment", "setOnClick$lambda$2", new Object[]{view}))) {
            f0.p(wifiInterferPermissionFragment, "this$0");
            ExtensionKt.L(wifiInterferPermissionFragment, c.i.locationPermission_to_locationWhy);
        }
    }

    private final void Z0() {
        Q0().getIsWifiAvailable().j(this, new b(new WifiInterferPermissionFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        T0();
        R0();
        Z0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: O0 */
    public b2 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        b2 c10 = b2.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return true;
    }
}
