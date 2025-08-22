package com.tplink.apps.feature.advanced.more.led.view;

import com.tplink.apps.data.advanced.more.led.model.b;
import com.tplink.design.text.TPTextView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/advanced/more/led/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$11 extends Lambda implements l<b, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$11(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    public final void a(b bVar) {
        TPTextView tPTextView;
        int i10;
        if (f0.g(bVar.g(), "LED")) {
            tPTextView = LEDControlActivity.B2(this.this$0).f33665b;
            i10 = 0;
        } else {
            tPTextView = LEDControlActivity.B2(this.this$0).f33665b;
            i10 = 8;
        }
        tPTextView.setVisibility(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
