package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import com.tplink.apps.feature.advanced.ecomode.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoScheduleStatusView$initTalkBack$1$2 extends Lambda implements a<String> {
    final /* synthetic */ EcoScheduleStatusView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoScheduleStatusView$initTalkBack$1$2(EcoScheduleStatusView ecoScheduleStatusView) {
        super(0);
        this.this$0 = ecoScheduleStatusView;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        int i10;
        Context context;
        if (this.this$0.L) {
            context = this.this$0.I;
            i10 = c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details;
        } else {
            context = this.this$0.I;
            i10 = c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details;
        }
        String string = context.getString(i10);
        f0.o(string, "{\n                    co…etails)\n                }");
        return string;
    }
}
