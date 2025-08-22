package com.tplink.tpm5.component.more.doh.repository;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f62540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62541b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62542c;

    public /* synthetic */ a(h hVar, DohSettingBean dohSettingBean, boolean z10) {
        this.f62540a = hVar;
        this.f62541b = dohSettingBean;
        this.f62542c = z10;
    }

    public final void accept(Object obj) {
        this.f62540a.o(this.f62541b, this.f62542c, (b) obj);
    }
}
