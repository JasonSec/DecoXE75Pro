package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class k1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetBackupHotspotInfoActivity f63295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f63296b;

    public /* synthetic */ k1(InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity, List list) {
        this.f63295a = internetBackupHotspotInfoActivity;
        this.f63296b = list;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63295a.L2(this.f63296b, dialogInterface, i10);
    }
}
