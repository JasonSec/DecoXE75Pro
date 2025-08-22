package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "it", "", "a", "(Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$pingServerList$1 extends Lambda implements l<ThirdPartyServerBean, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final ThirdPartyVPNClientViewModel$pingServerList$1 f70110a = new ThirdPartyVPNClientViewModel$pingServerList$1();

    ThirdPartyVPNClientViewModel$pingServerList$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "it");
        thirdPartyServerBean.setPingDelay(1000.0f);
        String connectionName = thirdPartyServerBean.getConnectionName();
        return Boolean.valueOf(!(connectionName == null || connectionName.length() == 0));
    }
}
