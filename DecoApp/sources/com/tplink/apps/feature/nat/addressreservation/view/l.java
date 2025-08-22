package com.tplink.apps.feature.nat.addressreservation.view;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f32420a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AddressReservationFragment f32421b;

    public /* synthetic */ l(c cVar, AddressReservationFragment addressReservationFragment) {
        this.f32420a = cVar;
        this.f32421b = addressReservationFragment;
    }

    public final void onClick(View view) {
        AddressReservationFragment.c.d(this.f32420a, this.f32421b, view);
    }
}
