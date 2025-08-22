package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.g0;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ls7/a;", "Lkotlin/d1;", "p2", "Landroid/os/Bundle;", "savedInstanceState", "n2", "e2", "Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel;", "S", "Lkotlin/p;", "o2", "()Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class DHCPServerActivity extends Hilt_DHCPServerActivity<a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(DHCPServerViewModel.class), new DHCPServerActivity$special$$inlined$viewModels$default$2(this), new DHCPServerActivity$special$$inlined$viewModels$default$1(this), new DHCPServerActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    /* access modifiers changed from: private */
    public final DHCPServerViewModel o2() {
        return (DHCPServerViewModel) this.S.getValue();
    }

    private final void p2() {
        g0 M;
        Fragment r02 = B0().r0(c.b.fragment_page);
        NavHostFragment navHostFragment = r02 instanceof NavHostFragment ? (NavHostFragment) r02 : null;
        NavController g02 = navHostFragment != null ? navHostFragment.g0() : null;
        NavGraph b10 = (g02 == null || (M = g02.M()) == null) ? null : M.b(c.d.mp_wl_nav_dhcp_server);
        if (b10 != null) {
            b10.u0(c.b.serverConfigFragment);
            g02.N0(b10, (Bundle) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        p2();
        o2().t();
        o2().y().j(this, new c(new DHCPServerActivity$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: n2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
