package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class IpMacBindingAdapter$onBindCustomViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ IpMacBindingItem $customBindingItem;
    final /* synthetic */ e $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpMacBindingAdapter$onBindCustomViewHolder$4(IpMacBindingItem ipMacBindingItem, e eVar) {
        super(0);
        this.$customBindingItem = ipMacBindingItem;
        this.$holder = eVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[2];
        String mac = this.$customBindingItem.getMac();
        if (mac == null) {
            mac = "";
        }
        strArr[0] = mac;
        String string = this.$holder.f13134a.getContext().getString(c.e.mp_wl_ip_mac_binding_accessibility_ip_address_with_placeholder, new Object[]{this.$customBindingItem.getIpAddress()});
        f0.o(string, "holder.itemView.context.…tomBindingItem.ipAddress)");
        strArr[1] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
