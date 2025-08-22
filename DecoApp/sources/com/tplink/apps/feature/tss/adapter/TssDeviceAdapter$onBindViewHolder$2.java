package com.tplink.apps.feature.tss.adapter;

import android.content.Context;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.tss.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TssDeviceAdapter$onBindViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ e $holder;
    final /* synthetic */ TssDeviceBean $tssDevice;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssDeviceAdapter$onBindViewHolder$2(e eVar, TssDeviceBean tssDeviceBean) {
        super(0);
        this.$holder = eVar;
        this.$tssDevice = tssDeviceBean;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        Context context = this.$holder.T().getContext();
        String string = context.getString(this.$holder.T().I() ? c.k.talkback_selected : c.k.talkback_unselected);
        f0.o(string, "if (holder.lineItem.isAc…unselected)\n            }");
        String string2 = context.getString(c.f.mp_tss_v2_ada_model);
        f0.o(string2, "context.getString(R.string.mp_tss_v2_ada_model)");
        String string3 = context.getString(c.f.mp_tss_v2_ada_mac_address);
        f0.o(string3, "context.getString(R.stri…p_tss_v2_ada_mac_address)");
        return g.u(new String[]{string2, this.$tssDevice.getDeviceDisplayName(), string3, this.$tssDevice.getDeviceDisplayMacAddress(), string}, (Boolean) null, 2, (Object) null);
    }
}
