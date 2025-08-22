package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericDevice;

public final /* synthetic */ class m0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f76401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericDevice f76402b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f76403c;

    public /* synthetic */ m0(n0 n0Var, GenericDevice genericDevice, int i10) {
        this.f76401a = n0Var;
        this.f76402b = genericDevice;
        this.f76403c = i10;
    }

    public final void onClick(View view) {
        this.f76401a.j(this.f76402b, this.f76403c, view);
    }
}
