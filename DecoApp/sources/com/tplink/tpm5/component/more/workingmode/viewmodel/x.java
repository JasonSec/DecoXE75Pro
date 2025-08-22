package com.tplink.tpm5.component.more.workingmode.viewmodel;

import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import ol.g;

public final /* synthetic */ class x implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f72102a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OfflineDetectionBean f72103b;

    public /* synthetic */ x(z zVar, OfflineDetectionBean offlineDetectionBean) {
        this.f72102a = zVar;
        this.f72103b = offlineDetectionBean;
    }

    public final void accept(Object obj) {
        this.f72102a.v(this.f72103b, (Throwable) obj);
    }
}
