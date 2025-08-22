package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;

public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountListFragment f70050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountBean f70051b;

    public /* synthetic */ x(AccountListFragment accountListFragment, AccountBean accountBean) {
        this.f70050a = accountListFragment;
        this.f70051b = accountBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        AccountListFragment.n4(this.f70050a, this.f70051b, dialogInterface, i10);
    }
}
