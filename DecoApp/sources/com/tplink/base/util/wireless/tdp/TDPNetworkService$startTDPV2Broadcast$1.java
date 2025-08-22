package com.tplink.base.util.wireless.tdp;

import com.tplink.base.util.wireless.tdp.bean.TDPGenericDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice;
import gm.l;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "it", "Lcom/tplink/base/util/wireless/tdp/bean/TDPJsonDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startTDPV2Broadcast$1 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, Map<String, ? extends TDPJsonDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$startTDPV2Broadcast$1 f45847a = new TDPNetworkService$startTDPV2Broadcast$1();

    TDPNetworkService$startTDPV2Broadcast$1() {
        super(1);
    }

    /* renamed from: a */
    public final Map<String, TDPJsonDevice> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "it");
        HashMap hashMap = new HashMap();
        for (TDPGenericDevice tDPGenericDevice : map.values()) {
            if (tDPGenericDevice instanceof TDPJsonDevice) {
                hashMap.put(tDPGenericDevice.getDeviceId(), tDPGenericDevice);
            }
        }
        return hashMap;
    }
}
