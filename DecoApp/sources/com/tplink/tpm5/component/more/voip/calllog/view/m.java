package com.tplink.tpm5.component.more.voip.calllog.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallLogInfoFragment f68701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ContactBean f68702b;

    public /* synthetic */ m(CallLogInfoFragment callLogInfoFragment, ContactBean contactBean) {
        this.f68701a = callLogInfoFragment;
        this.f68702b = contactBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f68701a.I3(this.f68702b, dialogInterface, i10);
    }
}
