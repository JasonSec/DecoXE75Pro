package com.tplink.apps.feature.ecomode.advanced.adapter;

import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.design.list.d;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DevicePowerModeConfigureAdapter$onBindViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ d $holder;
    final /* synthetic */ EcoModeDeviceItem $item;
    final /* synthetic */ DevicePowerModeConfigureAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DevicePowerModeConfigureAdapter$onBindViewHolder$2(EcoModeDeviceItem ecoModeDeviceItem, DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter, d dVar) {
        super(0);
        this.$item = ecoModeDeviceItem;
        this.this$0 = devicePowerModeConfigureAdapter;
        this.$holder = dVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0014, code lost:
        r1 = com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter.g(r9.this$0);
     */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String invoke() {
        /*
            r9 = this;
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r9.$item
            java.lang.String r0 = r0.getDeviceName()
            if (r0 == 0) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            java.lang.String r0 = ""
        L_0x000b:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r1 = r9.$item
            boolean r1 = r1.isMaster()
            r2 = 0
            if (r1 == 0) goto L_0x0023
            com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter r1 = r9.this$0
            android.content.Context r1 = r1.f30280b
            if (r1 == 0) goto L_0x0023
            int r3 = com.tplink.apps.design.c.k.common_main_deco
            java.lang.String r1 = r1.getString(r3)
            goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            r3 = 1
            r4 = 0
            r5 = 2
            if (r1 == 0) goto L_0x0033
            java.lang.String[] r6 = new java.lang.String[r5]
            r6[r4] = r0
            r6[r3] = r1
            java.lang.String r0 = com.tplink.design.util.accessibility.g.u(r6, r2, r5, r2)
        L_0x0033:
            com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter r1 = r9.this$0
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r6 = r9.$item
            com.tplink.design.list.d r7 = r9.$holder
            com.tplink.design.list.TPThreeLineItemView r7 = r7.T()
            android.content.Context r7 = r7.getContext()
            java.lang.String r8 = "holder.lineItem.context"
            kotlin.jvm.internal.f0.o(r7, r8)
            java.lang.String r1 = r1.h(r6, r7)
            if (r1 == 0) goto L_0x0056
            java.lang.String[] r6 = new java.lang.String[r5]
            r6[r4] = r0
            r6[r3] = r1
            java.lang.String r0 = com.tplink.design.util.accessibility.g.u(r6, r2, r5, r2)
        L_0x0056:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter$onBindViewHolder$2.invoke():java.lang.String");
    }
}
