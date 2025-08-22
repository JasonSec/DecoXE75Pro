package com.tplink.apps.feature.trafficusage.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageDetailViewModel f43444a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Application f43445b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bitmap f43446c;

    public /* synthetic */ s(TrafficUsageDetailViewModel trafficUsageDetailViewModel, Application application, Bitmap bitmap) {
        this.f43444a = trafficUsageDetailViewModel;
        this.f43445b = application;
        this.f43446c = bitmap;
    }

    public final Object call() {
        return TrafficUsageDetailViewModel.c0(this.f43444a, this.f43445b, this.f43446c);
    }
}
