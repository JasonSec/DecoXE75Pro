package com.tplink.tpm5.base.lifecycle;

import android.app.Activity;
import android.content.DialogInterface;
import com.tplink.tpm5.base.lifecycle.e;
import gm.a;

public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f21632a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f21633b;

    public /* synthetic */ b(a aVar, Activity activity) {
        this.f21632a = aVar;
        this.f21633b = activity;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        e.a.m(this.f21632a, this.f21633b, dialogInterface, i10);
    }
}
