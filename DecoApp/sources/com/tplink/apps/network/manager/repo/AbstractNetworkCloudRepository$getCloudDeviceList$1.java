package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "it", "", "a", "(Lcom/tplink/apps/extensions/resource/k;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getCloudDeviceList$1 extends Lambda implements l<k<Map<String, ? extends TCGenericDevice>>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractNetworkCloudRepository$getCloudDeviceList$1 f44443a = new AbstractNetworkCloudRepository$getCloudDeviceList$1();

    AbstractNetworkCloudRepository$getCloudDeviceList$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull k<Map<String, TCGenericDevice>> kVar) {
        f0.p(kVar, "it");
        Map c10 = kVar.c();
        if (!(c10 == null || c10.isEmpty())) {
            return Boolean.TRUE;
        }
        throw new NetworkConnectException(5, (String) null, (Object) null, 6, (u) null);
    }
}
