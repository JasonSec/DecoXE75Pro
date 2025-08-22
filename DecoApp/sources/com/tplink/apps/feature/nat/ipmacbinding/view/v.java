package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.feature.nat.ipmacbinding.view.IpMacBindingFragment;

public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f32662a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingFragment f32663b;

    public /* synthetic */ v(c cVar, IpMacBindingFragment ipMacBindingFragment) {
        this.f32662a = cVar;
        this.f32663b = ipMacBindingFragment;
    }

    public final void onClick(View view) {
        IpMacBindingFragment.c.d(this.f32662a, this.f32663b, view);
    }
}
