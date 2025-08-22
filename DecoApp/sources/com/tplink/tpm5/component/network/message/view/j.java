package com.tplink.tpm5.component.network.message.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageCenterActivity f74194a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MessageListItem f74195b;

    public /* synthetic */ j(MessageCenterActivity messageCenterActivity, MessageListItem messageListItem) {
        this.f74194a = messageCenterActivity;
        this.f74195b = messageListItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74194a.k3(this.f74195b, dialogInterface, i10);
    }
}
