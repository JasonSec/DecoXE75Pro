package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.content.Context;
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
final class IpMacBindingAdapter$onBindSubtitleViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ IpMacBindingAdapter.f $holder;
    final /* synthetic */ IpMacBindingCategoryBean $ipMacBindingCategory;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingAdapter$onBindSubtitleViewHolder$2(IpMacBindingCategoryBean ipMacBindingCategoryBean, IpMacBindingAdapter.f fVar) {
        super(0);
        this.$ipMacBindingCategory = ipMacBindingCategoryBean;
        this.$holder = fVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        int i10;
        Context context;
        int i11;
        Context context2;
        String[] strArr = new String[3];
        if (this.$ipMacBindingCategory.isCustom()) {
            context = this.$holder.f13134a.getContext();
            i10 = c.e.mp_wl_ip_mac_binding_accessibility_custom;
        } else {
            context = this.$holder.f13134a.getContext();
            i10 = c.e.mp_wl_ip_mac_binding_accessibility_clients;
        }
        String string = context.getString(i10);
        f0.o(string, "if (ipMacBindingCategory…ts)\n                    }");
        strArr[0] = string;
        strArr[1] = String.valueOf(this.$ipMacBindingCategory.getItemCount());
        if (this.$ipMacBindingCategory.isExpand()) {
            context2 = this.$holder.f13134a.getContext();
            i11 = c.e.mp_wl_ip_mac_binding_accessibility_expanded;
        } else {
            context2 = this.$holder.f13134a.getContext();
            i11 = c.e.mp_wl_ip_mac_binding_accessibility_collapsed;
        }
        String string2 = context2.getString(i11);
        f0.o(string2, "if (ipMacBindingCategory…ed)\n                    }");
        strArr[2] = string2;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
