package com.tplink.tpm5.component.more.doh.repository;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import ol.g;

public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f62543a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62544b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62545c;

    public /* synthetic */ b(h hVar, DohSettingBean dohSettingBean, boolean z10) {
        this.f62543a = hVar;
        this.f62544b = dohSettingBean;
        this.f62545c = z10;
    }

    public final void accept(Object obj) {
        this.f62543a.p(this.f62544b, this.f62545c, (DohSettingBean) obj);
    }
}
