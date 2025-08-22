package com.tplink.tpm5.component.more.ipreservation.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;

public final /* synthetic */ class s implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddressDetailActivity f63512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpReservationItem f63513b;

    public /* synthetic */ s(AddressDetailActivity addressDetailActivity, IpReservationItem ipReservationItem) {
        this.f63512a = addressDetailActivity;
        this.f63513b = ipReservationItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63512a.I2(this.f63513b, dialogInterface, i10);
    }
}
