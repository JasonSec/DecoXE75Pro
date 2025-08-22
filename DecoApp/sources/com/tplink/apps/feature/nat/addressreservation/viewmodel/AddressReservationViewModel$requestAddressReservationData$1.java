package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import s5.b;
import s5.d;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ls5/d;", "itemList", "Ls5/b;", "dhcpIpRange", "a", "(Ls5/d;Ls5/b;)Ls5/d;"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$requestAddressReservationData$1 extends Lambda implements p<d, b, d> {
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$requestAddressReservationData$1(AddressReservationViewModel addressReservationViewModel) {
        super(2);
        this.this$0 = addressReservationViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final d invoke(@NotNull d dVar, @NotNull b bVar) {
        f0.p(dVar, "itemList");
        f0.p(bVar, "dhcpIpRange");
        this.this$0.r0(bVar);
        return dVar;
    }
}
