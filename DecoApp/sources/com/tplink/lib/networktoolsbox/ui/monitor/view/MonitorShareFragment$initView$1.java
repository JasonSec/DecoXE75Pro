package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MonitorShareFragment$initView$1 extends Lambda implements a<String> {
    final /* synthetic */ MonitorShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$initView$1(MonitorShareFragment monitorShareFragment) {
        super(0);
        this.this$0 = monitorShareFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (MonitorShareFragment.N0(this.this$0).A.getVisibility() == 0) {
            MonitorShareFragment monitorShareFragment = this.this$0;
            String string = monitorShareFragment.getString(c.r.tools_diagnostic_scores, Integer.valueOf(monitorShareFragment.S0().getDiagnosisInfo().getWifiRating()));
            f0.o(string, "getString(R.string.tools…diagnosisInfo.wifiRating)");
            return g.u(new String[]{MonitorShareFragment.N0(this.this$0).f66868z.getText().toString(), MonitorShareFragment.N0(this.this$0).f66858p.getText().toString(), string}, (Boolean) null, 2, (Object) null);
        }
        return g.u(new String[]{MonitorShareFragment.N0(this.this$0).f66868z.getText().toString(), MonitorShareFragment.N0(this.this$0).f66858p.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
