package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceTssLocalResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/repository/bo/result/DeviceTssLocalResult;", "it", "", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/quicksetup/repository/bo/result/DeviceTssLocalResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoTssLocalRepository$getTssDevices$1 extends Lambda implements l<DeviceTssLocalResult, List<String>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoTssLocalRepository$getTssDevices$1 f79394a = new TopoTssLocalRepository$getTssDevices$1();

    TopoTssLocalRepository$getTssDevices$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<String> invoke(@NotNull DeviceTssLocalResult deviceTssLocalResult) {
        f0.p(deviceTssLocalResult, "it");
        return deviceTssLocalResult.getTssReport();
    }
}
