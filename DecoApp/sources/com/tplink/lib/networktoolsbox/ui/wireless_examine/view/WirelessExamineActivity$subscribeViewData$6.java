package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/b$a;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeViewData$6 extends Lambda implements l<b.a, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeViewData$6(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(b.a aVar) {
        WirelessExamineActivity.C3(this.this$0).f66802ud.setText(aVar.d());
        WirelessExamineActivity.C3(this.this$0).f66818yd.setText(aVar.e());
        WirelessExamineActivity.C3(this.this$0).f66795rd.setText(aVar.c());
        WirelessExamineActivity.C3(this.this$0).f66788od.setText(aVar.b());
        WirelessExamineActivity.C3(this.this$0).f66780kd.setText(aVar.a());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b.a) obj);
        return d1.f92397a;
    }
}
