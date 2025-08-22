package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;

public final /* synthetic */ class t3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusWebsiteWhiteListFragment f39449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39450b;

    public /* synthetic */ t3(AntivirusWebsiteWhiteListFragment antivirusWebsiteWhiteListFragment, String str) {
        this.f39449a = antivirusWebsiteWhiteListFragment;
        this.f39450b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39449a.P3(this.f39450b, dialogInterface, i10);
    }
}
