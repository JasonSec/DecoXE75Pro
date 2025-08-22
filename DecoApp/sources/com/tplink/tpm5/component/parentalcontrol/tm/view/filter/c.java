package com.tplink.tpm5.component.parentalcontrol.tm.view.filter;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class c implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMBlockListFragment f76003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76004b;

    public /* synthetic */ c(ParentControlTMBlockListFragment parentControlTMBlockListFragment, String str) {
        this.f76003a = parentControlTMBlockListFragment;
        this.f76004b = str;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f76003a.O1(this.f76004b, menuItem);
    }
}
