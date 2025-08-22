package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.adapter.IpMacBindingAdapter;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingAdapter$onBindTitleViewHolder$1 extends Lambda implements a<String> {
    final /* synthetic */ IpMacBindingAdapter.g $holder;
    final /* synthetic */ IpMacBindingCategoryBean $ipMacBindingCategory;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingAdapter$onBindTitleViewHolder$1(IpMacBindingAdapter.g gVar, IpMacBindingCategoryBean ipMacBindingCategoryBean) {
        super(0);
        this.$holder = gVar;
        this.$ipMacBindingCategory = ipMacBindingCategoryBean;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String[] strArr = new String[2];
        String string = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_binding_list);
        f0.o(string, "holder.itemView.context.…cessibility_binding_list)");
        strArr[0] = string;
        if (this.$ipMacBindingCategory.getItemCount() == 1) {
            str = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_one_client);
        } else {
            str = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_clients_with_placeholder, new Object[]{Integer.valueOf(this.$ipMacBindingCategory.getItemCount())});
        }
        f0.o(str, "if (ipMacBindingCategory…nt)\n                    }");
        strArr[1] = str;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
