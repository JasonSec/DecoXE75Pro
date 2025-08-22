package com.tplink.apps.feature.nat.upnp.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class UPnPActivity$doSubscribeViewModel$4 extends FunctionReferenceImpl implements l<Boolean, d1> {
    UPnPActivity$doSubscribeViewModel$4(Object obj) {
        super(1, obj, UPnPActivity.class, "handleNatStatusGetEvent", "handleNatStatusGetEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((UPnPActivity) this.receiver).D2(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
