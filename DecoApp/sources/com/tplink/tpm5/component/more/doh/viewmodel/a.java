package com.tplink.tpm5.component.more.doh.viewmodel;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f62602a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62603b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62604c;

    public /* synthetic */ a(g gVar, DohSettingBean dohSettingBean, boolean z10) {
        this.f62602a = gVar;
        this.f62603b = dohSettingBean;
        this.f62604c = z10;
    }

    public final void accept(Object obj) {
        this.f62602a.v(this.f62603b, this.f62604c, (DohSettingBean) obj);
    }
}
