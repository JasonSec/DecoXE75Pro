package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.apps.network.manager.repo.n1;
import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import io.reactivex.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "it", "Lio/reactivex/e0;", "Lcom/tplink/apps/network/manager/repo/n1;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/manager/repo/NetworkTrait;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$findPreConnectLocalNetwork$1 extends Lambda implements l<NetworkTrait, e0<? extends n1>> {
    final /* synthetic */ TCAccountBean $account;
    final /* synthetic */ String $filterDeviceKey;
    final /* synthetic */ Map<String, GenericNetwork> $networkMap;
    final /* synthetic */ String $preferDeviceKey;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$findPreConnectLocalNetwork$1(GenericNetworkManager genericNetworkManager, TCAccountBean tCAccountBean, Map<String, GenericNetwork> map, String str, String str2) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$account = tCAccountBean;
        this.$networkMap = map;
        this.$preferDeviceKey = str;
        this.$filterDeviceKey = str2;
    }

    /* renamed from: a */
    public final e0<? extends n1> invoke(@NotNull NetworkTrait networkTrait) {
        f0.p(networkTrait, "it");
        return this.this$0.f44319d.b(new n1(this.$account, networkTrait, this.$networkMap, this.$preferDeviceKey), this.$filterDeviceKey);
    }
}
