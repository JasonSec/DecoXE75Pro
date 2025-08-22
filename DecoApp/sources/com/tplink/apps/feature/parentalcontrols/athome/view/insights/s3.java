package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiTimeLimitsFragment;

public final /* synthetic */ class s3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiTimeLimitsFragment f36917a;

    public /* synthetic */ s3(DpiTimeLimitsFragment dpiTimeLimitsFragment) {
        this.f36917a = dpiTimeLimitsFragment;
    }

    public final void run() {
        this.f36917a.dismiss();
    }
}
