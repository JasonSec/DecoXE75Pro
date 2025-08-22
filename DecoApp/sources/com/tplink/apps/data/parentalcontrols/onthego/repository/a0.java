package com.tplink.apps.data.parentalcontrols.onthego.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class a0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoIntegratedCloudRepository f28868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f28869b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f28870c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f28871d;

    public /* synthetic */ a0(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str, String str2, String str3) {
        this.f28868a = onTheGoIntegratedCloudRepository;
        this.f28869b = str;
        this.f28870c = str2;
        this.f28871d = str3;
    }

    public final Object call() {
        return OnTheGoIntegratedCloudRepository.Y0(this.f28868a, this.f28869b, this.f28870c, this.f28871d);
    }
}
