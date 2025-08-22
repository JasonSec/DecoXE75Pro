package com.tplink.tpm5.component.account.feedback.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;

public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommonWebActivity.d f58444a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58445b;

    public /* synthetic */ c(CommonWebActivity.d dVar, String str) {
        this.f58444a = dVar;
        this.f58445b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58444a.b(this.f58445b, dialogInterface, i10);
    }
}
