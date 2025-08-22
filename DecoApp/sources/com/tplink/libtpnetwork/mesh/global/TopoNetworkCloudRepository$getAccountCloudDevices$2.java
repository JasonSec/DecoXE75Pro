package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.repo.device.h0;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$getAccountCloudDevices$2 extends Lambda implements l<Boolean, e0<? extends k<Map<String, ? extends TCGenericDevice>>>> {
    final /* synthetic */ TopoNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$getAccountCloudDevices$2(TopoNetworkCloudRepository topoNetworkCloudRepository) {
        super(1);
        this.this$0 = topoNetworkCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final k c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends k<Map<String, TCGenericDevice>>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        if (!bool.booleanValue()) {
            return z.empty();
        }
        h0 y02 = this.this$0.f44435d;
        f0.n(y02, "null cannot be cast to non-null type com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository");
        return ((TCDeviceRepository) y02).y4().map(new d0(AnonymousClass1.f56198a));
    }
}
