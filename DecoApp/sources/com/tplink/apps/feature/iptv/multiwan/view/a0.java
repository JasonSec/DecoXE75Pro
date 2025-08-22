package com.tplink.apps.feature.iptv.multiwan.view;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class a0 implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f31765a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanFragment f31766b;

    public /* synthetic */ a0(View view, IPTVMultiWanFragment iPTVMultiWanFragment) {
        this.f31765a = view;
        this.f31766b = iPTVMultiWanFragment;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return IPTVMultiWanFragment.A2(this.f31765a, this.f31766b, menuItem);
    }
}
