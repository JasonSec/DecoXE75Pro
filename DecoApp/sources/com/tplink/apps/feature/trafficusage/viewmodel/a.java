package com.tplink.apps.feature.trafficusage.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientViewModel f43403a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Application f43404b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bitmap f43405c;

    public /* synthetic */ a(TrafficUsageClientViewModel trafficUsageClientViewModel, Application application, Bitmap bitmap) {
        this.f43403a = trafficUsageClientViewModel;
        this.f43404b = application;
        this.f43405c = bitmap;
    }

    public final Object call() {
        return TrafficUsageClientViewModel.s0(this.f43403a, this.f43404b, this.f43405c);
    }
}
