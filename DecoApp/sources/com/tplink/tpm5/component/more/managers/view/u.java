package com.tplink.tpm5.component.more.managers.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;

public final /* synthetic */ class u implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManagersActivity f63906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerListItem f63907b;

    public /* synthetic */ u(ManagersActivity managersActivity, ManagerListItem managerListItem) {
        this.f63906a = managersActivity;
        this.f63907b = managerListItem;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f63906a.U2(this.f63907b, menuItem);
    }
}
