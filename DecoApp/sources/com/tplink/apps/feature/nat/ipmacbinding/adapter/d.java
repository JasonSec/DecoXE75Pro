package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.view.View;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingAdapter f32576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingCategoryBean f32577b;

    public /* synthetic */ d(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        this.f32576a = ipMacBindingAdapter;
        this.f32577b = ipMacBindingCategoryBean;
    }

    public final void onClick(View view) {
        IpMacBindingAdapter.q(this.f32576a, this.f32577b, view);
    }
}
