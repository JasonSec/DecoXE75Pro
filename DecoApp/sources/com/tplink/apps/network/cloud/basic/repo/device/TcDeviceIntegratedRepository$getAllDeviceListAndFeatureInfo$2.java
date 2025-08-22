package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0006*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$2 extends Lambda implements l<k<Map<String, ? extends TCGenericDevice>>, List<TCGenericDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$2 f43755a = new TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$2();

    TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$2() {
        super(1);
    }

    /* renamed from: a */
    public final List<TCGenericDevice> invoke(@NotNull k<Map<String, TCGenericDevice>> kVar) {
        f0.p(kVar, "it");
        Map c10 = kVar.c();
        if (c10 != null) {
            ArrayList arrayList = new ArrayList(c10.size());
            for (Map.Entry value : c10.entrySet()) {
                arrayList.add((TCGenericDevice) value.getValue());
            }
            List<TCGenericDevice> T5 = CollectionsKt___CollectionsKt.T5(arrayList);
            if (T5 != null) {
                return T5;
            }
        }
        return new ArrayList();
    }
}
