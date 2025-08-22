package com.tplink.tpm5.component.more.usb.view;

import android.content.DialogInterface;

public final /* synthetic */ class w0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UsbSharingActivity f65750a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f65751b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f65752c;

    public /* synthetic */ w0(UsbSharingActivity usbSharingActivity, String str, String str2) {
        this.f65750a = usbSharingActivity;
        this.f65751b = str;
        this.f65752c = str2;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f65750a.F2(this.f65751b, this.f65752c, dialogInterface, i10);
    }
}
