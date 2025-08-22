package com.tplink.apps.feature.nat.addressreservation.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddressReservationFragment$doSubscribeViewModel$1 extends FunctionReferenceImpl implements l<Boolean, d1> {
    AddressReservationFragment$doSubscribeViewModel$1(Object obj) {
        super(1, obj, AddressReservationFragment.class, "handleGetReservationListEvent", "handleGetReservationListEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((AddressReservationFragment) this.receiver).N1(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
