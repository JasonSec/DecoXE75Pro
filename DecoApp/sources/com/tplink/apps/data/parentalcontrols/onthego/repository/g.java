package com.tplink.apps.data.parentalcontrols.onthego.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoIntegratedCloudRepository f28883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f28884b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f28885c;

    public /* synthetic */ g(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str, String str2) {
        this.f28883a = onTheGoIntegratedCloudRepository;
        this.f28884b = str;
        this.f28885c = str2;
    }

    public final Object call() {
        return OnTheGoIntegratedCloudRepository.P0(this.f28883a, this.f28884b, this.f28885c);
    }
}
