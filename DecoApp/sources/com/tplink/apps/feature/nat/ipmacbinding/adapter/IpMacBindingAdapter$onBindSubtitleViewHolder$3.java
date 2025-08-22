package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.adapter.IpMacBindingAdapter;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingAdapter$onBindSubtitleViewHolder$3 extends Lambda implements a<String> {
    final /* synthetic */ IpMacBindingAdapter.f $holder;
    final /* synthetic */ IpMacBindingCategoryBean $ipMacBindingCategory;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingAdapter$onBindSubtitleViewHolder$3(IpMacBindingCategoryBean ipMacBindingCategoryBean, IpMacBindingAdapter.f fVar) {
        super(0);
        this.$ipMacBindingCategory = ipMacBindingCategoryBean;
        this.$holder = fVar;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String str;
        String str2;
        if (this.$ipMacBindingCategory.isExpand()) {
            str2 = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_activate_to_collapsed);
            str = "{\n                    ho…lapsed)\n                }";
        } else {
            str2 = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_activate_to_expanded);
            str = "{\n                    ho…panded)\n                }";
        }
        f0.o(str2, str);
        return str2;
    }
}
