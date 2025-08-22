package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class p implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMClientListFragment f75960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75961b;

    public /* synthetic */ p(ParentControlTMClientListFragment parentControlTMClientListFragment, ClientBean clientBean) {
        this.f75960a = parentControlTMClientListFragment;
        this.f75961b = clientBean;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f75960a.h4(this.f75961b, dialogInterface);
    }
}
