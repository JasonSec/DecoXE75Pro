package com.tplink.apps.feature.iptv.multiwan.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class u0 implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanProfileFragment f31801a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31802b;

    public /* synthetic */ u0(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31801a = iPTVMultiWanProfileFragment;
        this.f31802b = internetMultiWanProfile;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return IPTVMultiWanProfileFragment.k2(this.f31801a, this.f31802b, menuItem);
    }
}
