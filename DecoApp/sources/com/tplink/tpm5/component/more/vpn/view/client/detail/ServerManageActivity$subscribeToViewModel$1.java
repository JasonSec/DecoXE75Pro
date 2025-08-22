package com.tplink.tpm5.component.more.vpn.view.client.detail;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ServerManageActivity$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<ServerListBean, d1> {
    ServerManageActivity$subscribeToViewModel$1(Object obj) {
        super(1, obj, ServerManageActivity.class, "updateView", "updateView(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;)V", 0);
    }

    public final void i(@NotNull ServerListBean serverListBean) {
        f0.p(serverListBean, "p0");
        ((ServerManageActivity) this.receiver).a3(serverListBean);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((ServerListBean) obj);
        return d1.f92397a;
    }
}
