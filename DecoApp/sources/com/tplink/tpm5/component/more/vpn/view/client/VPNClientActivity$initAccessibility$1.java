package com.tplink.tpm5.component.more.vpn.view.client;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class VPNClientActivity$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ VPNClientActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNClientActivity$initAccessibility$1(VPNClientActivity vPNClientActivity) {
        super(0);
        this.this$0 = vPNClientActivity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x003c, code lost:
        if (kotlin.jvm.internal.f0.g(r10.this$0.getString(com.tplink.tpm5.R.string.vpn_client_server_info_ip, new java.lang.Object[]{"--"}), r0) != false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0080, code lost:
        if (kotlin.jvm.internal.f0.g(r10.this$0.getString(com.tplink.tpm5.R.string.vpn_client_server_info_dns, new java.lang.Object[]{"--"}), r1) != false) goto L_0x0082;
     */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String invoke() {
        /*
            r10 = this;
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r0 = r10.this$0
            gk.f7 r0 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F2(r0)
            android.widget.TextView r0 = r0.f81830q
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r1 = r10.this$0
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = 0
            java.lang.String r5 = ""
            r3[r4] = r5
            r6 = 2131960812(0x7f1323ec, float:1.9558303E38)
            java.lang.String r1 = r1.getString(r6, r3)
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r0)
            java.lang.String r3 = "--"
            java.lang.String r7 = "getString(\n             …nknown)\n                )"
            r8 = 2131953343(0x7f1306bf, float:1.9543154E38)
            if (r1 != 0) goto L_0x003e
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r1 = r10.this$0
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r4] = r3
            java.lang.String r1 = r1.getString(r6, r9)
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r1 == 0) goto L_0x004f
        L_0x003e:
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r0 = r10.this$0
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r9 = r0.getString(r8)
            r1[r4] = r9
            java.lang.String r0 = r0.getString(r6, r1)
            kotlin.jvm.internal.f0.o(r0, r7)
        L_0x004f:
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r1 = r10.this$0
            gk.f7 r1 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F2(r1)
            android.widget.TextView r1 = r1.f81828o
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r6 = r10.this$0
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r4] = r5
            r5 = 2131960811(0x7f1323eb, float:1.9558301E38)
            java.lang.String r6 = r6.getString(r5, r9)
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r1)
            if (r6 != 0) goto L_0x0082
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r6 = r10.this$0
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r4] = r3
            java.lang.String r3 = r6.getString(r5, r9)
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r1)
            if (r3 == 0) goto L_0x0093
        L_0x0082:
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r1 = r10.this$0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r6 = r1.getString(r8)
            r3[r4] = r6
            java.lang.String r1 = r1.getString(r5, r3)
            kotlin.jvm.internal.f0.o(r1, r7)
        L_0x0093:
            r3 = 5
            java.lang.String[] r3 = new java.lang.String[r3]
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r5 = r10.this$0
            gk.f7 r5 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F2(r5)
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81832s
            android.widget.TextView r5 = r5.getTitle()
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            r3[r4] = r5
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r4 = r10.this$0
            gk.f7 r4 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F2(r4)
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            android.widget.TextView r4 = r4.getContent()
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            r3[r2] = r4
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r2 = r10.this$0
            gk.f7 r2 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F2(r2)
            android.widget.TextView r2 = r2.f81834u
            java.lang.CharSequence r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r4 = 2
            r3[r4] = r2
            r2 = 3
            r3[r2] = r0
            r0 = 4
            r3[r0] = r1
            r0 = 0
            java.lang.String r0 = com.tplink.design.util.accessibility.g.u(r3, r0, r4, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity$initAccessibility$1.invoke():java.lang.String");
    }
}
