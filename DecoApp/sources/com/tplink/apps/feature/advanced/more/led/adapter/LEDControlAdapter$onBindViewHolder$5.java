package com.tplink.apps.feature.advanced.more.led.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class LEDControlAdapter$onBindViewHolder$5 extends Lambda implements a<String> {
    final /* synthetic */ RecyclerView.a0 $holder;
    final /* synthetic */ l7.a $item;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LEDControlAdapter$onBindViewHolder$5(l7.a aVar, RecyclerView.a0 a0Var) {
        super(0);
        this.$item = aVar;
        this.$holder = a0Var;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String str;
        String str2;
        if (this.$item.l()) {
            str2 = this.$holder.f13134a.getContext().getString(c.g.mp_ad_led_ada_activate_to_collapse);
            str = "{\n                      …se)\n                    }";
        } else {
            str2 = this.$holder.f13134a.getContext().getString(c.g.mp_ad_led_ada_activate_to_expand);
            str = "{\n                      …nd)\n                    }";
        }
        f0.o(str2, str);
        return str2;
    }
}
