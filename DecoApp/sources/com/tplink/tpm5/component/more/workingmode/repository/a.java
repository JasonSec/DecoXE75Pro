package com.tplink.tpm5.component.more.workingmode.repository;

import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f71952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OfflineDetectionBean f71953b;

    public /* synthetic */ a(j jVar, OfflineDetectionBean offlineDetectionBean) {
        this.f71952a = jVar;
        this.f71953b = offlineDetectionBean;
    }

    public final Object apply(Object obj) {
        return this.f71952a.E(this.f71953b, (Boolean) obj);
    }
}
