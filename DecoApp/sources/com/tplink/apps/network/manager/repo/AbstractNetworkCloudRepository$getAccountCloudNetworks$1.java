package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00000\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "it", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAccountCloudNetworks$1 extends Lambda implements l<k<Map<String, ? extends TCGenericDevice>>, k<Map<String, GenericNetwork>>> {
    final /* synthetic */ HashSet<String> $obsoleteCloudDeviceIds;
    final /* synthetic */ HashMap<String, TCGenericDevice> $tcDeviceBeans;
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$getAccountCloudNetworks$1(HashSet<String> hashSet, HashMap<String, TCGenericDevice> hashMap, AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        super(1);
        this.$obsoleteCloudDeviceIds = hashSet;
        this.$tcDeviceBeans = hashMap;
        this.this$0 = abstractNetworkCloudRepository;
    }

    /* renamed from: a */
    public final k<Map<String, GenericNetwork>> invoke(@NotNull k<Map<String, TCGenericDevice>> kVar) {
        Set set;
        Collection collection;
        f0.p(kVar, "it");
        if (!kVar.h() || !kVar.i()) {
            HashSet<String> hashSet = this.$obsoleteCloudDeviceIds;
            Map c10 = kVar.c();
            if (c10 == null || (set = c10.keySet()) == null) {
                set = f1.k();
            }
            hashSet.removeAll(CollectionsKt___CollectionsKt.V5(set));
        } else {
            HashSet<String> hashSet2 = this.$obsoleteCloudDeviceIds;
            Map c11 = kVar.c();
            if (c11 == null || (collection = c11.keySet()) == null) {
                collection = CollectionsKt__CollectionsKt.F();
            }
            hashSet2.addAll(collection);
        }
        HashMap<String, TCGenericDevice> hashMap = this.$tcDeviceBeans;
        Map c12 = kVar.c();
        if (c12 == null) {
            c12 = u0.z();
        }
        hashMap.putAll(c12);
        if (kVar.h()) {
            Map c13 = kVar.c();
            if (c13 == null || c13.isEmpty()) {
                return k.f29754e.e(new HashMap());
            }
        }
        if (kVar.h()) {
            k.a aVar = k.f29754e;
            AbstractNetworkCloudRepository abstractNetworkCloudRepository = this.this$0;
            Collection<TCGenericDevice> values = this.$tcDeviceBeans.values();
            f0.o(values, "tcDeviceBeans.values");
            return aVar.f(abstractNetworkCloudRepository.a0(CollectionsKt___CollectionsKt.Q5(values)), kVar.i());
        }
        AbstractNetworkCloudRepository abstractNetworkCloudRepository2 = this.this$0;
        Collection<TCGenericDevice> values2 = this.$tcDeviceBeans.values();
        f0.o(values2, "tcDeviceBeans.values");
        HashSet<String> hashSet3 = this.$obsoleteCloudDeviceIds;
        ArrayList arrayList = new ArrayList();
        for (Object next : values2) {
            if (!hashSet3.contains(((TCGenericDevice) next).getDeviceIdMd5())) {
                arrayList.add(next);
            }
        }
        Map E = abstractNetworkCloudRepository2.a0(arrayList);
        HashSet<String> hashSet4 = this.$obsoleteCloudDeviceIds;
        HashMap<String, TCGenericDevice> hashMap2 = this.$tcDeviceBeans;
        for (String str : hashSet4) {
            GenericDevice genericDevice = new GenericDevice((TDPGenericDevice) null, (TmpGenericDevice) null, hashMap2.get(str), 3, (u) null);
            E.put(genericDevice.getDeviceIdMd5() + genericDevice.getGroupIdMD5(), new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null));
        }
        return k.f29754e.g(E);
    }
}
