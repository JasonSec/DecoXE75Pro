package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.view.View;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;

public final /* synthetic */ class g implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingAdapter f32582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingCategoryBean f32583b;

    public /* synthetic */ g(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        this.f32582a = ipMacBindingAdapter;
        this.f32583b = ipMacBindingCategoryBean;
    }

    public final boolean onLongClick(View view) {
        return IpMacBindingAdapter.o(this.f32582a, this.f32583b, view);
    }
}
