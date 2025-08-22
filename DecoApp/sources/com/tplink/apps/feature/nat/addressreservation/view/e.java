package com.tplink.apps.feature.nat.addressreservation.view;

import android.content.DialogInterface;
import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;

public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddressReservationFragment f32413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpReservationItem f32414b;

    public /* synthetic */ e(AddressReservationFragment addressReservationFragment, IpReservationItem ipReservationItem) {
        this.f32413a = addressReservationFragment;
        this.f32414b = ipReservationItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        AddressReservationFragment.c2(this.f32413a, this.f32414b, dialogInterface, i10);
    }
}
