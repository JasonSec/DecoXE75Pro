package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "invoke", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineHistoryViewModel$safeTestControl$2 extends Lambda implements a<d> {
    final /* synthetic */ WirelessExamineHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineHistoryViewModel$safeTestControl$2(WirelessExamineHistoryViewModel wirelessExamineHistoryViewModel) {
        super(0);
        this.this$0 = wirelessExamineHistoryViewModel;
    }

    @NotNull
    public final d invoke() {
        return new d(this.this$0.wirelessModule, this.this$0.context, this.this$0.wifiRepository.getPingUrl());
    }
}
