package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class WirelessExamineHistoryViewModel$interferenceTestControl$2 extends Lambda implements a<InterferenceTestControl> {
    final /* synthetic */ WirelessExamineHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineHistoryViewModel$interferenceTestControl$2(WirelessExamineHistoryViewModel wirelessExamineHistoryViewModel) {
        super(0);
        this.this$0 = wirelessExamineHistoryViewModel;
    }

    @NotNull
    public final InterferenceTestControl invoke() {
        return new InterferenceTestControl(this.this$0.wirelessModule, this.this$0.context, this.this$0.wifiRepository);
    }
}
