package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;

public final /* synthetic */ class f0 implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountListFragment f70016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountBean f70017b;

    public /* synthetic */ f0(AccountListFragment accountListFragment, AccountBean accountBean) {
        this.f70016a = accountListFragment;
        this.f70017b = accountBean;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return AccountListFragment.e4(this.f70016a, this.f70017b, menuItem);
    }
}
