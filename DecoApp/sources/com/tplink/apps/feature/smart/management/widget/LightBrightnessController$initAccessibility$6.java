package com.tplink.apps.feature.smart.management.widget;

import com.tplink.apps.feature.smart.iot.client.c;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LightBrightnessController$initAccessibility$6 extends Lambda implements a<d1> {
    final /* synthetic */ LightBrightnessController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LightBrightnessController$initAccessibility$6(LightBrightnessController lightBrightnessController) {
        super(0);
        this.this$0 = lightBrightnessController;
    }

    public final void invoke() {
        this.this$0.f40797v = 10;
        LightBrightnessController lightBrightnessController = this.this$0;
        lightBrightnessController.announceForAccessibility(lightBrightnessController.getContext().getString(c.g.mp_iot_brightness_slide_step, new Object[]{Integer.valueOf(this.this$0.f40797v)}));
    }
}
