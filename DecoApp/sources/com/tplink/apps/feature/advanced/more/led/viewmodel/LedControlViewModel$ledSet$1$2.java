package com.tplink.apps.feature.advanced.more.led.viewmodel;

import com.tplink.apps.data.advanced.more.led.model.c;
import com.tplink.apps.extensions.livedata.a;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LEDControlInfoBean;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LedAnalysis;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LedControlViewModel$ledSet$1$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ c $bean;
    final /* synthetic */ LedControlViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LedControlViewModel$ledSet$1$2(LedControlViewModel ledControlViewModel, c cVar) {
        super(1);
        this.this$0 = ledControlViewModel;
        this.$bean = cVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.I().n(new a(Boolean.FALSE));
        this.this$0.e(LedAnalysis.CATEGORY_LED_CONTROL, "Save", b.a().z(new LEDControlInfoBean(this.$bean.q(), this.$bean.m(), this.$bean.n(), this.$bean.u(), this.$bean.o(), this.$bean.p(), "success", th2.getMessage())));
    }
}
