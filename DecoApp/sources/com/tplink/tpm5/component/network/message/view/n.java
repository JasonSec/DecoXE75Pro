package com.tplink.tpm5.component.network.message.view;

import android.content.DialogInterface;

public final /* synthetic */ class n implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageCenterActivity f74200a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74201b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f74202c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f74203d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f74204e;

    public /* synthetic */ n(MessageCenterActivity messageCenterActivity, String str, String str2, boolean z10, String str3) {
        this.f74200a = messageCenterActivity;
        this.f74201b = str;
        this.f74202c = str2;
        this.f74203d = z10;
        this.f74204e = str3;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74200a.n3(this.f74201b, this.f74202c, this.f74203d, this.f74204e, dialogInterface, i10);
    }
}
