package com.tplink.apps.network.manager.repo;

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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "deviceMap", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$getLocalMeshDevice$6 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, Map<String, ? extends GenericDevice>> {
    final /* synthetic */ String $accountKey;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$getLocalMeshDevice$6(String str) {
        super(1);
        this.$accountKey = str;
    }

    /* renamed from: a */
    public final Map<String, GenericDevice> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "deviceMap");
        HashMap hashMap = new HashMap();
        Iterator it2 = new ArrayList(map.values()).iterator();
        while (it2.hasNext()) {
            TDPGenericDevice tDPGenericDevice = (TDPGenericDevice) it2.next();
            if (!tDPGenericDevice.isFactoryDefault() && tDPGenericDevice.isCloudAccountMatched(this.$accountKey)) {
                hashMap.put(tDPGenericDevice.getDeviceId(), new GenericDevice(tDPGenericDevice, (TmpGenericDevice) null, (TCGenericDevice) null, 6, (u) null));
            }
        }
        return hashMap;
    }
}
