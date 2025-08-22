package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericDevice;

public final /* synthetic */ class m0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f72317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericDevice f72318b;

    public /* synthetic */ m0(n0 n0Var, GenericDevice genericDevice) {
        this.f72317a = n0Var;
        this.f72318b = genericDevice;
    }

    public final void onClick(View view) {
        this.f72317a.m(this.f72318b, view);
    }
}
