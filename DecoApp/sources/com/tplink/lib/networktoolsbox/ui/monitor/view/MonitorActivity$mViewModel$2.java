package com.tplink.lib.networktoolsbox.ui.monitor.view;

import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;"}, k = 3, mv = {1, 7, 1})
final class MonitorActivity$mViewModel$2 extends Lambda implements a<MonitorViewModel> {
    final /* synthetic */ MonitorActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorActivity$mViewModel$2(MonitorActivity monitorActivity) {
        super(0);
        this.this$0 = monitorActivity;
    }

    @NotNull
    /* renamed from: a */
    public final MonitorViewModel invoke() {
        return (MonitorViewModel) new w0(this.this$0).a(MonitorViewModel.class);
    }
}
