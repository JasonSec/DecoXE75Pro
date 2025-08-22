package com.tplink.tpm5.component.more.voip.calllog.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallLogExistContactsFragment f68699a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ContactBean f68700b;

    public /* synthetic */ l(CallLogExistContactsFragment callLogExistContactsFragment, ContactBean contactBean) {
        this.f68699a = callLogExistContactsFragment;
        this.f68700b = contactBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f68699a.z3(this.f68700b, dialogInterface, i10);
    }
}
