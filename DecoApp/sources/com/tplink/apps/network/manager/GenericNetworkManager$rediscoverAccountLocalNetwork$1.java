package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$rediscoverAccountLocalNetwork$1 extends Lambda implements l<Map<String, GenericNetwork>, g> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$rediscoverAccountLocalNetwork$1(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Map<String, GenericNetwork> map) {
        f0.p(map, "it");
        for (Map.Entry next : map.entrySet()) {
            GenericNetwork genericNetwork = (GenericNetwork) next.getValue();
            GenericNetwork genericNetwork2 = (GenericNetwork) this.this$0.f44328m.get((String) next.getKey());
            if (genericNetwork2 != null) {
                genericNetwork2.c0(genericNetwork);
            }
        }
        if (this.this$0.f44330o != null) {
            GenericNetworkManager genericNetworkManager = this.this$0;
            a N3 = genericNetworkManager.f44330o;
            f0.m(N3);
            genericNetworkManager.h5(N3).h();
        }
        return io.reactivex.a.w();
    }
}
