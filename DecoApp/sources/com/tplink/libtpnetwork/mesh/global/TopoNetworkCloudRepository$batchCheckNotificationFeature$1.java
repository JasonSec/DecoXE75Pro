package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.p;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "", "connectionAlertStateMap", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "devices", "a", "(Ljava/util/Map;Ljava/util/List;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$batchCheckNotificationFeature$1 extends Lambda implements p<Map<String, ? extends Boolean>, List<? extends TCGenericDevice>, Map<String, ? extends Boolean>> {
    final /* synthetic */ TopoNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$batchCheckNotificationFeature$1(TopoNetworkCloudRepository topoNetworkCloudRepository) {
        super(2);
        this.this$0 = topoNetworkCloudRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, Boolean> invoke(@NotNull Map<String, Boolean> map, @NotNull List<TCGenericDevice> list) {
        f0.p(map, "connectionAlertStateMap");
        f0.p(list, "devices");
        return this.this$0.I0(u0.J0(map), list);
    }
}
