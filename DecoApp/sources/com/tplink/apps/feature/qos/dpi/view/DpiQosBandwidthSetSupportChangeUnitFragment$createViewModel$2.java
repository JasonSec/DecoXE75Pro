package com.tplink.apps.feature.qos.dpi.view;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "a", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;"}, k = 3, mv = {1, 7, 1})
final class DpiQosBandwidthSetSupportChangeUnitFragment$createViewModel$2 extends Lambda implements a<DpiQosCreateViewModel> {
    final /* synthetic */ DpiQosBandwidthSetSupportChangeUnitFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosBandwidthSetSupportChangeUnitFragment$createViewModel$2(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment) {
        super(0);
        this.this$0 = dpiQosBandwidthSetSupportChangeUnitFragment;
    }

    @NotNull
    /* renamed from: a */
    public final DpiQosCreateViewModel invoke() {
        Fragment requireParentFragment = this.this$0.requireParentFragment().requireParentFragment();
        f0.o(requireParentFragment, "requireParentFragment().requireParentFragment()");
        return (DpiQosCreateViewModel) new w0(requireParentFragment).a(DpiQosCreateViewModel.class);
    }
}
