package com.tplink.apps.feature.lan.ip.dhcp.viewmodel;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import com.tplink.apps.feature.lan.ip.dhcp.bean.analysis.DHCPServerSaveReportBean;
import com.tplink.apps.feature.lan.ip.dhcp.bean.analysis.SaveResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerViewModel$setDHCPConfig$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ a $bean;
    final /* synthetic */ DHCPServerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerViewModel$setDHCPConfig$1(DHCPServerViewModel dHCPServerViewModel, a aVar) {
        super(1);
        this.this$0 = dHCPServerViewModel;
        this.$bean = aVar;
    }

    public final void a(Integer num) {
        this.this$0.G().n(Integer.valueOf(num == null ? -2 : num.intValue()));
        this.this$0.e("DHCPServer", "Save", b.a().z(new DHCPServerSaveReportBean(this.$bean, SaveResult.SUCCESS, (String) null, 4, (u) null)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
