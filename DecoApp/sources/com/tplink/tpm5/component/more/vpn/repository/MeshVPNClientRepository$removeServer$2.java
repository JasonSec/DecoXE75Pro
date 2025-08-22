package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.ServerRemoveResult;
import gm.l;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/ServerRemoveResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/ServerRemoveResult;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNClientRepository$removeServer$2 extends Lambda implements l<ServerRemoveResult, d1> {
    final /* synthetic */ ServerSettingBean $server;
    final /* synthetic */ MeshVPNClientRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNClientRepository$removeServer$2(MeshVPNClientRepository meshVPNClientRepository, ServerSettingBean serverSettingBean) {
        super(1);
        this.this$0 = meshVPNClientRepository;
        this.$server = serverSettingBean;
    }

    public final void a(ServerRemoveResult serverRemoveResult) {
        if (serverRemoveResult.getServerList().get(0).getErrorCode() == 0) {
            MeshVPNClientRepository meshVPNClientRepository = this.this$0;
            Serializable a10 = a.a(meshVPNClientRepository.f69428d);
            f0.o(a10, "clone(serverListInfo)");
            meshVPNClientRepository.f69429e = (ServerListBean) a10;
            return;
        }
        List<ServerSettingBean> serverList = this.this$0.f69428d.getServerList();
        if (serverList != null) {
            serverList.add(this.$server);
        }
        this.this$0.f69431g.n(this.this$0.f69428d);
        ServerSettingBean serverSetting = this.this$0.f69426b.getServerSetting();
        if (serverSetting != null) {
            serverSetting.setId(this.$server.getId());
        }
        this.this$0.f69430f.n(this.this$0.f69426b);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerRemoveResult) obj);
        return d1.f92397a;
    }
}
