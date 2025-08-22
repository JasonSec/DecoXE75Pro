package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/provider/DeviceBindResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/provider/DeviceBindResult;)V"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$bindDevices$2 extends Lambda implements l<DeviceBindResult, d1> {
    final /* synthetic */ Map<String, DeviceBindBean> $bindDeviceMap;
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$bindDevices$2(NbuProviderIntegratedRepository nbuProviderIntegratedRepository, Map<String, ? extends DeviceBindBean> map) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
        this.$bindDeviceMap = map;
    }

    public final void a(DeviceBindResult deviceBindResult) {
        this.this$0.K3(this.$bindDeviceMap);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DeviceBindResult) obj);
        return d1.f92397a;
    }
}
