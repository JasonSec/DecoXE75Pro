package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "it", "", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$1 extends Lambda implements l<List<TCGenericDevice>, List<? extends TCGenericDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$1 f43754a = new TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$1();

    TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<TCGenericDevice> invoke(@NotNull List<TCGenericDevice> list) {
        f0.p(list, "it");
        return CollectionsKt___CollectionsKt.Q5(list);
    }
}
