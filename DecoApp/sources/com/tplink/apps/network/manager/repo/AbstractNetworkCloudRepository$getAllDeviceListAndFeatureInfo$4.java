package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.define.CloudException;
import gm.l;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003 \u0006*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "throwable", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$4 extends Lambda implements l<Throwable, k<Map<String, GenericNetwork>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$4 f44442a = new AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$4();

    AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$4() {
        super(1);
    }

    /* renamed from: a */
    public final k<Map<String, GenericNetwork>> invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        if (!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -20651) {
            return k.f29754e.b(new HashMap(), th2);
        }
        throw th2;
    }
}
