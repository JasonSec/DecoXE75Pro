package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;

public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusAllowListActivity f39379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusWhitelistClient f39380b;

    public /* synthetic */ k(AntivirusAllowListActivity antivirusAllowListActivity, AntivirusWhitelistClient antivirusWhitelistClient) {
        this.f39379a = antivirusAllowListActivity;
        this.f39380b = antivirusWhitelistClient;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f39379a.z2(this.f39380b, dialogInterface, i10);
    }
}
