package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.view.View;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingAdapter f32580a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingCategoryBean f32581b;

    public /* synthetic */ f(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        this.f32580a = ipMacBindingAdapter;
        this.f32581b = ipMacBindingCategoryBean;
    }

    public final void onClick(View view) {
        IpMacBindingAdapter.n(this.f32580a, this.f32581b, view);
    }
}
