package com.tplink.apps.network.cloud.basic.repo.device;

import gm.l;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "userAccountList", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$addDeviceUsersToTargetDevice$1 extends Lambda implements l<List<? extends String>, g> {
    final /* synthetic */ String $dstDeviceId;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$addDeviceUsersToTargetDevice$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, String str) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$dstDeviceId = str;
    }

    /* renamed from: a */
    public final g invoke(@Nullable List<String> list) {
        TcDeviceIntegratedRepository tcDeviceIntegratedRepository = this.this$0;
        return tcDeviceIntegratedRepository.q3(this.$dstDeviceId, tcDeviceIntegratedRepository.mAccountContext.d().getCloudUserName(), list);
    }
}
