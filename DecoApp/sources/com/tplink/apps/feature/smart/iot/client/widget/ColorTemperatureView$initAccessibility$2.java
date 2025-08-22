package com.tplink.apps.feature.smart.iot.client.widget;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ColorTemperatureView$initAccessibility$2 extends Lambda implements a<d1> {
    final /* synthetic */ ColorTemperatureView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ColorTemperatureView$initAccessibility$2(ColorTemperatureView colorTemperatureView) {
        super(0);
        this.this$0 = colorTemperatureView;
    }

    public final void invoke() {
        int min = Math.min(this.this$0.f40058c, this.this$0.f40062g + this.this$0.f40073r);
        this.this$0.setColorTemp(min);
        Context context = this.this$0.getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            ColorTemperatureView colorTemperatureView = this.this$0;
            colorTemperatureView.announceForAccessibility(min + " K");
        }
    }
}
