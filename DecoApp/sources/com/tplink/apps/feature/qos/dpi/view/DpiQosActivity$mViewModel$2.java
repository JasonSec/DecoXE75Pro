package com.tplink.apps.feature.qos.dpi.view;

import androidx.lifecycle.w0;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "a", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;"}, k = 3, mv = {1, 7, 1})
final class DpiQosActivity$mViewModel$2 extends Lambda implements a<DpiQosViewModel> {
    final /* synthetic */ DpiQosActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosActivity$mViewModel$2(DpiQosActivity dpiQosActivity) {
        super(0);
        this.this$0 = dpiQosActivity;
    }

    @NotNull
    /* renamed from: a */
    public final DpiQosViewModel invoke() {
        return (DpiQosViewModel) new w0(this.this$0).a(DpiQosViewModel.class);
    }
}
