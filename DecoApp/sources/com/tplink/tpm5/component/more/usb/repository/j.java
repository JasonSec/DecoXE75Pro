package com.tplink.tpm5.component.more.usb.repository;

import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDevicesEjectResult;
import java.util.List;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f65653a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f65654b;

    public /* synthetic */ j(o oVar, List list) {
        this.f65653a = oVar;
        this.f65654b = list;
    }

    public final Object apply(Object obj) {
        return this.f65653a.E(this.f65654b, (UsbDevicesEjectResult) obj);
    }
}
