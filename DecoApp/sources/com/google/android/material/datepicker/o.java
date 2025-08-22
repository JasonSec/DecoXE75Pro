package com.google.android.material.datepicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

public final /* synthetic */ class o implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f23758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager.m f23759b;

    public /* synthetic */ o(FragmentManager fragmentManager, FragmentManager.m mVar) {
        this.f23758a = fragmentManager;
        this.f23759b = mVar;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f23758a.f2(this.f23759b);
    }
}
