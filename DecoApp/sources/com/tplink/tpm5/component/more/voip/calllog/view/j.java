package com.tplink.tpm5.component.more.voip.calllog.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallLogExistContactsFragment f68695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f68696b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ContactBean f68697c;

    public /* synthetic */ j(CallLogExistContactsFragment callLogExistContactsFragment, String str, ContactBean contactBean) {
        this.f68695a = callLogExistContactsFragment;
        this.f68696b = str;
        this.f68697c = contactBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f68695a.A3(this.f68696b, this.f68697c, dialogInterface, i10);
    }
}
