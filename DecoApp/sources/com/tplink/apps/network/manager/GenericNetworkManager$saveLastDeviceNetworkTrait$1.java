package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.tpm5.component.analysis.a;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import rd.b;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "kotlin.jvm.PlatformType", "map", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$saveLastDeviceNetworkTrait$1 extends Lambda implements l<Map<String, NetworkTrait>, d1> {
    final /* synthetic */ GenericNetwork $network;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$saveLastDeviceNetworkTrait$1(GenericNetwork genericNetwork, GenericNetworkManager genericNetworkManager) {
        super(1);
        this.$network = genericNetwork;
        this.this$0 = genericNetworkManager;
    }

    public final void a(Map<String, NetworkTrait> map) {
        String H = this.$network.H();
        String str = "";
        if (H == null) {
            H = str;
        }
        String w10 = this.$network.w();
        if (w10 != null) {
            str = w10;
        }
        NetworkTrait networkTrait = new NetworkTrait(H, str);
        TCAccountBean d10 = this.this$0.mAccountContext.d();
        String cloudUserName = d10.getCloudUserName();
        if (!(cloudUserName == null || cloudUserName.length() == 0)) {
            f0.o(map, a.c.f59462w);
            String cloudUserName2 = d10.getCloudUserName();
            f0.o(cloudUserName2, "account.cloudUserName");
            map.put(cloudUserName2, networkTrait);
        }
        this.this$0.u2(GenericNetworkManager.f44314r.a(), b.a().z(map));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
