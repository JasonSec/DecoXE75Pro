package com.tplink.apps.feature.advanced.more.led.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class LEDControlAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ RecyclerView.a0 $holder;
    final /* synthetic */ String $hour;
    final /* synthetic */ l7.a $item;
    final /* synthetic */ String $min;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlAdapter$onBindViewHolder$4(l7.a aVar, String str, String str2, RecyclerView.a0 a0Var) {
        super(0);
        this.$item = aVar;
        this.$hour = str;
        this.$min = str2;
        this.$holder = a0Var;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        int i10;
        Context context;
        String str2;
        String[] strArr = new String[3];
        strArr[0] = this.$item.i();
        if (!f0.g(this.$hour, "00") || !f0.g(this.$min, "00")) {
            StringBuilder sb2 = new StringBuilder();
            if (f0.g(this.$min, "00")) {
                str2 = this.$holder.f13134a.getContext().getString(c.g.mp_ad_led_ada_oclock, new Object[]{this.$hour});
            } else {
                str2 = this.$hour + ' ' + this.$min;
            }
            sb2.append(str2);
            sb2.append(StringsKt__StringsKt.p5(this.$item.k(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (String) null, 2, (Object) null));
            str = sb2.toString();
        } else {
            str = this.$holder.f13134a.getContext().getString(c.g.mp_ad_led_ada_midnight);
        }
        f0.o(str, "if (hour == \"00\" && min …value.substringAfter(\" \")");
        strArr[1] = str;
        if (this.$item.l()) {
            context = this.$holder.f13134a.getContext();
            i10 = c.g.mp_ad_led_ada_expanded;
        } else {
            context = this.$holder.f13134a.getContext();
            i10 = c.g.mp_ad_led_ada_collapsed;
        }
        String string = context.getString(i10);
        f0.o(string, "if (item.isExpanded) {\n …                        }");
        strArr[2] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
