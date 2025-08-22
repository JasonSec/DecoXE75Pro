package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$a;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/WirelessExamineActivity$a;"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$downloadAnimListener$2 extends Lambda implements a<WirelessExamineActivity.a> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$downloadAnimListener$2(WirelessExamineActivity wirelessExamineActivity) {
        super(0);
        this.this$0 = wirelessExamineActivity;
    }

    @NotNull
    /* renamed from: a */
    public final WirelessExamineActivity.a invoke() {
        SpeedTestShowView speedTestShowView = WirelessExamineActivity.C3(this.this$0).M5;
        f0.o(speedTestShowView, "viewBinding.speedDownloadAnim");
        return new WirelessExamineActivity.a(speedTestShowView);
    }
}
