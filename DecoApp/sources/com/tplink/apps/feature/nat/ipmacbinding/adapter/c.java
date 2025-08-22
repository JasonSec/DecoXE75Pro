package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.view.View;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingAdapter f32574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingCategoryBean f32575b;

    public /* synthetic */ c(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        this.f32574a = ipMacBindingAdapter;
        this.f32575b = ipMacBindingCategoryBean;
    }

    public final void onClick(View view) {
        IpMacBindingAdapter.v(this.f32574a, this.f32575b, view);
    }
}
