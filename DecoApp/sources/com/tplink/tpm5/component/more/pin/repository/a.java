package com.tplink.tpm5.component.more.pin.repository;

import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.repository.bo.result.SimVerifyResult;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f64140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PinSettingsBean f64141b;

    public /* synthetic */ a(j jVar, PinSettingsBean pinSettingsBean) {
        this.f64140a = jVar;
        this.f64141b = pinSettingsBean;
    }

    public final Object apply(Object obj) {
        return this.f64140a.z(this.f64141b, (SimVerifyResult) obj);
    }
}
