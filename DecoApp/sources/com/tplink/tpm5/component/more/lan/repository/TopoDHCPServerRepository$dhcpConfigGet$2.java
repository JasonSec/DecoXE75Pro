package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/lan/repository/bo/DHCPServerBean;", "it", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/lan/repository/bo/DHCPServerBean;)Lcom/tplink/apps/data/lan/ip/dhcp/model/a;"}, k = 3, mv = {1, 7, 1})
final class TopoDHCPServerRepository$dhcpConfigGet$2 extends Lambda implements l<DHCPServerBean, a> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoDHCPServerRepository$dhcpConfigGet$2 f63580a = new TopoDHCPServerRepository$dhcpConfigGet$2();

    TopoDHCPServerRepository$dhcpConfigGet$2() {
        super(1);
    }

    /* renamed from: a */
    public final a invoke(@NotNull DHCPServerBean dHCPServerBean) {
        f0.p(dHCPServerBean, "it");
        return new a(false, (String) null, (List) null, (String) null, (String) null, dHCPServerBean.getStartIP(), dHCPServerBean.getEndIP(), dHCPServerBean.getGateway(), dHCPServerBean.getPrimaryDNS(), dHCPServerBean.getSecondaryDNS(), dHCPServerBean.getLeaseTime(), Integer.valueOf(dHCPServerBean.getIpAmountInUsed()), 31, (u) null);
    }
}
