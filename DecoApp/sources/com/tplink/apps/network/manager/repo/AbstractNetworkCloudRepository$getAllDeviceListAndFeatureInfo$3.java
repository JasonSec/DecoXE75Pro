package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "it", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$3 extends Lambda implements l<List<TCGenericDevice>, k<Map<String, GenericNetwork>>> {
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$3(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        super(1);
        this.this$0 = abstractNetworkCloudRepository;
    }

    /* renamed from: a */
    public final k<Map<String, GenericNetwork>> invoke(@NotNull List<TCGenericDevice> list) {
        f0.p(list, "it");
        return k.f29754e.g(this.this$0.a0(list));
    }
}
