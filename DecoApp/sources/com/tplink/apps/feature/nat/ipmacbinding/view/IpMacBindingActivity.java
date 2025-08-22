package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.d;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u001b\u0010\u000f\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/d;", "Lkotlin/d1;", "m2", "n2", "Landroid/os/Bundle;", "savedInstanceState", "k2", "e2", "Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "S", "Lkotlin/p;", "l2", "()Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "viewModel", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IpMacBindingActivity extends Hilt_IpMacBindingActivity<d> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(IpMacBindingViewModel.class), new IpMacBindingActivity$special$$inlined$viewModels$default$2(this), new IpMacBindingActivity$special$$inlined$viewModels$default$1(this), new IpMacBindingActivity$special$$inlined$viewModels$default$3((a) null, this));

    private final IpMacBindingViewModel l2() {
        return (IpMacBindingViewModel) this.S.getValue();
    }

    private final void m2() {
        Fragment r02 = B0().r0(c.b.ip_mac_binding_fcv);
        f0.n(r02, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController g02 = ((NavHostFragment) r02).g0();
        g02.M0(g02.M().b(c.d.mp_wl_nav_ip_mac_binding));
    }

    private final void n2() {
        l2().V();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
        n2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k2 */
    public d t1(@Nullable Bundle bundle) {
        d c10 = d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
