package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.bean.kidshield.ProfileListParams;
import java.util.concurrent.Callable;

public final /* synthetic */ class h0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileListParams f28888a;

    public /* synthetic */ h0(ProfileListParams profileListParams) {
        this.f28888a = profileListParams;
    }

    public final Object call() {
        return OnTheGoIntegratedCloudRepository.n1(this.f28888a);
    }
}
