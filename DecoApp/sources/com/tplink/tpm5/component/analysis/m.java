package com.tplink.tpm5.component.analysis;

import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f59679a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraSecurityBean f59680b;

    public /* synthetic */ m(p pVar, CameraSecurityBean cameraSecurityBean) {
        this.f59679a = pVar;
        this.f59680b = cameraSecurityBean;
    }

    public final void accept(Object obj) {
        this.f59679a.B(this.f59680b, (Long) obj);
    }
}
