package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryDetailShareFragment$initView$13 extends Lambda implements a<String> {
    final /* synthetic */ ExamHistoryDetailShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryDetailShareFragment$initView$13(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
        super(0);
        this.this$0 = examHistoryDetailShareFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0021, code lost:
        r5 = (r5 = r5.a()).getCciNum();
     */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String invoke() {
        /*
            r14 = this;
            r0 = 4
            java.lang.String[] r0 = new java.lang.String[r0]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryDetailShareFragment r1 = r14.this$0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_wifi_interfer_ada_line_chart_co_channel
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel r5 = r1.a1()
            androidx.lifecycle.f0 r5 = r5.getInterferenceHistoryViewData()
            java.lang.Object r5 = r5.f()
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl$a r5 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl.a) r5
            r6 = 0
            if (r5 == 0) goto L_0x002c
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r5 = r5.a()
            if (r5 == 0) goto L_0x002c
            java.lang.Integer r5 = r5.getCciNum()
            if (r5 == 0) goto L_0x002c
            int r5 = r5.intValue()
            goto L_0x002d
        L_0x002c:
            r5 = r6
        L_0x002d:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r4[r6] = r5
            java.lang.String r1 = r1.getString(r2, r4)
            java.lang.String r2 = "getString(\n             …tring()\n                )"
            kotlin.jvm.internal.f0.o(r1, r2)
            r0[r6] = r1
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryDetailShareFragment r1 = r14.this$0
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_wifi_interfer_ada_line_chart_adjacent_channel
            java.lang.Object[] r5 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel r7 = r1.a1()
            androidx.lifecycle.f0 r7 = r7.getInterferenceHistoryViewData()
            java.lang.Object r7 = r7.f()
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl$a r7 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl.a) r7
            if (r7 == 0) goto L_0x0065
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r7 = r7.a()
            if (r7 == 0) goto L_0x0065
            java.lang.Integer r7 = r7.getAciNum()
            if (r7 == 0) goto L_0x0065
            int r7 = r7.intValue()
            goto L_0x0066
        L_0x0065:
            r7 = r6
        L_0x0066:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r5[r6] = r7
            java.lang.String r1 = r1.getString(r4, r5)
            kotlin.jvm.internal.f0.o(r1, r2)
            r0[r3] = r1
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryDetailShareFragment r1 = r14.this$0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_current_wifi_band
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel r5 = r1.a1()
            androidx.lifecycle.f0 r5 = r5.getInterferenceHistoryViewData()
            java.lang.Object r5 = r5.f()
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl$a r5 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl.a) r5
            r7 = 0
            if (r5 == 0) goto L_0x00a4
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r5 = r5.a()
            if (r5 == 0) goto L_0x00a4
            java.lang.String r8 = r5.getCurrentFrequency()
            if (r8 == 0) goto L_0x00a4
            java.lang.String r9 = "G"
            java.lang.String r10 = ""
            r11 = 0
            r12 = 4
            r13 = 0
            java.lang.String r5 = kotlin.text.u.k2(r8, r9, r10, r11, r12, r13)
            goto L_0x00a5
        L_0x00a4:
            r5 = r7
        L_0x00a5:
            r4[r6] = r5
            java.lang.String r1 = r1.getString(r2, r4)
            java.lang.String r2 = "getString(\n             …      )\n                )"
            kotlin.jvm.internal.f0.o(r1, r2)
            r2 = 2
            r0[r2] = r1
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryDetailShareFragment r1 = r14.this$0
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_best_channel
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel r5 = r1.a1()
            androidx.lifecycle.f0 r5 = r5.getInterferenceHistoryViewData()
            java.lang.Object r5 = r5.f()
            com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl$a r5 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl.a) r5
            if (r5 == 0) goto L_0x00da
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r5 = r5.a()
            if (r5 == 0) goto L_0x00da
            java.lang.Integer r5 = r5.getBestChannel()
            if (r5 == 0) goto L_0x00da
            int r5 = r5.intValue()
            goto L_0x00db
        L_0x00da:
            r5 = r6
        L_0x00db:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3[r6] = r5
            java.lang.String r1 = r1.getString(r4, r3)
            java.lang.String r3 = "getString(\n             …   ?: 0\n                )"
            kotlin.jvm.internal.f0.o(r1, r3)
            r3 = 3
            r0[r3] = r1
            java.lang.String r0 = com.tplink.design.util.accessibility.g.u(r0, r7, r2, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryDetailShareFragment$initView$13.invoke():java.lang.String");
    }
}
