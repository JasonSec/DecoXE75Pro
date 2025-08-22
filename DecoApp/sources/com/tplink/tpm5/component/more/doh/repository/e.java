package com.tplink.tpm5.component.more.doh.repository;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import ol.o;

public final /* synthetic */ class e implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f62551a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62552b;

    public /* synthetic */ e(h hVar, DohSettingBean dohSettingBean) {
        this.f62551a = hVar;
        this.f62552b = dohSettingBean;
    }

    public final Object apply(Object obj) {
        return this.f62551a.s(this.f62552b, (Boolean) obj);
    }
}
