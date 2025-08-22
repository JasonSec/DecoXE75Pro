package com.tplink.tpm5.component.more.dslsetting.repository;

import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f62619a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DSLSettingBean f62620b;

    public /* synthetic */ b(e eVar, DSLSettingBean dSLSettingBean) {
        this.f62619a = eVar;
        this.f62620b = dSLSettingBean;
    }

    public final Object apply(Object obj) {
        return this.f62619a.m(this.f62620b, (Boolean) obj);
    }
}
