package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.ui.monitor.b;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ic.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorSettingFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/i0;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H0", "Lkotlin/d1;", "G0", "Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "f", "Lkotlin/p;", "I0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/monitor/b;", "g", "J0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/b;", "settingCardsAdapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MonitorSettingFragment extends BaseFragment<i0> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54430f = r.a(new MonitorSettingFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54431g = r.a(MonitorSettingFragment$settingCardsAdapter$2.f54432a);

    private final MonitorViewModel I0() {
        return (MonitorViewModel) this.f54430f.getValue();
    }

    private final b J0() {
        return (b) this.f54431g.getValue();
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        J0().g(I0().getSettingItemList());
        ((i0) u0()).f66460b.setAdapter(J0());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H0 */
    public i0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i0 d10 = i0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
