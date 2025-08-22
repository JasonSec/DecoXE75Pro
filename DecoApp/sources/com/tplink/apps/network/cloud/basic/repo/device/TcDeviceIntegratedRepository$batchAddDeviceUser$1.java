package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "ownerAccount", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$batchAddDeviceUser$1 extends Lambda implements l<String, g> {
    final /* synthetic */ List<String> $deviceIdList;
    final /* synthetic */ String $userAccount;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$batchAddDeviceUser$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, List<String> list, String str) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$deviceIdList = list;
        this.$userAccount = str;
    }

    /* renamed from: a */
    public final g invoke(@NotNull String str) {
        f0.p(str, "ownerAccount");
        if (str.length() == 0) {
            return a.T(new CloudException(-20617, ""));
        }
        TcDeviceIntegratedRepository tcDeviceIntegratedRepository = this.this$0;
        List<String> list = this.$deviceIdList;
        String cloudUserName = tcDeviceIntegratedRepository.mAccountContext.d().getCloudUserName();
        String str2 = this.$userAccount;
        f0.m(str2);
        return tcDeviceIntegratedRepository.s3(list, cloudUserName, str2);
    }
}
