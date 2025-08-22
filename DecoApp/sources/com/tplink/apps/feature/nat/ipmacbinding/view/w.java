package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.feature.nat.ipmacbinding.view.IpMacBindingFragment;

public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f32664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingFragment f32665b;

    public /* synthetic */ w(c cVar, IpMacBindingFragment ipMacBindingFragment) {
        this.f32664a = cVar;
        this.f32665b = ipMacBindingFragment;
    }

    public final void onClick(View view) {
        IpMacBindingFragment.c.e(this.f32664a, this.f32665b, view);
    }
}
