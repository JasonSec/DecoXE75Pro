package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.DeviceComponentResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001aZ\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003 \u0006*,\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/nbu/bean/homecare/DeviceComponentResult;", "result", "Lio/reactivex/e0;", "", "", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/DeviceComponentResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$getDeviceComponents$1 extends Lambda implements l<DeviceComponentResult, e0<? extends Map<String, ? extends Integer>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuHomeCareIntegratedRepository$getDeviceComponents$1 f43973a = new NbuHomeCareIntegratedRepository$getDeviceComponents$1();

    NbuHomeCareIntegratedRepository$getDeviceComponents$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends Map<String, Integer>> invoke(@NotNull DeviceComponentResult deviceComponentResult) {
        f0.p(deviceComponentResult, "result");
        HashMap hashMap = new HashMap();
        List<DeviceComponentResult.DeviceComponent> componentList = deviceComponentResult.getComponentList();
        f0.o(componentList, "result.componentList");
        Iterable<DeviceComponentResult.DeviceComponent> iterable = componentList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (DeviceComponentResult.DeviceComponent deviceComponent : iterable) {
            arrayList.add((Integer) hashMap.put(deviceComponent.getId(), Integer.valueOf(deviceComponent.getVersion())));
        }
        return z.just(u0.D0(hashMap));
    }
}
