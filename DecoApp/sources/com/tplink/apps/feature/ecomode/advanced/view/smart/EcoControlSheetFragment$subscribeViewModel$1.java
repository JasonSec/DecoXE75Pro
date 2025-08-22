package com.tplink.apps.feature.ecomode.advanced.view.smart;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoControlSheetFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoControlSheetFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoControlSheetFragment$subscribeViewModel$1(EcoControlSheetFragment ecoControlSheetFragment) {
        super(1);
        this.this$0 = ecoControlSheetFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002c, code lost:
        r5 = r5.getWindow();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.Nullable java.lang.Boolean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0050
            com.tplink.apps.feature.ecomode.advanced.view.smart.EcoControlSheetFragment r0 = r4.this$0
            boolean r5 = r5.booleanValue()
            j7.f0 r1 = com.tplink.apps.feature.ecomode.advanced.view.smart.EcoControlSheetFragment.E3(r0)
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33323c
            android.widget.ImageView r2 = r1.getEndIcon()
            r3 = 0
            r2.setVisibility(r3)
            com.tplink.design.indicator.TPLoadingIndicator r1 = r1.getActionLoading()
            r2 = 8
            r1.setVisibility(r2)
            if (r5 == 0) goto L_0x0026
            r5 = 1
            r0.H3(r5)
            goto L_0x0050
        L_0x0026:
            android.app.Dialog r5 = r0.getDialog()
            if (r5 == 0) goto L_0x0037
            android.view.Window r5 = r5.getWindow()
            if (r5 == 0) goto L_0x0037
            android.view.View r5 = r5.getDecorView()
            goto L_0x0038
        L_0x0037:
            r5 = 0
        L_0x0038:
            int r1 = com.tplink.apps.design.c.k.advanced_setting_failed
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r2 = "getString(com.tplink.app….advanced_setting_failed)"
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.design.topbar.TPTopBar r0 = r0.W0()
            if (r0 == 0) goto L_0x004d
            int r3 = r0.getMeasuredHeight()
        L_0x004d:
            com.tplink.apps.feature.ecomode.advanced.widget.a.J(r5, r1, r3)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.smart.EcoControlSheetFragment$subscribeViewModel$1.a(java.lang.Boolean):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
