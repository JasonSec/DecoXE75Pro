package com.tplink.apps.feature.nat.addressreservation.adapter;

import android.view.View;
import s5.a;
import y7.p;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f32348a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f32349b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SelectDeviceForReservationAdapter f32350c;

    public /* synthetic */ e(p pVar, a aVar, SelectDeviceForReservationAdapter selectDeviceForReservationAdapter) {
        this.f32348a = pVar;
        this.f32349b = aVar;
        this.f32350c = selectDeviceForReservationAdapter;
    }

    public final void onClick(View view) {
        SelectDeviceForReservationAdapter.o(this.f32348a, this.f32349b, this.f32350c, view);
    }
}
