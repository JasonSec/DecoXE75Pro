package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$initView$1", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$a;", "", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSelectClientFragment$initView$1 implements ClientSelectAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ DpiQosSelectClientFragment f38569a;

    DpiQosSelectClientFragment$initView$1(DpiQosSelectClientFragment dpiQosSelectClientFragment) {
        this.f38569a = dpiQosSelectClientFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005a, code lost:
        if (r3 != false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a() {
        /*
            r6 = this;
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            java.util.ArrayList r0 = r0.f38564b2
            int r0 = r0.size()
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r1 = r6.f38569a
            com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter r1 = r1.G3()
            java.util.List r1 = r1.f()
            int r1 = r1.size()
            int r0 = r0 + r1
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r2 = r6.f38569a
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r2 = r2.H3()
            int r2 = r2.Y()
            r3 = 0
            if (r0 <= r2) goto L_0x002c
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            r0.K3()
            return r3
        L_0x002c:
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r2 = r6.f38569a
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r2 = r2.H3()
            int r2 = r2.b0()
            r4 = 1
            if (r0 <= r2) goto L_0x008e
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            r0.L3(r1)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            r0.C3(r1)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            com.google.android.material.snackbar.Snackbar r0 = r0.f38568x2
            if (r0 == 0) goto L_0x005c
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            com.google.android.material.snackbar.Snackbar r0 = r0.f38568x2
            if (r0 == 0) goto L_0x005a
            boolean r0 = r0.S()
            if (r0 != 0) goto L_0x005a
            r3 = r4
        L_0x005a:
            if (r3 == 0) goto L_0x00b4
        L_0x005c:
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            com.tplink.design.snackbar.TPSnackBar$Companion r1 = com.tplink.design.snackbar.TPSnackBar.f46707y
            android.app.Dialog r2 = r0.getDialog()
            kotlin.jvm.internal.f0.m(r2)
            android.view.Window r2 = r2.getWindow()
            kotlin.jvm.internal.f0.m(r2)
            android.view.View r2 = r2.getDecorView()
            java.lang.String r3 = "dialog!!.window!!.decorView"
            kotlin.jvm.internal.f0.o(r2, r3)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r3 = r6.f38569a
            int r5 = com.tplink.apps.feature.qos.dpi.c.g.network_qos_more_client_affection_performance
            java.lang.String r3 = r3.getString(r5)
            java.lang.String r5 = "getString(R.string.netwo…nt_affection_performance)"
            kotlin.jvm.internal.f0.o(r3, r5)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment$initView$1$onSelect$1 r5 = com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment$initView$1$onSelect$1.f38570a
            com.google.android.material.snackbar.Snackbar r1 = r1.b(r2, r3, r5)
            r0.f38568x2 = r1
            goto L_0x00b4
        L_0x008e:
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            r0.L3(r1)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            r0.C3(r1)
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            com.google.android.material.snackbar.Snackbar r0 = r0.f38568x2
            if (r0 == 0) goto L_0x00a7
            boolean r0 = r0.S()
            if (r0 != r4) goto L_0x00a7
            r3 = r4
        L_0x00a7:
            if (r3 == 0) goto L_0x00b4
            com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment r0 = r6.f38569a
            com.google.android.material.snackbar.Snackbar r0 = r0.f38568x2
            if (r0 == 0) goto L_0x00b4
            r0.A()
        L_0x00b4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment$initView$1.a():boolean");
    }
}
