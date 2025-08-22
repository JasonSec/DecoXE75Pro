package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.p;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00060\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "localNetworkResource", "cloudNetworkResource", "", "a", "(Lcom/tplink/apps/extensions/resource/k;Lcom/tplink/apps/extensions/resource/k;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$fetchAccountNetwork$1 extends Lambda implements p<k<Map<String, GenericNetwork>>, k<Map<String, GenericNetwork>>, k<Map<String, ? extends GenericNetwork>>> {
    final /* synthetic */ HashMap<String, GenericNetwork> $accountNetworkMap;
    final /* synthetic */ boolean $checkDeviceMore;
    final /* synthetic */ HashMap<String, GenericNetwork> $unspecifiedLocalNetworkMap;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$fetchAccountNetwork$1(GenericNetworkManager genericNetworkManager, HashMap<String, GenericNetwork> hashMap, HashMap<String, GenericNetwork> hashMap2, boolean z10) {
        super(2);
        this.this$0 = genericNetworkManager;
        this.$accountNetworkMap = hashMap;
        this.$unspecifiedLocalNetworkMap = hashMap2;
        this.$checkDeviceMore = z10;
    }

    @NotNull
    /* renamed from: a */
    public final k<Map<String, GenericNetwork>> invoke(@NotNull k<Map<String, GenericNetwork>> kVar, @NotNull k<Map<String, GenericNetwork>> kVar2) {
        f0.p(kVar, "localNetworkResource");
        f0.p(kVar2, "cloudNetworkResource");
        this.this$0.f44319d.c(kVar, kVar2, this.$accountNetworkMap, this.$unspecifiedLocalNetworkMap);
        this.this$0.f44328m.putAll(this.$accountNetworkMap);
        Map c10 = kVar2.c();
        boolean z10 = false;
        if (c10 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : c10.entrySet()) {
                if (((GenericNetwork) entry.getValue()).k() <= 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            GenericNetworkManager genericNetworkManager = this.this$0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                GenericNetwork genericNetwork = (GenericNetwork) genericNetworkManager.f44328m.get(entry2.getKey());
                GenericDevice p10 = genericNetwork != null ? genericNetwork.p() : null;
                if ((p10 != null && p10.hasCloudData()) && !p10.hasTdpData()) {
                    genericNetworkManager.f44328m.remove(entry2.getKey());
                }
            }
        }
        if (this.$checkDeviceMore && !kVar2.i() && kVar2.h()) {
            Map c11 = kVar2.c();
            if (c11 != null && (!c11.isEmpty())) {
                z10 = true;
            }
            if (z10) {
                return k.f29754e.b(this.$accountNetworkMap, new NetworkConnectException(4, (String) null, (Object) null, 6, (u) null));
            }
        }
        return (!kVar2.g() || !kVar.j()) ? (kVar2.j() || (kVar2.i() && (this.$accountNetworkMap.isEmpty() ^ true))) ? k.f29754e.h(this.$accountNetworkMap, kVar.j()) : k.f29754e.e(this.$accountNetworkMap) : k.f29754e.b(this.$accountNetworkMap, kVar2.d());
    }
}
