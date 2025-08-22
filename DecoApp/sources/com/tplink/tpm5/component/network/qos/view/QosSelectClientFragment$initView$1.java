package com.tplink.tpm5.component.network.qos.view;

import com.tplink.tpm5.component.network.qos.adpater.ClientSelectAdapter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/tpm5/component/network/qos/view/QosSelectClientFragment$initView$1", "Lcom/tplink/tpm5/component/network/qos/adpater/ClientSelectAdapter$a;", "", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class QosSelectClientFragment$initView$1 implements ClientSelectAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ QosSelectClientFragment f74454a;

    QosSelectClientFragment$initView$1(QosSelectClientFragment qosSelectClientFragment) {
        this.f74454a = qosSelectClientFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0051, code lost:
        if (r3 != false) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a() {
        /*
            r6 = this;
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            java.util.ArrayList r0 = r0.f74449b2
            int r0 = r0.size()
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r1 = r6.f74454a
            com.tplink.tpm5.component.network.qos.adpater.ClientSelectAdapter r1 = r1.G3()
            java.util.List r1 = r1.f()
            int r1 = r1.size()
            int r0 = r0 + r1
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r2 = r6.f74454a
            com.tplink.tpm5.component.network.qos.viewmodel.i0 r2 = r2.H3()
            int r2 = r2.r()
            r3 = 0
            if (r0 <= r2) goto L_0x002c
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            r0.K3()
            return r3
        L_0x002c:
            r2 = 3
            r4 = 1
            if (r0 <= r2) goto L_0x0086
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            r0.L3(r1)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            r0.C3(r1)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            com.google.android.material.snackbar.Snackbar r0 = r0.f74453x2
            if (r0 == 0) goto L_0x0053
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            com.google.android.material.snackbar.Snackbar r0 = r0.f74453x2
            if (r0 == 0) goto L_0x0051
            boolean r0 = r0.S()
            if (r0 != 0) goto L_0x0051
            r3 = r4
        L_0x0051:
            if (r3 == 0) goto L_0x00ac
        L_0x0053:
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            com.tplink.design.snackbar.TPSnackBar$Companion r1 = com.tplink.design.snackbar.TPSnackBar.f46707y
            android.app.Dialog r2 = r0.getDialog()
            kotlin.jvm.internal.f0.m(r2)
            android.view.Window r2 = r2.getWindow()
            kotlin.jvm.internal.f0.m(r2)
            android.view.View r2 = r2.getDecorView()
            java.lang.String r3 = "dialog!!.window!!.decorView"
            kotlin.jvm.internal.f0.o(r2, r3)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r3 = r6.f74454a
            r5 = 2131958011(0x7f1318fb, float:1.9552622E38)
            java.lang.String r3 = r3.getString(r5)
            java.lang.String r5 = "getString(R.string.netwo…nt_affection_performance)"
            kotlin.jvm.internal.f0.o(r3, r5)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment$initView$1$onSelect$1 r5 = com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment$initView$1$onSelect$1.f74455a
            com.google.android.material.snackbar.Snackbar r1 = r1.b(r2, r3, r5)
            r0.f74453x2 = r1
            goto L_0x00ac
        L_0x0086:
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            r0.L3(r1)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            r0.C3(r1)
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            com.google.android.material.snackbar.Snackbar r0 = r0.f74453x2
            if (r0 == 0) goto L_0x009f
            boolean r0 = r0.S()
            if (r0 != r4) goto L_0x009f
            r3 = r4
        L_0x009f:
            if (r3 == 0) goto L_0x00ac
            com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment r0 = r6.f74454a
            com.google.android.material.snackbar.Snackbar r0 = r0.f74453x2
            if (r0 == 0) goto L_0x00ac
            r0.A()
        L_0x00ac:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosSelectClientFragment$initView$1.a():boolean");
    }
}
