package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f62685a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f62686b;

    public /* synthetic */ a(m mVar, String str) {
        this.f62685a = mVar;
        this.f62686b = str;
    }

    public final Object apply(Object obj) {
        return this.f62685a.A(this.f62686b, (SavingPowerPeriodBean) obj);
    }
}
