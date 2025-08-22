package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0005*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00012\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Pair;", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "", "it", "kotlin.jvm.PlatformType", "a", "(Lkotlin/Pair;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$1 extends Lambda implements l<Pair<? extends List<TCGenericDevice>, ? extends Integer>, List<TCGenericDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$1 f43759a = new TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$1();

    TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<TCGenericDevice> invoke(@NotNull Pair<? extends List<TCGenericDevice>, Integer> pair) {
        f0.p(pair, "it");
        return (List) pair.getFirst();
    }
}
