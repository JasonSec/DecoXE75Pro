package com.tplink.tpm5.component.smart.repository;

import c5.d;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceStatus;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceStatus;", "it", "Lio/reactivex/e0;", "Lc5/d;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceStatus;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTManagementRepository$scanIotClientForLocal$3 extends Lambda implements l<IotDeviceStatus, e0<? extends d>> {
    final /* synthetic */ TopoIoTManagementRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIoTManagementRepository$scanIotClientForLocal$3(TopoIoTManagementRepository topoIoTManagementRepository) {
        super(1);
        this.this$0 = topoIoTManagementRepository;
    }

    /* renamed from: a */
    public final e0<? extends d> invoke(@NotNull IotDeviceStatus iotDeviceStatus) {
        f0.p(iotDeviceStatus, "it");
        List<IotClientBean> N = this.this$0.X().N();
        f0.o(N, "meshIoTDeviceRepository.getFoundIotDeviceList()");
        int size = N.size();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (IotClientBean next : N) {
            if (next.needUpdateIoTFirmware()) {
                arrayList.add(next);
            } else {
                i10++;
            }
        }
        if (i10 == size) {
            return z.just(x.b(iotDeviceStatus));
        }
        if (arrayList.size() == size) {
            return z.error((Throwable) new IoTOnboardingException(2, (String) null));
        }
        if (N instanceof ArrayList) {
            ((ArrayList) N).removeAll(arrayList);
        }
        return z.just(x.b(iotDeviceStatus));
    }
}
