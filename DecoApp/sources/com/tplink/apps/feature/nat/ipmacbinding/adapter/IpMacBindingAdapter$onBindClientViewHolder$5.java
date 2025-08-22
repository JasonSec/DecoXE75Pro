package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import com.tplink.apps.feature.nat.ipmacbinding.adapter.IpMacBindingAdapter;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import com.tplink.design.list.d;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingAdapter$onBindClientViewHolder$5 extends Lambda implements a<d1> {
    final /* synthetic */ d $holder;
    final /* synthetic */ IpMacBindingCategoryBean $ipMacBindingCategory;
    final /* synthetic */ IpMacBindingAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingAdapter$onBindClientViewHolder$5(IpMacBindingAdapter ipMacBindingAdapter, d dVar, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        super(0);
        this.this$0 = ipMacBindingAdapter;
        this.$holder = dVar;
        this.$ipMacBindingCategory = ipMacBindingCategoryBean;
    }

    public final void invoke() {
        IpMacBindingAdapter.d k10 = this.this$0.f32564b;
        if (k10 != null) {
            k10.d(this.$holder.T(), this.$ipMacBindingCategory.getBindingItem(), false);
        }
    }
}
