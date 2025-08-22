package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f62700a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EcoModeAdvancedBean f62701b;

    public /* synthetic */ i(m mVar, EcoModeAdvancedBean ecoModeAdvancedBean) {
        this.f62700a = mVar;
        this.f62701b = ecoModeAdvancedBean;
    }

    public final void accept(Object obj) {
        this.f62700a.E(this.f62701b, (b) obj);
    }
}
