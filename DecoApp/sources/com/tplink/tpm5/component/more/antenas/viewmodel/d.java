package com.tplink.tpm5.component.more.antenas.viewmodel;

import com.tplink.tpm5.component.more.antenas.repository.bo.AntennaSwitchBean;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f61202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntennaSwitchBean f61203b;

    public /* synthetic */ d(f fVar, AntennaSwitchBean antennaSwitchBean) {
        this.f61202a = fVar;
        this.f61203b = antennaSwitchBean;
    }

    public final void accept(Object obj) {
        this.f61202a.w(this.f61203b, (AntennaSwitchBean) obj);
    }
}
