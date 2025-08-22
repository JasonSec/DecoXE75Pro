package com.tplink.apps.feature.internet.wan.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class h1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetIPv6SettingFragment f31557a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31558b;

    public /* synthetic */ h1(InternetIPv6SettingFragment internetIPv6SettingFragment, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31557a = internetIPv6SettingFragment;
        this.f31558b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        InternetIPv6SettingFragment.v2(this.f31557a, this.f31558b, dialogInterface, i10);
    }
}
