package com.tplink.apps.feature.parentalcontrols.athome.view.profile;

import android.content.DialogInterface;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;

public final /* synthetic */ class s1 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileSettingFragment f37055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileBasicInfoBean f37056b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f37057c;

    public /* synthetic */ s1(AtHomeProfileSettingFragment atHomeProfileSettingFragment, ProfileBasicInfoBean profileBasicInfoBean, String str) {
        this.f37055a = atHomeProfileSettingFragment;
        this.f37056b = profileBasicInfoBean;
        this.f37057c = str;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f37055a.k4(this.f37056b, this.f37057c, dialogInterface);
    }
}
