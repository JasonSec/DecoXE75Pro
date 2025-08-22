package com.tplink.tpm5.component.more.usb.repository;

import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDevicesEjectResult;
import java.util.List;
import ol.o;

public final /* synthetic */ class n implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f65659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f65660b;

    public /* synthetic */ n(o oVar, List list) {
        this.f65659a = oVar;
        this.f65660b = list;
    }

    public final Object apply(Object obj) {
        return this.f65659a.D(this.f65660b, (UsbDevicesEjectResult) obj);
    }
}
