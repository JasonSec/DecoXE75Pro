package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "it", "Lio/reactivex/g;", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$batchRemoveDeviceUser$1 extends Lambda implements l<CloudResult<Void>, g> {
    final /* synthetic */ List<String> $deviceIdList;
    final /* synthetic */ String $userAccount;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$batchRemoveDeviceUser$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, List<String> list, String str) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$deviceIdList = list;
        this.$userAccount = str;
    }

    /* renamed from: a */
    public final g invoke(@NotNull CloudResult<Void> cloudResult) {
        f0.p(cloudResult, "it");
        this.this$0.n4(this.$deviceIdList, this.$userAccount);
        return a.w();
    }
}
