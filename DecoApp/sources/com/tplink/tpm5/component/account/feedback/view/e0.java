package com.tplink.tpm5.component.account.feedback.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;

public final /* synthetic */ class e0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FeedBackWebActivity.d f58452a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58453b;

    public /* synthetic */ e0(FeedBackWebActivity.d dVar, String str) {
        this.f58452a = dVar;
        this.f58453b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58452a.d(this.f58453b, dialogInterface, i10);
    }
}
