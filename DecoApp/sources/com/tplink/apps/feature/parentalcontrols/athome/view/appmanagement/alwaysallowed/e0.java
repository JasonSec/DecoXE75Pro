package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;

public final /* synthetic */ class e0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiAlwaysAllowedFragment f36278a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f36279b;

    public /* synthetic */ e0(DpiAlwaysAllowedFragment dpiAlwaysAllowedFragment, CategoryAndAppBean categoryAndAppBean) {
        this.f36278a = dpiAlwaysAllowedFragment;
        this.f36279b = categoryAndAppBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f36278a.j2(this.f36279b, adapterView, view, i10, j10);
    }
}
