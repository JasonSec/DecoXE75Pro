package com.tplink.apps.feature.iptv.multiwan.view;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class r implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f31793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanFragment f31794b;

    public /* synthetic */ r(View view, IPTVMultiWanFragment iPTVMultiWanFragment) {
        this.f31793a = view;
        this.f31794b = iPTVMultiWanFragment;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return IPTVMultiWanFragment.y2(this.f31793a, this.f31794b, menuItem);
    }
}
