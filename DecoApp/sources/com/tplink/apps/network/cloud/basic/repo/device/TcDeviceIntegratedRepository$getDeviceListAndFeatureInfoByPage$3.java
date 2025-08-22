package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/tplink/cloud/bean/device/result/DeviceListPageResult;", "result", "Lio/reactivex/e0;", "Lkotlin/Pair;", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/cloud/bean/device/result/DeviceListPageResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$3 extends Lambda implements l<DeviceListPageResult, e0<? extends Pair<? extends List<TCGenericDevice>, ? extends Integer>>> {
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$3(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
    }

    /* access modifiers changed from: private */
    public static final List d(List list, List list2) {
        f0.p(list, "before");
        f0.p(list2, "current");
        list2.addAll(list);
        return list2;
    }

    /* access modifiers changed from: private */
    public static final Pair invoke$lambda$1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Pair) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends Pair<List<TCGenericDevice>, Integer>> invoke(@NotNull final DeviceListPageResult deviceListPageResult) {
        f0.p(deviceListPageResult, "result");
        HashMap hashMap = new HashMap();
        TcDeviceIntegratedRepository tcDeviceIntegratedRepository = this.this$0;
        List<DeviceInfoResult> deviceList = deviceListPageResult.getDeviceList();
        f0.o(deviceList, "result.deviceList");
        Map a32 = tcDeviceIntegratedRepository.v3(deviceList, hashMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : a32.entrySet()) {
            List list = (List) entry.getValue();
            TcDeviceIntegratedRepository tcDeviceIntegratedRepository2 = this.this$0;
            String cloudUserName = tcDeviceIntegratedRepository2.mAccountContext.d().getCloudUserName();
            f0.o(cloudUserName, "mAccountContext.account.cloudUserName");
            List list2 = (List) hashMap.get((Pair) entry.getKey());
            if (list2 == null) {
                list2 = new ArrayList();
            }
            z subscribeOn = tcDeviceIntegratedRepository2.I3(list, cloudUserName, list2).subscribeOn(b.d());
            f0.o(subscribeOn, "getDeviceFeatureInfo(\n  …scribeOn(Schedulers.io())");
            arrayList.add(subscribeOn);
        }
        return z.mergeDelayError(arrayList).reduce(new f0()).N1().defaultIfEmpty(new ArrayList()).map(new g0(new l<List<TCGenericDevice>, Pair<? extends List<TCGenericDevice>, ? extends Integer>>() {
            /* renamed from: a */
            public final Pair<List<TCGenericDevice>, Integer> invoke(@NotNull List<TCGenericDevice> list) {
                f0.p(list, "list");
                return new Pair<>(list, Integer.valueOf(deviceListPageResult.getTotalNum()));
            }
        }));
    }
}
