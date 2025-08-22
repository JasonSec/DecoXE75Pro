package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import gm.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "deviceList", "Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;", "deviceFeatures", "Lkotlin/d1;", "a", "(Ljava/util/List;Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;)V"}, k = 3, mv = {1, 7, 1})
final class TCDeviceRepository$removeCloudDeviceCache$1 extends Lambda implements p<List<? extends DeviceInfoResult>, DeviceFeatureResult, d1> {
    final /* synthetic */ List<String> $deviceIds;
    final /* synthetic */ TCDeviceRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCDeviceRepository$removeCloudDeviceCache$1(List<String> list, TCDeviceRepository tCDeviceRepository) {
        super(2);
        this.$deviceIds = list;
        this.this$0 = tCDeviceRepository;
    }

    public final void a(@NotNull List<? extends DeviceInfoResult> list, @NotNull DeviceFeatureResult deviceFeatureResult) {
        f0.p(list, "deviceList");
        f0.p(deviceFeatureResult, "deviceFeatures");
        Iterable iterable = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(iterable, 10)), 16));
        for (Object next : iterable) {
            linkedHashMap.put(((DeviceInfoResult) next).getDeviceId(), next);
        }
        HashMap hashMap = new HashMap(linkedHashMap);
        for (String str : this.$deviceIds) {
            hashMap.remove(str);
            deviceFeatureResult.getFeatureInfo().remove(str);
        }
        ArrayList arrayList = new ArrayList(hashMap.values());
        TCDeviceRepository tCDeviceRepository = this.this$0;
        tCDeviceRepository.s2(tCDeviceRepository.mAccountContext.d().getCloudUserName(), "module_cloud_devices", "device_list_info", arrayList);
        TCDeviceRepository tCDeviceRepository2 = this.this$0;
        tCDeviceRepository2.s2(tCDeviceRepository2.mAccountContext.d().getCloudUserName(), "module_cloud_devices", "device_feature", deviceFeatureResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((List) obj, (DeviceFeatureResult) obj2);
        return d1.f92397a;
    }
}
