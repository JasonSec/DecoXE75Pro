package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.a;
import com.tplink.apps.network.cloud.basic.model.device.b;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import gm.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "deviceList", "Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;", "deviceFeatures", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "a", "(Ljava/util/List;Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TCDeviceRepository$loadCloudDeviceListCache$1 extends Lambda implements p<List<? extends DeviceInfoResult>, DeviceFeatureResult, List<? extends TCGenericDevice>> {
    final /* synthetic */ TCDeviceRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCDeviceRepository$loadCloudDeviceListCache$1(TCDeviceRepository tCDeviceRepository) {
        super(2);
        this.this$0 = tCDeviceRepository;
    }

    @NotNull
    /* renamed from: a */
    public final List<TCGenericDevice> invoke(@NotNull List<? extends DeviceInfoResult> list, @NotNull DeviceFeatureResult deviceFeatureResult) {
        f0.p(list, "deviceList");
        f0.p(deviceFeatureResult, "deviceFeatures");
        Iterable<DeviceInfoResult> iterable = list;
        TCDeviceRepository tCDeviceRepository = this.this$0;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (DeviceInfoResult tCGenericDevice : iterable) {
            TCGenericDevice tCGenericDevice2 = new TCGenericDevice(tCGenericDevice, (a) null, (b) null, 6, (u) null);
            tCGenericDevice2.setFeatureInfo(tCDeviceRepository.H3(tCGenericDevice2, deviceFeatureResult.getFeatureInfo().get(tCGenericDevice2.getDeviceId())));
            arrayList.add(tCGenericDevice2);
        }
        return arrayList;
    }
}
