package com.tplink.apps.feature.nat.portforwarding.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class PortForwardingActivity$doSubscribeViewModel$3 extends FunctionReferenceImpl implements l<String, d1> {
    PortForwardingActivity$doSubscribeViewModel$3(Object obj) {
        super(1, obj, PortForwardingActivity.class, "handleDeletePortForwardingInfoEvent", "handleDeletePortForwardingInfoEvent(Ljava/lang/String;)V", 0);
    }

    public final void i(@Nullable String str) {
        ((PortForwardingActivity) this.receiver).D2(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((String) obj);
        return d1.f92397a;
    }
}
