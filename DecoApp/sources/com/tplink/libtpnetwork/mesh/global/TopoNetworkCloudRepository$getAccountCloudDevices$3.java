package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u000622\u0010\u0005\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001 \u0004*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$getAccountCloudDevices$3 extends Lambda implements l<k<Map<String, ? extends TCGenericDevice>>, d1> {
    final /* synthetic */ ArrayList<TCGenericDevice> $tcDeviceBeans;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$getAccountCloudDevices$3(ArrayList<TCGenericDevice> arrayList) {
        super(1);
        this.$tcDeviceBeans = arrayList;
    }

    public final void a(k<Map<String, TCGenericDevice>> kVar) {
        ArrayList<TCGenericDevice> arrayList = this.$tcDeviceBeans;
        Map c10 = kVar.c();
        if (c10 != null) {
            ArrayList arrayList2 = new ArrayList(c10.size());
            for (Map.Entry value : c10.entrySet()) {
                arrayList2.add((TCGenericDevice) value.getValue());
            }
            arrayList.addAll(arrayList2);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
