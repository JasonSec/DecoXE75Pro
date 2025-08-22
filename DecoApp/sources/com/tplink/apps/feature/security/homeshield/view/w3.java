package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;

public final /* synthetic */ class w3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusWebsiteWhiteListFragment f39468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39469b;

    public /* synthetic */ w3(AntivirusWebsiteWhiteListFragment antivirusWebsiteWhiteListFragment, String str) {
        this.f39468a = antivirusWebsiteWhiteListFragment;
        this.f39469b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39468a.Q3(this.f39469b, dialogInterface, i10);
    }
}
