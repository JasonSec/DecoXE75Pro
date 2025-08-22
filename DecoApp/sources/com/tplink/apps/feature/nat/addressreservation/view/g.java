package com.tplink.apps.feature.nat.addressreservation.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class g implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddressReservationFragment f32415a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f32416b;

    public /* synthetic */ g(AddressReservationFragment addressReservationFragment, View view) {
        this.f32415a = addressReservationFragment;
        this.f32416b = view;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        AddressReservationFragment.e2(this.f32415a, this.f32416b, adapterView, view, i10, j10);
    }
}
