package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeLocationPermissionGranted$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeLocationPermissionGranted$1(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Boolean r7) {
        /*
            r6 = this;
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel r0 = r0.V3()
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeLocationPermissionGranted$1$1 r1 = new com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeLocationPermissionGranted$1$1
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r6.this$0
            r1.<init>(r2)
            r0.getCurrentWifiInfo(r1)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.o(r7, r0)
            boolean r0 = r7.booleanValue()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x0039
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel r0 = r0.V3()
            androidx.lifecycle.f0 r0 = r0.getSafeComplete()
            java.lang.Object r0 = r0.f()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0039
            r0 = r2
            goto L_0x003a
        L_0x0039:
            r0 = r1
        L_0x003a:
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r3 = r6.this$0
            ic.t r3 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r3)
            android.widget.TextView r3 = r3.f66812x1
            r3.setVisibility(r0)
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r3 = r6.this$0
            ic.t r3 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r3)
            android.widget.ImageView r3 = r3.f66816y1
            r3.setVisibility(r0)
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r3 = r6.this$0
            ic.t r3 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r3)
            android.widget.TextView r3 = r3.Z
            r3.setVisibility(r0)
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r3 = r6.this$0
            ic.t r3 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r3)
            android.widget.TextView r3 = r3.f66759b1
            r3.setVisibility(r0)
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            ic.t r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f66796s
            boolean r3 = r7.booleanValue()
            if (r3 == 0) goto L_0x0076
            r3 = r2
            goto L_0x0077
        L_0x0076:
            r3 = r1
        L_0x0077:
            r0.setVisibility(r3)
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            ic.t r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f66801u
            boolean r3 = r7.booleanValue()
            if (r3 == 0) goto L_0x0089
            goto L_0x008a
        L_0x0089:
            r1 = r2
        L_0x008a:
            r0.setVisibility(r1)
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x00e9
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r7 = r6.this$0
            r0 = 1
            android.view.View[] r1 = new android.view.View[r0]
            ic.t r3 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r7)
            com.airbnb.lottie.LottieAnimationView r3 = r3.f66779k
            java.lang.String r4 = "viewBinding.interferAnim"
            kotlin.jvm.internal.f0.o(r3, r4)
            r1[r2] = r3
            r3 = 4
            android.view.View[] r3 = new android.view.View[r3]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r4 = r6.this$0
            ic.t r4 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r4)
            android.widget.TextView r4 = r4.f66794r
            java.lang.String r5 = "viewBinding.interferenceContentTv"
            kotlin.jvm.internal.f0.o(r4, r5)
            r3[r2] = r4
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r6.this$0
            ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
            android.widget.TextView r2 = r2.f66785n
            java.lang.String r4 = "viewBinding.interferSubContent1Tv"
            kotlin.jvm.internal.f0.o(r2, r4)
            r3[r0] = r2
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            ic.t r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r0)
            android.widget.TextView r0 = r0.f66787o
            java.lang.String r2 = "viewBinding.interferSubContent2Tv"
            kotlin.jvm.internal.f0.o(r0, r2)
            r2 = 2
            r3[r2] = r0
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r0 = r6.this$0
            ic.t r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r0)
            com.github.mikephil.charting.charts.LineChart r0 = r0.f66792q
            java.lang.String r2 = "viewBinding.interfereChart"
            kotlin.jvm.internal.f0.o(r0, r2)
            r2 = 3
            r3[r2] = r0
            r7.y4(r1, r3)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeLocationPermissionGranted$1.a(java.lang.Boolean):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
