package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.data.nat.portforwarding.model.d;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingAnalysis;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingModifyReportBean;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/d;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/nat/portforwarding/model/d;)V"}, k = 3, mv = {1, 7, 1})
final class PortForwardingEditViewModel$addPortForwardingItem$2 extends Lambda implements l<d, d1> {
    final /* synthetic */ PortForwardingInfo $portForwardingBean;
    final /* synthetic */ PortForwardingEditViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortForwardingEditViewModel$addPortForwardingItem$2(PortForwardingEditViewModel portForwardingEditViewModel, PortForwardingInfo portForwardingInfo) {
        super(1);
        this.this$0 = portForwardingEditViewModel;
        this.$portForwardingBean = portForwardingInfo;
    }

    public final void a(d dVar) {
        if (dVar.e() != null) {
            Integer e10 = dVar.e();
            int errorCode = PortForwardingEditViewModel.ResultCode.SUCCESS.getErrorCode();
            if (e10 == null || e10.intValue() != errorCode) {
                this.this$0.Q().n(dVar.e());
                this.this$0.e(PortForwardingAnalysis.CATEGORY_VIRTUAL_SERVER, PortForwardingAnalysis.Action.ACTION_ADD_VIRTUAL_SERVER, b.a().z(new PortForwardingModifyReportBean(this.$portForwardingBean, SaveResult.FAILED, this.this$0.G(dVar.e()))));
                return;
            }
        }
        this.this$0.Q().n(Integer.valueOf(PortForwardingEditViewModel.ResultCode.SUCCESS.getErrorCode()));
        this.this$0.e(PortForwardingAnalysis.CATEGORY_VIRTUAL_SERVER, PortForwardingAnalysis.Action.ACTION_ADD_VIRTUAL_SERVER, b.a().z(new PortForwardingModifyReportBean(this.$portForwardingBean, SaveResult.SUCCESS, (String) null, 4, (u) null)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return d1.f92397a;
    }
}
