package com.tplink.tpm5.component.network.dpiqos.repository;

import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosInfoResult;", "it", "Lcom/tplink/apps/data/qos/dpi/model/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/network/dpiqos/repository/bo/DpiQosInfoResult;)Lcom/tplink/apps/data/qos/dpi/model/b;"}, k = 3, mv = {1, 7, 1})
final class TopoDpiQosRepository$getDpiQosInfo$1 extends Lambda implements l<DpiQosInfoResult, b> {
    final /* synthetic */ TopoDpiQosRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDpiQosRepository$getDpiQosInfo$1(TopoDpiQosRepository topoDpiQosRepository) {
        super(1);
        this.this$0 = topoDpiQosRepository;
    }

    /* renamed from: a */
    public final b invoke(@NotNull DpiQosInfoResult dpiQosInfoResult) {
        f0.p(dpiQosInfoResult, "it");
        this.this$0.f74036g = i.d(dpiQosInfoResult);
        return this.this$0.f74036g;
    }
}
