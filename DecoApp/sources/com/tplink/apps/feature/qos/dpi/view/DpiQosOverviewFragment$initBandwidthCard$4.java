package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosOverviewFragment$initBandwidthCard$4 extends Lambda implements a<String> {
    final /* synthetic */ Ref.ObjectRef<String> $downloadSpeedAda;
    final /* synthetic */ Ref.ObjectRef<String> $uploadSpeedAda;
    final /* synthetic */ DpiQosOverviewFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosOverviewFragment$initBandwidthCard$4(DpiQosOverviewFragment dpiQosOverviewFragment, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(0);
        this.this$0 = dpiQosOverviewFragment;
        this.$downloadSpeedAda = objectRef;
        this.$uploadSpeedAda = objectRef2;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.g.qos_bandwidth_total_bandwidth_title);
        f0.o(string, "getString(R.string.qos_b…th_total_bandwidth_title)");
        String string2 = this.this$0.getString(c.g.mp_qos_dpi_download_bandwidth_ada_tip, this.$downloadSpeedAda.element);
        f0.o(string2, "getString(R.string.mp_qo…da_tip, downloadSpeedAda)");
        String string3 = this.this$0.getString(c.g.mp_qos_dpi_upload_bandwidth_ada_tip, this.$uploadSpeedAda.element);
        f0.o(string3, "getString(R.string.mp_qo…_ada_tip, uploadSpeedAda)");
        return g.u(new String[]{string, string2, string3}, (Boolean) null, 2, (Object) null);
    }
}
