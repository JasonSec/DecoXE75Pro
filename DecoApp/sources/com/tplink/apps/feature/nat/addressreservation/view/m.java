package com.tplink.apps.feature.nat.addressreservation.view;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f32422a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AddressReservationFragment f32423b;

    public /* synthetic */ m(c cVar, AddressReservationFragment addressReservationFragment) {
        this.f32422a = cVar;
        this.f32423b = addressReservationFragment;
    }

    public final void onClick(View view) {
        AddressReservationFragment.c.e(this.f32422a, this.f32423b, view);
    }
}
