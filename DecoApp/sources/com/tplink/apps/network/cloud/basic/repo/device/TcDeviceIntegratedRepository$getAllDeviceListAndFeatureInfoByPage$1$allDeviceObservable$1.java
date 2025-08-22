package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1$allDeviceObservable$1 extends Lambda implements l<List<TCGenericDevice>, d1> {
    final /* synthetic */ Pair<List<TCGenericDevice>, Integer> $firstPageDeviceData;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1$allDeviceObservable$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, Pair<? extends List<TCGenericDevice>, Integer> pair) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$firstPageDeviceData = pair;
    }

    public final void a(List<TCGenericDevice> list) {
        this.this$0.g4().clear();
        this.this$0.g4().addAll(this.$firstPageDeviceData.getFirst());
        List<TCGenericDevice> g42 = this.this$0.g4();
        f0.o(list, "it");
        g42.addAll(list);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
