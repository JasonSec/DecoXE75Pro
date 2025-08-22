package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.b;
import com.tplink.tpm5.component.smart.client.repository.bo.result.IotTssResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/IotTssResult;", "it", "Lcom/tplink/apps/data/tss/model/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/client/repository/bo/result/IotTssResult;)Lcom/tplink/apps/data/tss/model/b;"}, k = 3, mv = {1, 7, 1})
final class TopoTssLocalRepository$getIotTssResult$1 extends Lambda implements l<IotTssResult, b> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoTssLocalRepository$getIotTssResult$1 f79393a = new TopoTssLocalRepository$getIotTssResult$1();

    TopoTssLocalRepository$getIotTssResult$1() {
        super(1);
    }

    /* renamed from: a */
    public final b invoke(@NotNull IotTssResult iotTssResult) {
        f0.p(iotTssResult, "it");
        return e.a(iotTssResult);
    }
}
