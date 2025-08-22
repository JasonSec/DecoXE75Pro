package com.tplink.apps.feature.nat.addressreservation.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddressReservationActivity$doSubscribeViewModel$1 extends FunctionReferenceImpl implements l<Integer, d1> {
    AddressReservationActivity$doSubscribeViewModel$1(Object obj) {
        super(1, obj, AddressReservationActivity.class, "handleShowResult", "handleShowResult(Ljava/lang/Integer;)V", 0);
    }

    public final void i(@Nullable Integer num) {
        ((AddressReservationActivity) this.receiver).q2(num);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Integer) obj);
        return d1.f92397a;
    }
}
