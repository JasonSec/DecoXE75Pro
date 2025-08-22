package com.tplink.apps.feature.advanced.more.led.view;

import com.tplink.design.switchmaterial.TPSwitch;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$6 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$6(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    public final void a(Boolean bool) {
        if (this.this$0.L2().O()) {
            LEDControlActivity.B2(this.this$0).f33668e.getContent().setVisibility(0);
            LEDControlActivity.B2(this.this$0).f33668e.getItemViewHelper().h().setVisibility(8);
            return;
        }
        LEDControlActivity.B2(this.this$0).f33668e.getContent().setVisibility(8);
        LEDControlActivity.B2(this.this$0).f33668e.getItemViewHelper().h().setVisibility(0);
        TPSwitch actionSwitch = LEDControlActivity.B2(this.this$0).f33668e.getActionSwitch();
        f0.o(bool, "it");
        actionSwitch.setChecked(bool.booleanValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
