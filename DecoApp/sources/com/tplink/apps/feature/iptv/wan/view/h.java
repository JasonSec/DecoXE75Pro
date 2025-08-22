package com.tplink.apps.feature.iptv.wan.view;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class h implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f31911a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IPTVPortFragment f31912b;

    public /* synthetic */ h(View view, IPTVPortFragment iPTVPortFragment) {
        this.f31911a = view;
        this.f31912b = iPTVPortFragment;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return IPTVPortFragment.M1(this.f31911a, this.f31912b, menuItem);
    }
}
