package com.tplink.tpm5.component.more.voip.calllog.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class e implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallLogActivity f68689a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f68690b;

    public /* synthetic */ e(CallLogActivity callLogActivity, String str) {
        this.f68689a = callLogActivity;
        this.f68690b = str;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f68689a.C2(this.f68690b, menuItem);
    }
}
