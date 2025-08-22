package com.tplink.tpm5.component.more.vpn.view.server.config;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VPNBaseFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<Integer, d1> {
    VPNBaseFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, VPNBaseFragment.class, "handleEditEvent", "handleEditEvent(Ljava/lang/Integer;)V", 0);
    }

    public final void i(@Nullable Integer num) {
        ((VPNBaseFragment) this.receiver).E3(num);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Integer) obj);
        return d1.f92397a;
    }
}
