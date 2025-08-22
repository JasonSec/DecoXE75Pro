package com.tplink.tpm5.component.more.managers.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;

public final /* synthetic */ class l0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManagersActivity f63894a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerListItem f63895b;

    public /* synthetic */ l0(ManagersActivity managersActivity, ManagerListItem managerListItem) {
        this.f63894a = managersActivity;
        this.f63895b = managerListItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f63894a.X2(this.f63895b, dialogInterface, i10);
    }
}
