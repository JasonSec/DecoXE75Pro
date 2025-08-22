package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;)V"}, k = 3, mv = {1, 7, 1})
final class VPNClientViewModel$getServerListInfo$1 extends Lambda implements l<ServerListBean, d1> {
    final /* synthetic */ VPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNClientViewModel$getServerListInfo$1(VPNClientViewModel vPNClientViewModel) {
        super(1);
        this.this$0 = vPNClientViewModel;
    }

    public final void a(ServerListBean serverListBean) {
        List list;
        ClientAccessBean clientAccess;
        VPNClientInfoBean f10 = this.this$0.k0().f();
        if ((f10 != null ? f10.getClientAccess() : null) != null) {
            Collection serverList = serverListBean.getServerList();
            if (!(serverList == null || serverList.isEmpty())) {
                ArrayList arrayList = new ArrayList();
                VPNClientViewModel vPNClientViewModel = this.this$0;
                VPNClientInfoBean f11 = vPNClientViewModel.k0().f();
                if (f11 == null || (clientAccess = f11.getClientAccess()) == null || (list = clientAccess.getClientList()) == null) {
                    list = new ArrayList();
                }
                vPNClientViewModel.S(arrayList, list);
                p.t().O3(this.this$0.f60585c.z(), this.this$0.k0().f(), serverListBean.getServerList(), arrayList);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerListBean) obj);
        return d1.f92397a;
    }
}
