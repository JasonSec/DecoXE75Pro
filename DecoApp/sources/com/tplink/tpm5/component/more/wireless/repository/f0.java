package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import ol.o;

public final /* synthetic */ class f0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f70992a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessMloInfoBean f70993b;

    public /* synthetic */ f0(MeshWirelessRepository meshWirelessRepository, WirelessMloInfoBean wirelessMloInfoBean) {
        this.f70992a = meshWirelessRepository;
        this.f70993b = wirelessMloInfoBean;
    }

    public final Object apply(Object obj) {
        return this.f70992a.w1(this.f70993b, (Boolean) obj);
    }
}
