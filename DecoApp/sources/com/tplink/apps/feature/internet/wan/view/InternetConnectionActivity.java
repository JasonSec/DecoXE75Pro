package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import androidx.fragment.app.f0;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanConnectionFragment;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv4HomeViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.p;
import o7.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lo7/a;", "Lkotlin/d1;", "m2", "Landroid/os/Bundle;", "savedInstanceState", "k2", "e2", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv4HomeViewModel;", "S", "Lkotlin/p;", "l2", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv4HomeViewModel;", "mViewModel", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetConnectionActivity extends Hilt_InternetConnectionActivity<a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(InternetIPv4HomeViewModel.class), new InternetConnectionActivity$special$$inlined$viewModels$default$2(this), new InternetConnectionActivity$special$$inlined$viewModels$default$1(this), new InternetConnectionActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    private final InternetIPv4HomeViewModel l2() {
        return (InternetIPv4HomeViewModel) this.S.getValue();
    }

    private final void m2() {
        ((a) J1()).f33840c.f22378b.setTitle(c.d.mp_wl_internet_connection);
        f0 u10 = B0().u();
        kotlin.jvm.internal.f0.o(u10, "supportFragmentManager.beginTransaction()");
        if (l2().p()) {
            u10.F(c.b.internet_connection_container, InternetMultiWanConnectionFragment.class, (Bundle) null, "InternetConnectionFragment");
        } else {
            l2().q();
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }
}
