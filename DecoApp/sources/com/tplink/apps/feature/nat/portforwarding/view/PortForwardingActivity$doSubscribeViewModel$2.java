package com.tplink.apps.feature.nat.portforwarding.view;

import com.tplink.apps.data.nat.portforwarding.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class PortForwardingActivity$doSubscribeViewModel$2 extends AdaptedFunctionReference implements l<c, d1> {
    PortForwardingActivity$doSubscribeViewModel$2(Object obj) {
        super(1, obj, PortForwardingActivity.class, "handlePortForwardingListChangedEvent", "handlePortForwardingListChangedEvent(Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfoList;Ljava/lang/String;)V", 0);
    }

    public final void b(@Nullable c cVar) {
        PortForwardingActivity.G2((PortForwardingActivity) this.receiver, cVar, (String) null, 2, (Object) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((c) obj);
        return d1.f92397a;
    }
}
