package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.content.DialogInterface;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiEditLimitsActivity f36455a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileDpiAppLimitRule f36456b;

    public /* synthetic */ q(DpiEditLimitsActivity dpiEditLimitsActivity, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36455a = dpiEditLimitsActivity;
        this.f36456b = profileDpiAppLimitRule;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36455a.Z2(this.f36456b, dialogInterface, i10);
    }
}
