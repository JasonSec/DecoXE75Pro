package com.google.android.material.datepicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

public final /* synthetic */ class n implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f23756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager.m f23757b;

    public /* synthetic */ n(FragmentManager fragmentManager, FragmentManager.m mVar) {
        this.f23756a = fragmentManager;
        this.f23757b = mVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.f23756a.f2(this.f23757b);
    }
}
