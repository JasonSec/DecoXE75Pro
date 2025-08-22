package com.tplink.tpm5.component.more.managers.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;

public final /* synthetic */ class n implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManagerSettingsFragment f63898a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerListItem f63899b;

    public /* synthetic */ n(ManagerSettingsFragment managerSettingsFragment, ManagerListItem managerListItem) {
        this.f63898a = managerSettingsFragment;
        this.f63899b = managerListItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63898a.R3(this.f63899b, dialogInterface, i10);
    }
}
