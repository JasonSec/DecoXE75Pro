package com.tplink.apps.feature.smart.management.client.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "showTime", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class MatterPairingCodeActivity$subscribeViewModel$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ MatterPairingCodeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterPairingCodeActivity$subscribeViewModel$1(MatterPairingCodeActivity matterPairingCodeActivity) {
        super(1);
        this.this$0 = matterPairingCodeActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: v8.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: v8.e} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v2 */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: type inference failed for: r7v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Long r11) {
        /*
            r10 = this;
            java.lang.String r0 = "showTime"
            kotlin.jvm.internal.f0.o(r11, r0)
            long r0 = r11.longValue()
            r2 = 1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.String r1 = "format(format, *args)"
            r4 = 1
            r5 = 0
            java.lang.String r6 = "mBinding"
            r7 = 0
            if (r0 <= 0) goto L_0x0048
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r0 = r10.this$0
            v8.e r0 = r0.S
            if (r0 != 0) goto L_0x0022
            kotlin.jvm.internal.f0.S(r6)
            goto L_0x0023
        L_0x0022:
            r7 = r0
        L_0x0023:
            android.widget.TextView r0 = r7.f52169i
            kotlin.jvm.internal.s0 r2 = kotlin.jvm.internal.s0.f92571a
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r2 = r10.this$0
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_pairing_code_tips_two
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(R.string.mp_iot_pairing_code_tips_two)"
            kotlin.jvm.internal.f0.o(r2, r3)
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r3[r5] = r11
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r11 = java.lang.String.format(r2, r11)
        L_0x0040:
            kotlin.jvm.internal.f0.o(r11, r1)
            r0.setText(r11)
            goto L_0x00c7
        L_0x0048:
            long r8 = r11.longValue()
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x007b
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r0 = r10.this$0
            v8.e r0 = r0.S
            if (r0 != 0) goto L_0x005c
            kotlin.jvm.internal.f0.S(r6)
            goto L_0x005d
        L_0x005c:
            r7 = r0
        L_0x005d:
            android.widget.TextView r0 = r7.f52169i
            kotlin.jvm.internal.s0 r2 = kotlin.jvm.internal.s0.f92571a
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r2 = r10.this$0
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_pairing_code_tips_two_single
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(R.string.mp_io…ing_code_tips_two_single)"
            kotlin.jvm.internal.f0.o(r2, r3)
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r3[r5] = r11
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r11 = java.lang.String.format(r2, r11)
            goto L_0x0040
        L_0x007b:
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r11 = r10.this$0
            v8.e r11 = r11.S
            if (r11 != 0) goto L_0x0087
            kotlin.jvm.internal.f0.S(r6)
            r11 = r7
        L_0x0087:
            android.widget.ImageView r11 = r11.f52166f
            r0 = 4
            r11.setVisibility(r0)
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r11 = r10.this$0
            v8.e r11 = r11.S
            if (r11 != 0) goto L_0x0099
            kotlin.jvm.internal.f0.S(r6)
            r11 = r7
        L_0x0099:
            com.tplink.design.indicator.TPLoadingIndicator r11 = r11.f52162b
            r11.setVisibility(r5)
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r11 = r10.this$0
            v8.e r11 = r11.S
            if (r11 != 0) goto L_0x00aa
            kotlin.jvm.internal.f0.S(r6)
            r11 = r7
        L_0x00aa:
            android.widget.TextView r11 = r11.f52163c
            r11.setVisibility(r0)
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r11 = r10.this$0
            com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel r11 = r11.W
            if (r11 != 0) goto L_0x00bd
            java.lang.String r11 = "mViewModel"
            kotlin.jvm.internal.f0.S(r11)
            goto L_0x00be
        L_0x00bd:
            r7 = r11
        L_0x00be:
            com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity r11 = r10.this$0
            long r0 = r11.X
            r7.p(r0)
        L_0x00c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.MatterPairingCodeActivity$subscribeViewModel$1.a(java.lang.Long):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
