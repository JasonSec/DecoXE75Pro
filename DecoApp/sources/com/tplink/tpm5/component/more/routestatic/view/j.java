package com.tplink.tpm5.component.more.routestatic.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;

public final /* synthetic */ class j implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RouteStaticActivity f64695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RouteStaticBean f64696b;

    public /* synthetic */ j(RouteStaticActivity routeStaticActivity, RouteStaticBean routeStaticBean) {
        this.f64695a = routeStaticActivity;
        this.f64696b = routeStaticBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f64695a.J2(this.f64696b, adapterView, view, i10, j10);
    }
}
