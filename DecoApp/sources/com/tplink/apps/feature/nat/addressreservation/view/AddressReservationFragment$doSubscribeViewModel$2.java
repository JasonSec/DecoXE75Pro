package com.tplink.apps.feature.nat.addressreservation.view;

import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;
import s5.c;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddressReservationFragment$doSubscribeViewModel$2 extends FunctionReferenceImpl implements l<ArrayList<c>, d1> {
    AddressReservationFragment$doSubscribeViewModel$2(Object obj) {
        super(1, obj, AddressReservationFragment.class, "handleReservationListChanged", "handleReservationListChanged(Ljava/util/ArrayList;)V", 0);
    }

    public final void i(@Nullable ArrayList<c> arrayList) {
        ((AddressReservationFragment) this.receiver).O1(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((ArrayList) obj);
        return d1.f92397a;
    }
}
