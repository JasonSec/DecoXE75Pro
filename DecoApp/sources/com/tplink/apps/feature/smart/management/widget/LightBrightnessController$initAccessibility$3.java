package com.tplink.apps.feature.smart.management.widget;

import android.content.Context;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LightBrightnessController$initAccessibility$3 extends Lambda implements a<d1> {
    final /* synthetic */ LightBrightnessController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LightBrightnessController$initAccessibility$3(LightBrightnessController lightBrightnessController) {
        super(0);
        this.this$0 = lightBrightnessController;
    }

    public final void invoke() {
        int max = Math.max(this.this$0.f40788m, this.this$0.f40790o - this.this$0.f40797v);
        LightBrightnessController.setBrightness$default(this.this$0, max, false, 2, (Object) null);
        LightBrightnessController.b c10 = this.this$0.f40795t;
        if (c10 != null) {
            c10.c(this.this$0.f40790o);
        }
        Context context = this.this$0.getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            LightBrightnessController lightBrightnessController = this.this$0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(max);
            sb2.append('%');
            lightBrightnessController.announceForAccessibility(sb2.toString());
        }
    }
}
