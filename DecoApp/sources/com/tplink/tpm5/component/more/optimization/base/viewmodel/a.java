package com.tplink.tpm5.component.more.optimization.base.viewmodel;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f64070a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f64071b;

    public /* synthetic */ a(f fVar, boolean z10) {
        this.f64070a = fVar;
        this.f64071b = z10;
    }

    public final void accept(Object obj) {
        this.f64070a.v(this.f64071b, (WirelessInfoBean) obj);
    }
}
