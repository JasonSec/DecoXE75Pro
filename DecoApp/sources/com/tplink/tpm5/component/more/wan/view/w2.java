package com.tplink.tpm5.component.more.wan.view;

import android.content.DialogInterface;
import com.google.android.material.tabs.TabLayout;

public final /* synthetic */ class w2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetConnectionSettingFragment f70755a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.g f70756b;

    public /* synthetic */ w2(InternetConnectionSettingFragment internetConnectionSettingFragment, TabLayout.g gVar) {
        this.f70755a = internetConnectionSettingFragment;
        this.f70756b = gVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f70755a.I1(this.f70756b, dialogInterface, i10);
    }
}
