package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.apps.data.lan.ip.dhcp.model.b;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/lan/repository/bo/results/LanIPResult;", "it", "Lcom/tplink/apps/data/lan/ip/dhcp/model/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/lan/repository/bo/results/LanIPResult;)Lcom/tplink/apps/data/lan/ip/dhcp/model/b;"}, k = 3, mv = {1, 7, 1})
final class TopoDHCPServerRepository$lanIpGet$1 extends Lambda implements l<LanIPResult, b> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoDHCPServerRepository$lanIpGet$1 f63581a = new TopoDHCPServerRepository$lanIpGet$1();

    TopoDHCPServerRepository$lanIpGet$1() {
        super(1);
    }

    /* renamed from: a */
    public final b invoke(@NotNull LanIPResult lanIPResult) {
        f0.p(lanIPResult, "it");
        return new b(lanIPResult.getLanIPBean().getIp(), lanIPResult.getLanIPBean().getMask());
    }
}
