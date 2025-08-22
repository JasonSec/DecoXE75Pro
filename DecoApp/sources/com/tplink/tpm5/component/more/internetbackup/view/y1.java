package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;

public final /* synthetic */ class y1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetBackupHotspotInfoActivity f63340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f63341b;

    public /* synthetic */ y1(InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity, boolean z10) {
        this.f63340a = internetBackupHotspotInfoActivity;
        this.f63341b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63340a.T2(this.f63341b, dialogInterface, i10);
    }
}
