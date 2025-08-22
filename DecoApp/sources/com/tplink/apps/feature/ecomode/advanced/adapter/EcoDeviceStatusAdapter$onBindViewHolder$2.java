package com.tplink.apps.feature.ecomode.advanced.adapter;

import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.EcoDeviceStatusAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoDeviceStatusAdapter$onBindViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ EcoDeviceStatusAdapter.b $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoDeviceStatusAdapter$onBindViewHolder$2(EcoDeviceStatusAdapter.b bVar) {
        super(0);
        this.$holder = bVar;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.S().getRoot().getContext().getString(c.h.mp_ad_eco_mode_accessibility_activate_to_view_details);
        f0.o(string, "holder.binding.root.cont…activate_to_view_details)");
        return string;
    }
}
