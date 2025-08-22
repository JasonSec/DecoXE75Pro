package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.DeviceBindBean;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "throwable", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$bindDevices$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ Map<String, DeviceBindBean> $bindDeviceMap;
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$bindDevices$3(NbuProviderIntegratedRepository nbuProviderIntegratedRepository, Map<String, ? extends DeviceBindBean> map) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
        this.$bindDeviceMap = map;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        this.this$0.I3(this.$bindDeviceMap);
        this.this$0.B3(th2);
    }
}
