package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.iptv.model.b;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vlan/repository/bo/VlanBean;", "it", "Lcom/tplink/apps/data/iptv/model/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/vlan/repository/bo/VlanBean;)Lcom/tplink/apps/data/iptv/model/b;"}, k = 3, mv = {1, 7, 1})
final class TopoIPTVRepository$getIPTVPortInfo$1 extends Lambda implements l<VlanBean, b> {
    final /* synthetic */ TopoIPTVRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIPTVRepository$getIPTVPortInfo$1(TopoIPTVRepository topoIPTVRepository) {
        super(1);
        this.this$0 = topoIPTVRepository;
    }

    /* renamed from: a */
    public final b invoke(@NotNull VlanBean vlanBean) {
        f0.p(vlanBean, "it");
        TopoIPTVRepository topoIPTVRepository = this.this$0;
        IPTVPortBean iptvPort = vlanBean.getIptvPort();
        f0.o(iptvPort, "it.iptvPort");
        return topoIPTVRepository.u(iptvPort);
    }
}
