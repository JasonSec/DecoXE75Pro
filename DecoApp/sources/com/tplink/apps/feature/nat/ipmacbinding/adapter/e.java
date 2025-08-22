package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.view.View;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;

public final /* synthetic */ class e implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingAdapter f32578a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingCategoryBean f32579b;

    public /* synthetic */ e(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        this.f32578a = ipMacBindingAdapter;
        this.f32579b = ipMacBindingCategoryBean;
    }

    public final boolean onLongClick(View view) {
        return IpMacBindingAdapter.r(this.f32578a, this.f32579b, view);
    }
}
