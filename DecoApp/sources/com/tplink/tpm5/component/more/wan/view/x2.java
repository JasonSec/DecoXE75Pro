package com.tplink.tpm5.component.more.wan.view;

import android.content.DialogInterface;
import com.google.android.material.tabs.TabLayout;

public final /* synthetic */ class x2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetConnectionSettingFragment f70761a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.g f70762b;

    public /* synthetic */ x2(InternetConnectionSettingFragment internetConnectionSettingFragment, TabLayout.g gVar) {
        this.f70761a = internetConnectionSettingFragment;
        this.f70762b = gVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f70761a.K1(this.f70762b, dialogInterface, i10);
    }
}
