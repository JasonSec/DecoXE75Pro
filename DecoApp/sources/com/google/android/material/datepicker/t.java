package com.google.android.material.datepicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;

public final /* synthetic */ class t implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f23768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager.m f23769b;

    public /* synthetic */ t(FragmentManager fragmentManager, FragmentManager.m mVar) {
        this.f23768a = fragmentManager;
        this.f23769b = mVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.f23768a.f2(this.f23769b);
    }
}
