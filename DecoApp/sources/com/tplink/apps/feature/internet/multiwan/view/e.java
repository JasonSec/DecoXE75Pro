package com.tplink.apps.feature.internet.multiwan.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class e implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfileActivity f31305a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31306b;

    public /* synthetic */ e(InternetMultiWanProfileActivity internetMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31305a = internetMultiWanProfileActivity;
        this.f31306b = internetMultiWanProfile;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return InternetMultiWanProfileActivity.c3(this.f31305a, this.f31306b, menuItem);
    }
}
