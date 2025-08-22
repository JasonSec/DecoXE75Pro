package com.tplink.tpm5.component.more.doh.repository;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f62546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62547b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62548c;

    public /* synthetic */ c(h hVar, DohSettingBean dohSettingBean, boolean z10) {
        this.f62546a = hVar;
        this.f62547b = dohSettingBean;
        this.f62548c = z10;
    }

    public final void accept(Object obj) {
        this.f62546a.q(this.f62547b, this.f62548c, (Throwable) obj);
    }
}
