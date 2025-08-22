package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "Lcom/tplink/apps/network/manager/context/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;)Lcom/tplink/apps/network/manager/context/a;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$localConnectSpecifiedDevice$1 extends Lambda implements l<TDPGenericDevice, a> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$localConnectSpecifiedDevice$1(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    /* renamed from: a */
    public final a invoke(@NotNull TDPGenericDevice tDPGenericDevice) {
        f0.p(tDPGenericDevice, "it");
        return this.this$0.H4(tDPGenericDevice);
    }
}
