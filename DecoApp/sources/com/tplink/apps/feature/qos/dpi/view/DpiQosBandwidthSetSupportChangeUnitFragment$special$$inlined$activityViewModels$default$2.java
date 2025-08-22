package com.tplink.apps.feature.qos.dpi.view;

import androidx.fragment.app.Fragment;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Ly0/a;", "invoke", "()Ly0/a;", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$5", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class DpiQosBandwidthSetSupportChangeUnitFragment$special$$inlined$activityViewModels$default$2 extends Lambda implements a<y0.a> {
    final /* synthetic */ a $extrasProducer;
    final /* synthetic */ Fragment $this_activityViewModels;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DpiQosBandwidthSetSupportChangeUnitFragment$special$$inlined$activityViewModels$default$2(a aVar, Fragment fragment) {
        super(0);
        this.$extrasProducer = aVar;
        this.$this_activityViewModels = fragment;
    }

    @NotNull
    public final y0.a invoke() {
        y0.a aVar;
        a aVar2 = this.$extrasProducer;
        if (aVar2 != null && (aVar = (y0.a) aVar2.invoke()) != null) {
            return aVar;
        }
        y0.a defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
        f0.o(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
        return defaultViewModelCreationExtras;
    }
}
