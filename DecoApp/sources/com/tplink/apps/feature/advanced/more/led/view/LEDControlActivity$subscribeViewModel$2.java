package com.tplink.apps.feature.advanced.more.led.view;

import android.view.MenuItem;
import com.tplink.apps.data.advanced.more.led.model.b;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Z)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$2(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    public final void a(boolean z10) {
        MenuItem A2 = this.this$0.X;
        if (A2 != null) {
            this.this$0.T2(A2);
        }
        if (this.this$0.L2().M()) {
            b E = this.this$0.L2().E();
            if (f0.g(E != null ? E.g() : null, "LED")) {
                return;
            }
        }
        if (z10) {
            this.this$0.finish();
        } else {
            b.a.v(com.tplink.design.dialog.b.f46261a, this.this$0, Integer.valueOf(c.g.mp_ad_led_failed_to_configure_led_control), (CharSequence) null, 4, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}
