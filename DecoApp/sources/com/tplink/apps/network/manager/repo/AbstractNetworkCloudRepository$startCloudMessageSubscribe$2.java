package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "deviceToken", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$startCloudMessageSubscribe$2 extends Lambda implements l<String, g> {
    final /* synthetic */ List<TCGenericDevice> $tcMeshDeviceBeans;
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$startCloudMessageSubscribe$2(AbstractNetworkCloudRepository abstractNetworkCloudRepository, List<TCGenericDevice> list) {
        super(1);
        this.this$0 = abstractNetworkCloudRepository;
        this.$tcMeshDeviceBeans = list;
    }

    /* renamed from: a */
    public final g invoke(@NotNull String str) {
        f0.p(str, "deviceToken");
        return this.this$0.o0(str, this.$tcMeshDeviceBeans);
    }
}
