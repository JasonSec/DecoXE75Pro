package com.tplink.apps.feature.nat.addressreservation.view;

import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddressReservationFragment$doSubscribeViewModel$3 extends FunctionReferenceImpl implements l<ArrayList<IpReservationItem>, d1> {
    AddressReservationFragment$doSubscribeViewModel$3(Object obj) {
        super(1, obj, AddressReservationFragment.class, "handleReservationMixedListChanged", "handleReservationMixedListChanged(Ljava/util/ArrayList;)V", 0);
    }

    public final void i(@Nullable ArrayList<IpReservationItem> arrayList) {
        ((AddressReservationFragment) this.receiver).P1(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((ArrayList) obj);
        return d1.f92397a;
    }
}
