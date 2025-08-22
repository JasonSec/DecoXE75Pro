package com.tplink.apps.feature.advanced.more.led.view;

import com.tplink.apps.data.advanced.more.led.model.a;
import com.tplink.apps.data.advanced.more.led.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/a;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/advanced/more/led/model/a;)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$12 extends Lambda implements l<a, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$12(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    public final void a(@Nullable a aVar) {
        b E = this.this$0.L2().E();
        if (f0.g(E != null ? E.g() : null, "LED")) {
            if (aVar != null ? f0.g(aVar.g(), Boolean.FALSE) : false) {
                this.this$0.H2(aVar.j());
                return;
            }
        }
        this.this$0.finish();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
