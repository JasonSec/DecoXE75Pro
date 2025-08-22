package com.tplink.apps.feature.voip.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoIPMultiWanProfileActivity f43578a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f43579b;

    public /* synthetic */ j(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile) {
        this.f43578a = voIPMultiWanProfileActivity;
        this.f43579b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        VoIPMultiWanProfileActivity.g3(this.f43578a, this.f43579b, dialogInterface, i10);
    }
}
