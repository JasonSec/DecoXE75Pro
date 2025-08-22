package com.tplink.lib.networktoolsbox.ui.guiding.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;"}, k = 3, mv = {1, 7, 1})
final class GuideIntroSecondShareFragment$mViewModel$2 extends Lambda implements a<GuideViewModel> {
    final /* synthetic */ GuideIntroSecondShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideIntroSecondShareFragment$mViewModel$2(GuideIntroSecondShareFragment guideIntroSecondShareFragment) {
        super(0);
        this.this$0 = guideIntroSecondShareFragment;
    }

    @NotNull
    /* renamed from: a */
    public final GuideViewModel invoke() {
        FragmentActivity requireActivity = this.this$0.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        return (GuideViewModel) new w0(requireActivity).a(GuideViewModel.class);
    }
}
