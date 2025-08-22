package com.tplink.tpm5.component.more.ipreservation.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;

public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddressCustomDetailActivity f63489a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpReservationItem f63490b;

    public /* synthetic */ g(AddressCustomDetailActivity addressCustomDetailActivity, IpReservationItem ipReservationItem) {
        this.f63489a = addressCustomDetailActivity;
        this.f63490b = ipReservationItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63489a.M2(this.f63490b, dialogInterface, i10);
    }
}
