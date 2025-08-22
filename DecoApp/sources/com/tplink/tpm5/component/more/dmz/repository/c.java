package com.tplink.tpm5.component.more.dmz.repository;

import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f62532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DMZSetting f62533b;

    public /* synthetic */ c(e eVar, DMZSetting dMZSetting) {
        this.f62532a = eVar;
        this.f62533b = dMZSetting;
    }

    public final Object apply(Object obj) {
        return this.f62532a.m(this.f62533b, (Boolean) obj);
    }
}
