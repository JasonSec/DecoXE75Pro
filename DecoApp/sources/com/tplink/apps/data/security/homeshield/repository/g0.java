package com.tplink.apps.data.security.homeshield.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class g0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusIntegratedCloudRepository f29136a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f29137b;

    public /* synthetic */ g0(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10) {
        this.f29136a = antivirusIntegratedCloudRepository;
        this.f29137b = z10;
    }

    public final Object call() {
        return AntivirusIntegratedCloudRepository.R1(this.f29136a, this.f29137b);
    }
}
