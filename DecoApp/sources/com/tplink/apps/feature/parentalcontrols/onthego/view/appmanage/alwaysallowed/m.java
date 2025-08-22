package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.content.DialogInterface;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoAlwaysAllowedFragment f37694a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f37695b;

    public /* synthetic */ m(OnTheGoAlwaysAllowedFragment onTheGoAlwaysAllowedFragment, CategoryAndAppBean categoryAndAppBean) {
        this.f37694a = onTheGoAlwaysAllowedFragment;
        this.f37695b = categoryAndAppBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37694a.u2(this.f37695b, dialogInterface, i10);
    }
}
