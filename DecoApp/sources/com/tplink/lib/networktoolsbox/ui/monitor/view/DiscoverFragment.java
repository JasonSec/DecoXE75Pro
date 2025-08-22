package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ic.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/DiscoverFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/c0;", "Lkotlin/d1;", "K0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H0", "G0", "Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "f", "Lkotlin/p;", "J0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter;", "g", "I0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class DiscoverFragment extends BaseFragment<c0> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54410f = r.a(new DiscoverFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54411g = r.a(new DiscoverFragment$adapter$2(this));

    private final MonitorViewModel J0() {
        return (MonitorViewModel) this.f54410f.getValue();
    }

    private final void K0() {
        I0().h(J0().getDiscoverCardItemList());
        ((c0) u0()).f66307b.setAdapter(I0());
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        K0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H0 */
    public c0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        c0 d10 = c0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final DiscoverCardAdapter I0() {
        return (DiscoverCardAdapter) this.f54411g.getValue();
    }
}
