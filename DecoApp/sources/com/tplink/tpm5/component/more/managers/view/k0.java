package com.tplink.tpm5.component.more.managers.view;

import android.view.View;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;

public final /* synthetic */ class k0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManagersActivity f63891a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerListItem f63892b;

    public /* synthetic */ k0(ManagersActivity managersActivity, ManagerListItem managerListItem) {
        this.f63891a = managersActivity;
        this.f63892b = managerListItem;
    }

    public final void onClick(View view) {
        this.f63891a.O2(this.f63892b, view);
    }
}
