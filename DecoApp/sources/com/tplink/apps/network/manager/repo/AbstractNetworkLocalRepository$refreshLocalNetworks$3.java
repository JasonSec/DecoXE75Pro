package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0000 \u0006*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0000\u0018\u00010\u00040\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$refreshLocalNetworks$3 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, k<Map<String, ? extends GenericDevice>>> {
    final /* synthetic */ String $accountKey;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$refreshLocalNetworks$3(String str) {
        super(1);
        this.$accountKey = str;
    }

    /* renamed from: a */
    public final k<Map<String, GenericDevice>> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "it");
        HashMap hashMap = new HashMap();
        Iterator it2 = new ArrayList(map.values()).iterator();
        while (it2.hasNext()) {
            TDPGenericDevice tDPGenericDevice = (TDPGenericDevice) it2.next();
            if (!tDPGenericDevice.isFactoryDefault() && tDPGenericDevice.isCloudAccountMatched(this.$accountKey)) {
                hashMap.put(tDPGenericDevice.getDeviceId(), new GenericDevice(tDPGenericDevice, (TmpGenericDevice) null, (TCGenericDevice) null, 6, (u) null));
            }
        }
        return k.f29754e.g(hashMap);
    }
}
