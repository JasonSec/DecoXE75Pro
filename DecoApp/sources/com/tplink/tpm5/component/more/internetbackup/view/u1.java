package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class u1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetBackupHotspotInfoActivity f63328a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f63329b;

    public /* synthetic */ u1(InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity, List list) {
        this.f63328a = internetBackupHotspotInfoActivity;
        this.f63329b = list;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63328a.P2(this.f63329b, dialogInterface, i10);
    }
}
