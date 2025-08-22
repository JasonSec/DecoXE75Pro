package com.tplink.apps.feature.voip.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class l implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoIPMultiWanProfileActivity f43581a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f43582b;

    public /* synthetic */ l(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity, InternetMultiWanProfile internetMultiWanProfile) {
        this.f43581a = voIPMultiWanProfileActivity;
        this.f43582b = internetMultiWanProfile;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return VoIPMultiWanProfileActivity.i3(this.f43581a, this.f43582b, menuItem);
    }
}
