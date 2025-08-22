package com.tplink.apps.feature.advanced.more.led.view;

import android.view.MenuItem;
import android.widget.TextView;
import com.tplink.apps.data.advanced.more.led.model.c;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.led.adapter.LEDControlAdapter;
import com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import l7.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/c;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/advanced/more/led/model/c;)V"}, k = 3, mv = {1, 7, 1})
final class LEDControlActivity$subscribeViewModel$8 extends Lambda implements l<c, d1> {
    final /* synthetic */ LEDControlActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlActivity$subscribeViewModel$8(LEDControlActivity lEDControlActivity) {
        super(1);
        this.this$0 = lEDControlActivity;
    }

    public final void a(c cVar) {
        String str;
        TextView textView;
        if (!cVar.u()) {
            textView = LEDControlActivity.B2(this.this$0).f33674k;
            str = this.this$0.getString(c.g.mp_ad_led_led_off_time_hint);
        } else {
            textView = LEDControlActivity.B2(this.this$0).f33674k;
            LEDControlActivity lEDControlActivity = this.this$0;
            str = lEDControlActivity.getString(c.g.mp_ad_led_led_off_time_hint2, new Object[]{lEDControlActivity.v(cVar.o(), cVar.p()), this.this$0.v(cVar.m(), cVar.n())});
        }
        textView.setText(str);
        ArrayList arrayList = new ArrayList();
        LEDIControlType lEDIControlType = LEDIControlType.OFF_TIME;
        String string = this.this$0.getString(c.g.mp_ad_led_led_off_time);
        f0.o(string, "getString(R.string.mp_ad_led_led_off_time)");
        arrayList.add(new a(lEDIControlType, 3, string, String.valueOf(cVar.u()), false, 16, (u) null));
        if (cVar.u()) {
            LEDIControlType lEDIControlType2 = LEDIControlType.FROM;
            String string2 = this.this$0.getString(c.k.common_from);
            f0.o(string2, "getString(com.tplink.app…ign.R.string.common_from)");
            arrayList.add(new a(lEDIControlType2, 0, string2, this.this$0.v(cVar.o(), cVar.p()), this.this$0.L2().N()));
            if (this.this$0.L2().N()) {
                arrayList.add(new a(LEDIControlType.FROM_PICKER, 0, "", String.valueOf((cVar.o() * 60) + cVar.p()), this.this$0.L2().N()));
            }
            LEDIControlType lEDIControlType3 = LEDIControlType.TO;
            String string3 = this.this$0.getString(c.k.led_off_time_to);
            f0.o(string3, "getString(com.tplink.app…R.string.led_off_time_to)");
            arrayList.add(new a(lEDIControlType3, 0, string3, this.this$0.x(cVar.o(), cVar.p(), cVar.m(), cVar.n()), this.this$0.L2().c0()));
            if (this.this$0.L2().c0()) {
                arrayList.add(new a(LEDIControlType.TO_PICKER, 0, "", String.valueOf((cVar.m() * 60) + cVar.n()), this.this$0.L2().c0()));
            }
        }
        MenuItem A2 = this.this$0.X;
        if (A2 != null) {
            A2.setVisible(true);
        }
        LEDControlAdapter z22 = this.this$0.W;
        if (z22 == null) {
            f0.S("adapter");
            z22 = null;
        }
        z22.h(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((com.tplink.apps.data.advanced.more.led.model.c) obj);
        return d1.f92397a;
    }
}
