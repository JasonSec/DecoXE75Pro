package com.tplink.apps.feature.advanced.more.led.viewmodel;

import com.tplink.apps.data.advanced.more.led.model.c;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LEDControlInfoBean;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LedAnalysis;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.bsd.a;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/c;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/advanced/more/led/model/c;)V"}, k = 3, mv = {1, 7, 1})
final class LedControlViewModel$ledGet$1 extends Lambda implements l<c, d1> {
    final /* synthetic */ LedControlViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LedControlViewModel$ledGet$1(LedControlViewModel ledControlViewModel) {
        super(1);
        this.this$0 = ledControlViewModel;
    }

    public final void a(c cVar) {
        c cVar2 = cVar;
        LedControlViewModel ledControlViewModel = this.this$0;
        f0.o(cVar2, "it");
        ledControlViewModel.f30052d = c.l(cVar, false, false, false, false, false, 0, 0, 0, 0, false, a.A, (Object) null);
        this.this$0.H().n(cVar2);
        this.this$0.G().n(Boolean.TRUE);
        this.this$0.e(LedAnalysis.CATEGORY_LED_CONTROL, "Entry", b.a().z(new LEDControlInfoBean(cVar.q(), cVar.m(), cVar.n(), cVar.u(), cVar.o(), cVar.p(), (String) null, (String) null, 192, (u) null)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
