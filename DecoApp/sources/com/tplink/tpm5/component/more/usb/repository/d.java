package com.tplink.tpm5.component.more.usb.repository;

import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f65647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UsbSettingBean f65648b;

    public /* synthetic */ d(o oVar, UsbSettingBean usbSettingBean) {
        this.f65647a = oVar;
        this.f65648b = usbSettingBean;
    }

    public final Object apply(Object obj) {
        return this.f65647a.O(this.f65648b, (Boolean) obj);
    }
}
