package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.tplink.lib.networktoolsbox.c;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042&\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001 \u0002*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 7, 1})
final class MonitorShareFragment$observeWifiConnectAndIsDiagnosed$1 extends Lambda implements l<Pair<? extends Boolean, ? extends Boolean>, d1> {
    final /* synthetic */ MonitorShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$observeWifiConnectAndIsDiagnosed$1(MonitorShareFragment monitorShareFragment) {
        super(1);
        this.this$0 = monitorShareFragment;
    }

    public final void a(Pair<Boolean, Boolean> pair) {
        MonitorShareFragment.N0(this.this$0).f66858p.setText(this.this$0.S0().getDiagnosisInfo().getLastDiagnosisTimeStr());
        int i10 = 8;
        int i11 = (!pair.getFirst().booleanValue() || (MonitorShareFragment.N0(this.this$0).A.getVisibility() != 0 && !pair.getSecond().booleanValue())) ? 8 : 0;
        if (!this.this$0.S0().isNotIndependentApp()) {
            i10 = i11;
        }
        MonitorShareFragment.N0(this.this$0).A.setVisibility(i11);
        MonitorShareFragment.N0(this.this$0).A.setRating(this.this$0.S0().getDiagnosisInfo().getWifiRating());
        MonitorShareFragment.N0(this.this$0).f66862t.setVisibility(i10);
        MonitorShareFragment.N0(this.this$0).f66862t.setText(this.this$0.S0().getDiagnosisInfo().getWifiUpSpeed());
        MonitorShareFragment.N0(this.this$0).f66846d.setVisibility(i10);
        MonitorShareFragment.N0(this.this$0).f66846d.setText(this.this$0.S0().getDiagnosisInfo().getWifiDownSpeed());
        MonitorShareFragment.N0(this.this$0).f66845c.setEnabled(pair.getFirst().booleanValue());
        MonitorShareFragment.N0(this.this$0).f66845c.setAlpha(pair.getFirst().booleanValue() ? 1.0f : 0.5f);
        MonitorShareFragment.N0(this.this$0).f66867y.setImageResource(pair.getFirst().booleanValue() ? c.h.tools_connected : c.h.tools_not_connected);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return d1.f92397a;
    }
}
