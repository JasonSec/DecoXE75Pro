package com.google.android.material.datepicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

public final /* synthetic */ class u implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f23770a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager.m f23771b;

    public /* synthetic */ u(FragmentManager fragmentManager, FragmentManager.m mVar) {
        this.f23770a = fragmentManager;
        this.f23771b = mVar;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f23770a.f2(this.f23771b);
    }
}
