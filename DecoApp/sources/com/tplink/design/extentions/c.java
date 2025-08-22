package com.tplink.design.extentions;

import android.widget.CompoundButton;

public final /* synthetic */ class c implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPDesignCompoundButtonHelper f46290a;

    public /* synthetic */ c(TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        this.f46290a = tPDesignCompoundButtonHelper;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        TPDesignCompoundButtonHelper.x(this.f46290a, compoundButton, z10);
    }
}
