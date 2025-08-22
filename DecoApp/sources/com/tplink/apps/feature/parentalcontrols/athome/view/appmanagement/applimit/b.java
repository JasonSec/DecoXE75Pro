package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.content.DialogInterface;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;

public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiAppLimitsFragment f36407a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileDpiAppLimitRule f36408b;

    public /* synthetic */ b(DpiAppLimitsFragment dpiAppLimitsFragment, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36407a = dpiAppLimitsFragment;
        this.f36408b = profileDpiAppLimitRule;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36407a.j2(this.f36408b, dialogInterface, i10);
    }
}
