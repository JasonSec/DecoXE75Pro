package com.tplink.tpm5.component.more.vpn.view.client.detail;

import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "kotlin.jvm.PlatformType", "info", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;)V"}, k = 3, mv = {1, 7, 1})
final class ClientManageActivity$subscribeToViewModel$1 extends Lambda implements l<VPNClientInfoBean, d1> {
    final /* synthetic */ ClientManageActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientManageActivity$subscribeToViewModel$1(ClientManageActivity clientManageActivity) {
        super(1);
        this.this$0 = clientManageActivity;
    }

    public final void a(VPNClientInfoBean vPNClientInfoBean) {
        ClientAccessBean clientAccess = vPNClientInfoBean.getClientAccess();
        if (clientAccess != null) {
            ClientManageActivity clientManageActivity = this.this$0;
            VPNClientViewModel l22 = clientManageActivity.o2();
            ArrayList k22 = clientManageActivity.Q;
            List clientList = clientAccess.getClientList();
            if (clientList == null) {
                clientList = new ArrayList();
            }
            l22.S(k22, clientList);
            clientManageActivity.w2();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VPNClientInfoBean) obj);
        return d1.f92397a;
    }
}
