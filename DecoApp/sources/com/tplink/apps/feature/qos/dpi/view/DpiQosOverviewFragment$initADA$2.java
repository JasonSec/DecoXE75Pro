package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosOverviewFragment$initADA$2 extends Lambda implements a<String> {
    final /* synthetic */ DpiQosOverviewFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosOverviewFragment$initADA$2(DpiQosOverviewFragment dpiQosOverviewFragment) {
        super(0);
        this.this$0 = dpiQosOverviewFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.k.common_enabled);
        f0.o(string, "getString(com.tplink.app….R.string.common_enabled)");
        String string2 = this.this$0.getString(c.g.qos_client_acceleration_subtitle);
        f0.o(string2, "getString(R.string.qos_c…nt_acceleration_subtitle)");
        String t10 = g.t(new String[]{string, string2}, Boolean.TRUE);
        String string3 = this.this$0.getString(c.g.qos_client_acceleration_content);
        f0.o(string3, "getString(R.string.qos_c…ent_acceleration_content)");
        return g.u(new String[]{t10, string3}, (Boolean) null, 2, (Object) null);
    }
}
