package com.tplink.tpm5.component.more.datasetting.viewmodel;

import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f62388a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataSettingBean f62389b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f62390c;

    public /* synthetic */ c(e eVar, DataSettingBean dataSettingBean, long j10) {
        this.f62388a = eVar;
        this.f62389b = dataSettingBean;
        this.f62390c = j10;
    }

    public final void accept(Object obj) {
        this.f62388a.t(this.f62389b, this.f62390c, (Throwable) obj);
    }
}
