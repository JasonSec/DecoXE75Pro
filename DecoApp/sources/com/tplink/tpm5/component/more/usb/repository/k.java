package com.tplink.tpm5.component.more.usb.repository;

import com.tplink.tpm5.component.more.usb.repository.bo.params.TimeMachineParams;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineSettingResult;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f65655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TimeMachineParams f65656b;

    public /* synthetic */ k(o oVar, TimeMachineParams timeMachineParams) {
        this.f65655a = oVar;
        this.f65656b = timeMachineParams;
    }

    public final Object apply(Object obj) {
        return this.f65655a.K(this.f65656b, (TimeMachineSettingResult) obj);
    }
}
