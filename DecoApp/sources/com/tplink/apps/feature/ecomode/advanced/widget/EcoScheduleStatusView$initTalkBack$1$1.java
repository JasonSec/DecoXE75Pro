package com.tplink.apps.feature.ecomode.advanced.widget;

import android.widget.TextView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoScheduleStatusView$initTalkBack$1$1 extends Lambda implements a<String> {
    final /* synthetic */ TextView $title;
    final /* synthetic */ EcoScheduleStatusView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoScheduleStatusView$initTalkBack$1$1(EcoScheduleStatusView ecoScheduleStatusView, TextView textView) {
        super(0);
        this.this$0 = ecoScheduleStatusView;
        this.$title = textView;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (this.this$0.L) {
            String string = this.this$0.I.getString(c.h.mp_ad_eco_mode_accessibility_expanded);
            f0.o(string, "context.getString(\n     …                        )");
            return g.u(new String[]{this.$title.getText().toString(), string}, (Boolean) null, 2, (Object) null);
        }
        String string2 = this.this$0.I.getString(c.h.mp_ad_eco_mode_accessibility_collapsed);
        f0.o(string2, "context.getString(\n     …                        )");
        return g.u(new String[]{this.$title.getText().toString(), string2}, (Boolean) null, 2, (Object) null);
    }
}
