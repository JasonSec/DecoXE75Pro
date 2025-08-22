package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericDevice;

public final /* synthetic */ class l0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f76396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericDevice f76397b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f76398c;

    public /* synthetic */ l0(n0 n0Var, GenericDevice genericDevice, int i10) {
        this.f76396a = n0Var;
        this.f76397b = genericDevice;
        this.f76398c = i10;
    }

    public final void onClick(View view) {
        this.f76396a.i(this.f76397b, this.f76398c, view);
    }
}
