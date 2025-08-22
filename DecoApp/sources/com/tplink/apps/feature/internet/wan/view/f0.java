package com.tplink.apps.feature.internet.wan.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class f0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetIPv4SettingFragment f31546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31547b;

    public /* synthetic */ f0(InternetIPv4SettingFragment internetIPv4SettingFragment, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31546a = internetIPv4SettingFragment;
        this.f31547b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        InternetIPv4SettingFragment.H2(this.f31546a, this.f31547b, dialogInterface, i10);
    }
}
