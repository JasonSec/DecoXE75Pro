package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.tpm5.component.analysis.a;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "map", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lcom/tplink/apps/network/manager/repo/NetworkTrait;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$getLastDeviceNetworkTraitData$2 extends Lambda implements l<Map<String, NetworkTrait>, NetworkTrait> {
    final /* synthetic */ String $cloudUserName;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$getLastDeviceNetworkTraitData$2(String str) {
        super(1);
        this.$cloudUserName = str;
    }

    /* renamed from: a */
    public final NetworkTrait invoke(@NotNull Map<String, NetworkTrait> map) {
        f0.p(map, a.c.f59462w);
        NetworkTrait networkTrait = map.get(this.$cloudUserName);
        return networkTrait == null ? new NetworkTrait("", "") : networkTrait;
    }
}
