package com.tplink.apps.feature.internet.wan.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetIPTVVlanSettingFragment f31574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31575b;

    public /* synthetic */ m(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31574a = internetIPTVVlanSettingFragment;
        this.f31575b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        InternetIPTVVlanSettingFragment.c2(this.f31574a, this.f31575b, dialogInterface, i10);
    }
}
