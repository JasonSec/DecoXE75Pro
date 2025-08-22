package com.tplink.tpm5.component.more.usb.viewmodel;

import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import ol.o;

public final /* synthetic */ class n implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f65779a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f65780b;

    public /* synthetic */ n(long j10, int i10) {
        this.f65779a = j10;
        this.f65780b = i10;
    }

    public final Object apply(Object obj) {
        return v.z(this.f65779a, this.f65780b, (UsbDeviceListResult) obj);
    }
}
