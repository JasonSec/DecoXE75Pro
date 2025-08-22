package com.tplink.apps.feature.internet.multiwan.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfileActivity f31311a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31312b;

    public /* synthetic */ j(InternetMultiWanProfileActivity internetMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31311a = internetMultiWanProfileActivity;
        this.f31312b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        InternetMultiWanProfileActivity.a3(this.f31311a, this.f31312b, dialogInterface, i10);
    }
}
