package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import xd.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/manager/model/GenericNetwork;", "network", "", "a", "(Lcom/tplink/apps/network/manager/model/GenericNetwork;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectLocalNetworkOnly$5 extends Lambda implements l<GenericNetwork, Boolean> {
    final /* synthetic */ String $filterDeviceKey;
    final /* synthetic */ String $targetDeviceKey;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectLocalNetworkOnly$5(String str, GenericNetworkManager genericNetworkManager, String str2) {
        super(1);
        this.$targetDeviceKey = str;
        this.this$0 = genericNetworkManager;
        this.$filterDeviceKey = str2;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "network");
        String w10 = genericNetwork.w();
        boolean z10 = false;
        if ((b.i(this.$targetDeviceKey) || f0.g(this.$targetDeviceKey, w10)) && !f0.g(this.this$0.f44325j.get(), genericNetwork) && genericNetwork.U(this.this$0.mAccountContext.d()) && !b.a(w10, this.$filterDeviceKey)) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
