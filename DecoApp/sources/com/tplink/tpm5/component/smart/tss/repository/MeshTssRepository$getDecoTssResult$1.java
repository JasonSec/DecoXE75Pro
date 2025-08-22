package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceTssListResult;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/repository/bo/result/DeviceTssListResult;", "it", "", "Lcom/tplink/tpm5/component/quicksetup/repository/bo/DeviceTssBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/quicksetup/repository/bo/result/DeviceTssListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class MeshTssRepository$getDecoTssResult$1 extends Lambda implements l<DeviceTssListResult, List<DeviceTssBean>> {

    /* renamed from: a  reason: collision with root package name */
    public static final MeshTssRepository$getDecoTssResult$1 f79388a = new MeshTssRepository$getDecoTssResult$1();

    MeshTssRepository$getDecoTssResult$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<DeviceTssBean> invoke(@NotNull DeviceTssListResult deviceTssListResult) {
        f0.p(deviceTssListResult, "it");
        ArrayList arrayList = new ArrayList();
        Collection deviceTssResultList = deviceTssListResult.getDeviceTssResultList();
        if (!(deviceTssResultList == null || deviceTssResultList.isEmpty())) {
            for (DeviceTssListResult.DeviceTssResult deviceTssBean : deviceTssListResult.getDeviceTssResultList()) {
                arrayList.add(new DeviceTssBean(deviceTssBean));
            }
        }
        return arrayList;
    }
}
