package com.tplink.tpm5.component.more.ipreservation.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;

public final /* synthetic */ class z implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddressReservationActivity f63520a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpReservationItem f63521b;

    public /* synthetic */ z(AddressReservationActivity addressReservationActivity, IpReservationItem ipReservationItem) {
        this.f63520a = addressReservationActivity;
        this.f63521b = ipReservationItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63520a.R2(this.f63521b, dialogInterface, i10);
    }
}
