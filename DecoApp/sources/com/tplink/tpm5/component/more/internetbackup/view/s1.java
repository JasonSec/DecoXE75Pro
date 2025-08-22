package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class s1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetBackupHotspotInfoActivity f63322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f63323b;

    public /* synthetic */ s1(InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity, List list) {
        this.f63322a = internetBackupHotspotInfoActivity;
        this.f63323b = list;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63322a.N2(this.f63323b, dialogInterface, i10);
    }
}
