package com.tplink.apps.data.parentalcontrols.athome.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f28804a;

    public /* synthetic */ h(boolean z10) {
        this.f28804a = z10;
    }

    public final Object call() {
        return AtHomeInsightsIntegratedCloudRepository.v3(this.f28804a);
    }
}
