package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;

public final /* synthetic */ class l0 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMProfileSettingFragment f76112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileBasicInfoBean f76113b;

    public /* synthetic */ l0(ParentControlTMProfileSettingFragment parentControlTMProfileSettingFragment, ProfileBasicInfoBean profileBasicInfoBean) {
        this.f76112a = parentControlTMProfileSettingFragment;
        this.f76113b = profileBasicInfoBean;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f76112a.d4(this.f76113b, dialogInterface);
    }
}
