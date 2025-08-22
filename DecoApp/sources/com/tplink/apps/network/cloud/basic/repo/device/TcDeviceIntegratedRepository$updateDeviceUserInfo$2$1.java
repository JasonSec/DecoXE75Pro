package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;", "userInfo", "", "a", "(Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$updateDeviceUserInfo$2$1 extends Lambda implements l<TCDeviceUserInfoBean, Boolean> {
    final /* synthetic */ String $userAccount;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$updateDeviceUserInfo$2$1(String str) {
        super(1);
        this.$userAccount = str;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        f0.p(tCDeviceUserInfoBean, "userInfo");
        return Boolean.valueOf(f0.g(tCDeviceUserInfoBean.getCloudUserName(), this.$userAccount));
    }
}
