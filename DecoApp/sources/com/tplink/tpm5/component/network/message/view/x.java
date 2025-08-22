package com.tplink.tpm5.component.network.message.view;

import android.content.DialogInterface;

public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageListActivity f74213a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74214b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f74215c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f74216d;

    public /* synthetic */ x(MessageListActivity messageListActivity, String str, String str2, String str3) {
        this.f74213a = messageListActivity;
        this.f74214b = str;
        this.f74215c = str2;
        this.f74216d = str3;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74213a.d3(this.f74214b, this.f74215c, this.f74216d, dialogInterface, i10);
    }
}
