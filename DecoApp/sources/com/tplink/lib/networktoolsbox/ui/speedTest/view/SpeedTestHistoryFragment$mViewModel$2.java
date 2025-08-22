package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel;"}, k = 3, mv = {1, 7, 1})
final class SpeedTestHistoryFragment$mViewModel$2 extends Lambda implements a<SpeedTestHistoryViewModel> {
    final /* synthetic */ SpeedTestHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryFragment$mViewModel$2(SpeedTestHistoryFragment speedTestHistoryFragment) {
        super(0);
        this.this$0 = speedTestHistoryFragment;
    }

    @NotNull
    /* renamed from: a */
    public final SpeedTestHistoryViewModel invoke() {
        FragmentActivity requireActivity = this.this$0.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        return (SpeedTestHistoryViewModel) new w0(requireActivity).a(SpeedTestHistoryViewModel.class);
    }
}
