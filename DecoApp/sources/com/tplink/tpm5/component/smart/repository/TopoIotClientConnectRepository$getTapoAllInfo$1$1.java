package com.tplink.tpm5.component.smart.repository;

import android.text.TextUtils;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.data.iot.onboarding.model.i;
import com.tplink.apps.data.iot.onboarding.model.j;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.bean.common.LocalIoTBaseDevice;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/network/tapo/bean/common/IoTDataWrapper;", "Lcom/tplink/apps/network/tapo/bean/common/LocalIoTBaseDevice;", "kotlin.jvm.PlatformType", "dataWrapper", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "invoke", "(Lcom/tplink/apps/network/tapo/bean/common/IoTDataWrapper;)Lio/reactivex/e0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getTapoAllInfo$1$1 extends Lambda implements l<IoTDataWrapper<LocalIoTBaseDevice>, e0<? extends i>> {
    final /* synthetic */ j $request;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getTapoAllInfo$1$1(TopoIotClientConnectRepository topoIotClientConnectRepository, j jVar) {
        super(1);
        this.this$0 = topoIotClientConnectRepository;
        this.$request = jVar;
    }

    public final e0<? extends i> invoke(@NotNull IoTDataWrapper<LocalIoTBaseDevice> ioTDataWrapper) {
        f0.p(ioTDataWrapper, "dataWrapper");
        if (ioTDataWrapper.getData() != null) {
            LocalIoTBaseDevice data = ioTDataWrapper.getData();
            f0.m(data);
            if (!TextUtils.isEmpty(data.getDeviceId())) {
                return this.this$0.j0(this.$request.f(), this.$request.e());
            }
        }
        return z.error((Throwable) new IoTOnboardingException(1));
    }
}
