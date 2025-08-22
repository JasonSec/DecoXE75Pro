package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BandSearchFragment f62141a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f62142b;

    public /* synthetic */ l(BandSearchFragment bandSearchFragment, boolean z10) {
        this.f62141a = bandSearchFragment;
        this.f62142b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62141a.L3(this.f62142b, dialogInterface, i10);
    }
}
