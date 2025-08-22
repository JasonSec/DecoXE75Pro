package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;"}, k = 3, mv = {1, 7, 1})
final class PingTestSituationActivity$mViewModel$2 extends Lambda implements a<PingTestViewModel> {
    final /* synthetic */ PingTestSituationActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestSituationActivity$mViewModel$2(PingTestSituationActivity pingTestSituationActivity) {
        super(0);
        this.this$0 = pingTestSituationActivity;
    }

    @NotNull
    /* renamed from: a */
    public final PingTestViewModel invoke() {
        return (PingTestViewModel) new w0(this.this$0).a(PingTestViewModel.class);
    }
}
