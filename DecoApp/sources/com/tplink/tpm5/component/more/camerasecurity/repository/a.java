package com.tplink.tpm5.component.more.camerasecurity.repository;

import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f61492a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraSecurityBean f61493b;

    public /* synthetic */ a(g gVar, CameraSecurityBean cameraSecurityBean) {
        this.f61492a = gVar;
        this.f61493b = cameraSecurityBean;
    }

    public final Object apply(Object obj) {
        return this.f61492a.G(this.f61493b, (Boolean) obj);
    }
}
