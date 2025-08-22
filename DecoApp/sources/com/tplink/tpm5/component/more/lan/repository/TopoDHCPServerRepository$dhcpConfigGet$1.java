package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/lan/repository/bo/DHCPServerBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/lan/repository/bo/DHCPServerBean;)V"}, k = 3, mv = {1, 7, 1})
final class TopoDHCPServerRepository$dhcpConfigGet$1 extends Lambda implements l<DHCPServerBean, d1> {
    final /* synthetic */ TopoDHCPServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDHCPServerRepository$dhcpConfigGet$1(TopoDHCPServerRepository topoDHCPServerRepository) {
        super(1);
        this.this$0 = topoDHCPServerRepository;
    }

    public final void a(DHCPServerBean dHCPServerBean) {
        this.this$0.f63578b = dHCPServerBean.getLeaseTime() != null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DHCPServerBean) obj);
        return d1.f92397a;
    }
}
