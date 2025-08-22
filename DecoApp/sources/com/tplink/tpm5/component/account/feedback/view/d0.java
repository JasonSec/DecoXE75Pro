package com.tplink.tpm5.component.account.feedback.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;

public final /* synthetic */ class d0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FeedBackWebActivity.d f58448a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58449b;

    public /* synthetic */ d0(FeedBackWebActivity.d dVar, String str) {
        this.f58448a = dVar;
        this.f58449b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58448a.c(this.f58449b, dialogInterface, i10);
    }
}
