package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosOverviewFragment$initClientCard$7 extends Lambda implements a<String> {
    final /* synthetic */ int $priorityClientNum;
    final /* synthetic */ StringBuilder $stringBuilder;
    final /* synthetic */ DpiQosOverviewFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosOverviewFragment$initClientCard$7(DpiQosOverviewFragment dpiQosOverviewFragment, int i10, StringBuilder sb2) {
        super(0);
        this.this$0 = dpiQosOverviewFragment;
        this.$priorityClientNum = i10;
        this.$stringBuilder = sb2;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.g.mp_qos_dpi_accelerating_clients, Integer.valueOf(this.$priorityClientNum));
        f0.o(string, "getString(R.string.mp_qo…ients, priorityClientNum)");
        String sb2 = this.$stringBuilder.toString();
        f0.o(sb2, "stringBuilder.toString()");
        return g.u(new String[]{string, sb2}, (Boolean) null, 2, (Object) null);
    }
}
