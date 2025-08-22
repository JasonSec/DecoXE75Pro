package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.n1;
import gm.l;
import io.reactivex.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00000\u0000 \u0007* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00000\u0000\u0018\u00010\u00050\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "mapResource", "Lio/reactivex/e0;", "Lcom/tplink/apps/network/manager/repo/n1;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectTargetNetwork$1 extends Lambda implements l<k<Map<String, ? extends GenericNetwork>>, e0<? extends k<n1>>> {
    final /* synthetic */ String $targetDeviceId;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectTargetNetwork$1(GenericNetworkManager genericNetworkManager, String str) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$targetDeviceId = str;
    }

    /* renamed from: a */
    public final e0<? extends k<n1>> invoke(@NotNull k<Map<String, GenericNetwork>> kVar) {
        f0.p(kVar, "mapResource");
        return this.this$0.Q4(kVar, this.$targetDeviceId);
    }
}
