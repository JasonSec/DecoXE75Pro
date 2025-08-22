package com.tplink.apps.network.cloud.basic.repo.app;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.bean.update.result.AppVersionsResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/update/result/AppVersionsResult;", "result", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/update/result/AppVersionResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAppUpdateIntegratedRepository$getAppVersions$1 extends Lambda implements l<CloudResult<AppVersionsResult>, e0<? extends AppVersionResult>> {
    final /* synthetic */ int $versionCode;
    final /* synthetic */ TcAppUpdateIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAppUpdateIntegratedRepository$getAppVersions$1(TcAppUpdateIntegratedRepository tcAppUpdateIntegratedRepository, int i10) {
        super(1);
        this.this$0 = tcAppUpdateIntegratedRepository;
        this.$versionCode = i10;
    }

    /* renamed from: a */
    public final e0<? extends AppVersionResult> invoke(@NotNull CloudResult<AppVersionsResult> cloudResult) {
        f0.p(cloudResult, "result");
        TcAppUpdateIntegratedRepository tcAppUpdateIntegratedRepository = this.this$0;
        AppVersionsResult result = cloudResult.getResult();
        f0.o(result, "result.result");
        return tcAppUpdateIntegratedRepository.L2(result, this.$versionCode);
    }
}
