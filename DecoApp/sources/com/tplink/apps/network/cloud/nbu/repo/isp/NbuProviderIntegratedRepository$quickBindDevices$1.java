package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/provider/DeviceBindResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$quickBindDevices$1 extends Lambda implements l<DeviceBindStatusResult, e0<? extends DeviceBindResult>> {
    final /* synthetic */ Map<String, DeviceBindBean> $allDeviceMap;
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$quickBindDevices$1(NbuProviderIntegratedRepository nbuProviderIntegratedRepository, Map<String, ? extends DeviceBindBean> map) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
        this.$allDeviceMap = map;
    }

    /* renamed from: a */
    public final e0<? extends DeviceBindResult> invoke(@NotNull DeviceBindStatusResult deviceBindStatusResult) {
        f0.p(deviceBindStatusResult, "it");
        NbuProviderIntegratedRepository nbuProviderIntegratedRepository = this.this$0;
        Map<String, DeviceBindBean> map = this.$allDeviceMap;
        Map<String, String> report = deviceBindStatusResult.getReport();
        f0.o(report, "it.report");
        Map X2 = nbuProviderIntegratedRepository.o3(map, report);
        return X2.isEmpty() ? z.empty() : this.this$0.k0(X2, this.$allDeviceMap);
    }
}
