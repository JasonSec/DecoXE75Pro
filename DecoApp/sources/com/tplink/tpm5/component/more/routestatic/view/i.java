package com.tplink.tpm5.component.more.routestatic.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;

public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RouteStaticActivity f64692a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RouteStaticBean f64693b;

    public /* synthetic */ i(RouteStaticActivity routeStaticActivity, RouteStaticBean routeStaticBean) {
        this.f64692a = routeStaticActivity;
        this.f64693b = routeStaticBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f64692a.I2(this.f64693b, dialogInterface, i10);
    }
}
