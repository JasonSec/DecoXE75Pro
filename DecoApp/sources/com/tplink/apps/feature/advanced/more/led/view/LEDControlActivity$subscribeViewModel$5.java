package com.tplink.apps.feature.advanced.more.led.view;

import com.tplink.apps.design.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "b", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$5 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$5(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    /* access modifiers changed from: private */
    public static final void c(LEDControlActivity lEDControlActivity) {
        f0.p(lEDControlActivity, "this$0");
        lEDControlActivity.finish();
    }

    public final void b(Boolean bool) {
        if (!bool.booleanValue()) {
            b.a.v(b.f46261a, this.this$0, Integer.valueOf(c.k.common_failed), (CharSequence) null, 4, (Object) null);
            this.this$0.z1().postDelayed(new n(this.this$0), 1000);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Boolean) obj);
        return d1.f92397a;
    }
}
