package com.tplink.apps.feature.qos.dpi.view;

import androidx.lifecycle.w0;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "a", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;"}, k = 3, mv = {1, 7, 1})
final class DpiQosInitContainerFragment$mCreateViewModel$2 extends Lambda implements a<DpiQosCreateViewModel> {
    final /* synthetic */ DpiQosInitContainerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosInitContainerFragment$mCreateViewModel$2(DpiQosInitContainerFragment dpiQosInitContainerFragment) {
        super(0);
        this.this$0 = dpiQosInitContainerFragment;
    }

    @NotNull
    /* renamed from: a */
    public final DpiQosCreateViewModel invoke() {
        return (DpiQosCreateViewModel) new w0(this.this$0).a(DpiQosCreateViewModel.class);
    }
}
