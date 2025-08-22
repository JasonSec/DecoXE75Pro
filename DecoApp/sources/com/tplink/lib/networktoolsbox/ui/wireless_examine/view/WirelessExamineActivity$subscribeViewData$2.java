package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.widget.TextView;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.d;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/d$a;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeViewData$2 extends Lambda implements l<d.a, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeViewData$2(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(d.a aVar) {
        WirelessExamineActivity.C3(this.this$0).f66812x1.setText(aVar.a());
        WirelessExamineActivity.C3(this.this$0).f66816y1.setImageDrawable(aVar.j());
        WirelessExamineActivity wirelessExamineActivity = this.this$0;
        TextView textView = WirelessExamineActivity.C3(wirelessExamineActivity).Z;
        f0.o(textView, "viewBinding.safeContentSub1");
        wirelessExamineActivity.w4(textView, aVar.f(), aVar.b());
        WirelessExamineActivity wirelessExamineActivity2 = this.this$0;
        TextView textView2 = WirelessExamineActivity.C3(wirelessExamineActivity2).f66759b1;
        f0.o(textView2, "viewBinding.safeContentSub2");
        wirelessExamineActivity2.w4(textView2, aVar.g(), aVar.c());
        WirelessExamineActivity wirelessExamineActivity3 = this.this$0;
        TextView textView3 = WirelessExamineActivity.C3(wirelessExamineActivity3).f66774i1;
        f0.o(textView3, "viewBinding.safeContentSub3");
        wirelessExamineActivity3.w4(textView3, aVar.h(), aVar.d());
        WirelessExamineActivity wirelessExamineActivity4 = this.this$0;
        TextView textView4 = WirelessExamineActivity.C3(wirelessExamineActivity4).f66804v1;
        f0.o(textView4, "viewBinding.safeContentSub4");
        wirelessExamineActivity4.w4(textView4, aVar.i(), aVar.e());
        this.this$0.V3().getSafeComplete().q(Boolean.TRUE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d.a) obj);
        return d1.f92397a;
    }
}
