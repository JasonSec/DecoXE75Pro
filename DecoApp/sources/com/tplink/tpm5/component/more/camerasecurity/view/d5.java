package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;

public final /* synthetic */ class d5 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalOnlyModeActivity f61655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f61656b;

    public /* synthetic */ d5(LocalOnlyModeActivity localOnlyModeActivity, String str) {
        this.f61655a = localOnlyModeActivity;
        this.f61656b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f61655a.B2(this.f61656b, dialogInterface, i10);
    }
}
