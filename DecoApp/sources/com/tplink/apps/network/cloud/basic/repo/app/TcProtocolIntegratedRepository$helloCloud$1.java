package com.tplink.apps.network.cloud.basic.repo.app;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.protocol.result.HelloCloudResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/protocol/result/HelloCloudResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcProtocolIntegratedRepository$helloCloud$1 extends Lambda implements l<CloudResult<HelloCloudResult>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcProtocolIntegratedRepository$helloCloud$1 f43731a = new TcProtocolIntegratedRepository$helloCloud$1();

    TcProtocolIntegratedRepository$helloCloud$1() {
        super(1);
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull CloudResult<HelloCloudResult> cloudResult) {
        f0.p(cloudResult, "result");
        return Boolean.valueOf(cloudResult.getResult().getTcspStatus() != 2);
    }
}
