package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import com.tplink.apps.data.nat.portforwarding.model.c;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingAnalysis;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingReportBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/c;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/nat/portforwarding/model/c;)V"}, k = 3, mv = {1, 7, 1})
final class PortForwardingViewModel$getPortForwardingList$2 extends Lambda implements l<c, d1> {
    final /* synthetic */ PortForwardingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortForwardingViewModel$getPortForwardingList$2(PortForwardingViewModel portForwardingViewModel) {
        super(1);
        this.this$0 = portForwardingViewModel;
    }

    public final void a(c cVar) {
        this.this$0.v().n(Boolean.TRUE);
        this.this$0.e(PortForwardingAnalysis.CATEGORY_VIRTUAL_SERVER, "Entry", b.a().z(new PortForwardingReportBean(cVar.i(), Integer.valueOf(cVar.i().size()))));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
