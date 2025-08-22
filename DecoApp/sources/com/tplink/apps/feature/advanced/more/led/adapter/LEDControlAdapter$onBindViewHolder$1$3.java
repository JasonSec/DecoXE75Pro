package com.tplink.apps.feature.advanced.more.led.adapter;

import com.tplink.apps.feature.advanced.more.led.adapter.LEDControlAdapter;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Z)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlAdapter$onBindViewHolder$1$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LEDControlAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlAdapter$onBindViewHolder$1$3(LEDControlAdapter lEDControlAdapter) {
        super(1);
        this.this$0 = lEDControlAdapter;
    }

    public final void a(boolean z10) {
        LEDControlAdapter.a l10 = this.this$0.f30018f;
        if (l10 != null) {
            l10.F(z10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}
