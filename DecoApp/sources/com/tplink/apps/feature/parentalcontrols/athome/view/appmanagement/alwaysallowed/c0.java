package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed;

import android.content.DialogInterface;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;

public final /* synthetic */ class c0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiAlwaysAllowedFragment f36273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f36274b;

    public /* synthetic */ c0(DpiAlwaysAllowedFragment dpiAlwaysAllowedFragment, CategoryAndAppBean categoryAndAppBean) {
        this.f36273a = dpiAlwaysAllowedFragment;
        this.f36274b = categoryAndAppBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36273a.i2(this.f36274b, dialogInterface, i10);
    }
}
