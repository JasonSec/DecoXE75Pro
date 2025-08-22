package com.tplink.tpm5.component.more.routestatic.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;

public final /* synthetic */ class n0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RouteStaticModifyActivity f64705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RouteStaticBean f64706b;

    public /* synthetic */ n0(RouteStaticModifyActivity routeStaticModifyActivity, RouteStaticBean routeStaticBean) {
        this.f64705a = routeStaticModifyActivity;
        this.f64706b = routeStaticBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f64705a.c3(this.f64706b, dialogInterface, i10);
    }
}
