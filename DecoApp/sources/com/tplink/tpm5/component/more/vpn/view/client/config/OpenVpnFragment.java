package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.utils.b;
import com.tplink.apps.design.media.o;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.config.VPNServerBaseFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.st;
import gm.l;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0002H\u0014J\b\u0010\u0014\u001a\u00020\u0002H\u0014J\b\u0010\u0015\u001a\u00020\u0002H\u0014J\b\u0010\u0016\u001a\u00020\u0002H\u0014J\b\u0010\u0017\u001a\u00020\u000eH\u0014J\b\u0010\u0018\u001a\u00020\u0002H\u0014J\b\u0010\u0019\u001a\u00020\u0002H\u0014R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006$"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment;", "Lkotlin/d1;", "l5", "", "errorCode", "e5", "d5", "i5", "Landroid/net/Uri;", "uri", "f5", "r5", "o5", "", "h5", "c5", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "b5", "j4", "w4", "P4", "o4", "l4", "R3", "r4", "", "G6", "Ljava/lang/String;", "cert", "P7", "md5", "<init>", "()V", "S7", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OpenVpnFragment extends VPNServerBaseFragment {
    @NotNull
    private static final String P9 = "OpenVPN-Config.ovpn";
    @NotNull
    public static final a S7 = new a((u) null);

    /* renamed from: cc  reason: collision with root package name */
    private static c f69517cc = null;
    @NotNull

    /* renamed from: sa  reason: collision with root package name */
    private static final String f69518sa = "ovpn";
    @NotNull
    private String G6 = "";
    @NotNull
    private String P7 = "";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "", "id", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment;", "a", "DEFAULT_FILE_NAME", "Ljava/lang/String;", "VALID_FILE_TYPE", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final OpenVpnFragment a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str) {
            f0.p(serverSettingBean, "setting");
            f0.p(str, "id");
            OpenVpnFragment openVpnFragment = new OpenVpnFragment();
            Bundle bundle = new Bundle();
            VPNServerBaseFragment.a aVar = VPNServerBaseFragment.f69520w2;
            bundle.putParcelable(VPNServerBaseFragment.f4(), serverSettingBean);
            bundle.putString(VPNServerBaseFragment.V3(), str);
            openVpnFragment.setArguments(bundle);
            return openVpnFragment;
        }
    }

    public static final /* synthetic */ st Y4(OpenVpnFragment openVpnFragment) {
        return (st) openVpnFragment.Y2();
    }

    private final ServerSettingBean b5() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        if (f0.g(text, "")) {
            text = getString(c5());
            f0.o(text, "{\n            getString(…faultNameRes())\n        }");
        }
        return new ServerSettingBean(Z3().getId(), "openvpn", Z3().getVendors(), text, (String) null, (String) null, (String) null, (String) null, Z3().getVpnServerInfo(), f0.g(text2, "") ? null : text2, f0.g(text3, "") ? null : text3, f0.g(this.G6, "") ? null : this.G6, f0.g(this.G6, "") ? null : this.P7, ((st) Y2()).f85352c.getTitle().getText().toString(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201584, (u) null);
    }

    private final int c5() {
        String vendors;
        if (!g4().s0() || (vendors = Z3().getVendors()) == null) {
            return R.string.vpn_server_open_vpn;
        }
        switch (vendors.hashCode()) {
            case -1896108446:
                return !vendors.equals("ipvanish") ? R.string.vpn_server_open_vpn : R.string.vpn_client_ipvanish;
            case -220784900:
                return !vendors.equals("purevpn") ? R.string.vpn_server_open_vpn : R.string.vpn_client_pure_vpn;
            case 1472291215:
                return !vendors.equals("surfshark") ? R.string.vpn_server_open_vpn : R.string.vpn_client_surk_shark;
            case 2127370337:
                return !vendors.equals("nordvpn") ? R.string.vpn_server_open_vpn : R.string.vpn_client_nord_vpn;
            default:
                return R.string.vpn_server_open_vpn;
        }
    }

    private final void d5() {
        byte[] Z = g4().Z();
        Charset charset = StandardCharsets.UTF_8;
        f0.o(charset, "UTF_8");
        String str = new String(Z, charset);
        this.G6 = str;
        String Q = g.Q(str);
        if (Q == null || Q.length() == 0) {
            Q = "";
        } else {
            f0.o(Q, "certMd5");
        }
        this.P7 = Q;
        o4();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        if (r2 != null) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0035, code lost:
        if (r2 != null) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e5(int r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0042
            r0 = 1
            r1 = 0
            if (r4 == r0) goto L_0x001c
            r0 = 2
            if (r4 == r0) goto L_0x000a
            goto L_0x0045
        L_0x000a:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131960841(0x7f132409, float:1.9558362E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x003b
            goto L_0x0037
        L_0x001c:
            android.app.Dialog r4 = r3.getDialog()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 20
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r1] = r2
            r2 = 2131960800(0x7f1323e0, float:1.9558279E38)
            java.lang.String r0 = r3.getString(r2, r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x003b
        L_0x0037:
            int r1 = r2.getMeasuredHeight()
        L_0x003b:
            nk.b.B(r4, r0, r1)
            r3.r5()
            goto L_0x0045
        L_0x0042:
            r3.d5()
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.OpenVpnFragment.e5(int):void");
    }

    private final void f5(Uri uri) {
        if (uri != null) {
            VPNClientViewModel g42 = g4();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            String a02 = g42.a0(requireContext, uri);
            String substring = a02.substring(StringsKt__StringsKt.F3(a02, b.f17338h, 0, false, 6, (Object) null) + 1, a02.length());
            f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (f0.g(lowerCase, f69518sa)) {
                ((st) Y2()).f85351b.setVisibility(0);
                ((st) Y2()).f85352c.setTitleText(a02);
                ((st) Y2()).f85352c.setEndIcon((int) R.drawable.svg_remove);
                ((st) Y2()).f85352c.getEndIcon().setContentDescription(getString(R.string.common_remove));
                ((st) Y2()).f85352c.getEndIcon().setOnClickListener(new d(this));
                g4().f1(uri);
                l5();
                return;
            }
            o5();
        }
    }

    /* access modifiers changed from: private */
    public static final void g5(OpenVpnFragment openVpnFragment, View view) {
        if (f69517cc == null) {
            f69517cc = new c();
        }
        if (!f69517cc.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment", "handleSelectFile$lambda$6$lambda$5", new Object[]{view}))) {
            f0.p(openVpnFragment, "this$0");
            openVpnFragment.r5();
        }
    }

    private final boolean h5() {
        if (f0.g(this.G6, "") || f0.g(this.P7, "")) {
            return false;
        }
        TPConstraintCardView tPConstraintCardView = ((st) Y2()).f85351b;
        f0.o(tPConstraintCardView, "viewBinding.configFileContentCard");
        return tPConstraintCardView.getVisibility() == 0;
    }

    private final void i5() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(g4().o0()).f(new g(this)).d(new h(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void j5(OpenVpnFragment openVpnFragment) {
        f0.p(openVpnFragment, "this$0");
        openVpnFragment.g4().W0();
    }

    /* access modifiers changed from: private */
    public static final void k5(OpenVpnFragment openVpnFragment, Uri uri) {
        f0.p(openVpnFragment, "this$0");
        openVpnFragment.f5(uri);
    }

    private final void l5() {
        Context context = ((st) Y2()).f85362m.getContext();
        f0.o(context, "viewBinding.serverOpenCard.context");
        boolean z10 = false;
        if (com.tplink.design.util.accessibility.g.q(context)) {
            ((st) Y2()).f85356g.setClickable(false);
            ((st) Y2()).f85362m.setOnClickListener(new c(this));
            ((st) Y2()).f85352c.getEndIcon().setClickable(false);
        } else {
            ((st) Y2()).f85356g.setClickable(true);
            ((st) Y2()).f85362m.setOnClickListener((View.OnClickListener) null);
            ((st) Y2()).f85352c.getEndIcon().setClickable(true);
        }
        TPConstraintCardView tPConstraintCardView = ((st) Y2()).f85362m;
        f0.o(tPConstraintCardView, "viewBinding.serverOpenCard");
        com.tplink.design.util.accessibility.d g10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g();
        TPConstraintCardView tPConstraintCardView2 = ((st) Y2()).f85351b;
        f0.o(tPConstraintCardView2, "viewBinding.configFileContentCard");
        if (tPConstraintCardView2.getVisibility() == 0) {
            z10 = true;
        }
        if (z10) {
            com.tplink.design.util.accessibility.d h10 = g10.r(new OpenVpnFragment$setAccessibility$2(this)).h(new OpenVpnFragment$setAccessibility$3(this));
            String string = getString(R.string.common_remove);
            f0.o(string, "getString(R.string.common_remove)");
            h10.q(R.string.common_remove, string, new OpenVpnFragment$setAccessibility$4(this));
            return;
        }
        g10.r(new OpenVpnFragment$setAccessibility$5(this)).h(OpenVpnFragment$setAccessibility$6.f69519a).p();
    }

    /* access modifiers changed from: private */
    public static final void m5(OpenVpnFragment openVpnFragment, View view) {
        if (f69517cc == null) {
            f69517cc = new c();
        }
        if (!f69517cc.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment", "setAccessibility$lambda$0", new Object[]{view}))) {
            f0.p(openVpnFragment, "this$0");
            openVpnFragment.T3();
            openVpnFragment.i5();
        }
    }

    /* access modifiers changed from: private */
    public static final void n5(OpenVpnFragment openVpnFragment, View view) {
        if (f69517cc == null) {
            f69517cc = new c();
        }
        if (!f69517cc.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/OpenVpnFragment", "setListeners$lambda$1", new Object[]{view}))) {
            f0.p(openVpnFragment, "this$0");
            openVpnFragment.T3();
            openVpnFragment.i5();
        }
    }

    private final void o5() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.m(R.string.vpn_client_invalid_file_title);
        bVar.C(getString(R.string.common_ok), new f());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void p5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void q5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void r5() {
        this.G6 = "";
        ((st) Y2()).f85351b.setVisibility(8);
        l5();
        o4();
    }

    /* access modifiers changed from: protected */
    public void P4() {
        super.P4();
        g4().X().j(getViewLifecycleOwner(), new b(new OpenVpnFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    public void R3() {
        g4().N(b5(), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0129, code lost:
        r0.setHint(getString(r1));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j4() {
        /*
            r3 = this;
            super.j4()
            boolean r0 = r3.k4()
            r1 = 0
            if (r0 == 0) goto L_0x0022
            r0 = 2131960864(0x7f132420, float:1.9558409E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.C2(r0)
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85351b
            r2 = 8
            r0.setVisibility(r2)
            goto L_0x0061
        L_0x0022:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85351b
            r0.setVisibility(r1)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r3.Z3()
            java.lang.String r0 = r0.getFilename()
            if (r0 == 0) goto L_0x0040
            int r0 = r0.length()
            if (r0 != 0) goto L_0x003e
            goto L_0x0040
        L_0x003e:
            r0 = r1
            goto L_0x0041
        L_0x0040:
            r0 = 1
        L_0x0041:
            if (r0 == 0) goto L_0x004e
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85352c
            java.lang.String r2 = "OpenVPN-Config.ovpn"
            goto L_0x005e
        L_0x004e:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85352c
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = r3.Z3()
            java.lang.String r2 = r2.getFilename()
        L_0x005e:
            r0.setTitleText((java.lang.String) r2)
        L_0x0061:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85360k
            android.widget.EditText r0 = r0.getEditText()
            if (r0 != 0) goto L_0x0070
            goto L_0x007a
        L_0x0070:
            r2 = 2131960914(0x7f132452, float:1.955851E38)
            java.lang.String r2 = r3.getString(r2)
            r0.setHint(r2)
        L_0x007a:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85366q
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = r3.Z3()
            java.lang.String r2 = r2.getVpnServer()
            if (r2 != 0) goto L_0x008e
            java.lang.String r2 = ""
        L_0x008e:
            r0.setText(r2)
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85362m
            r0.setVisibility(r1)
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r3.g4()
            boolean r0 = r0.s0()
            if (r0 == 0) goto L_0x0130
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r3.Z3()
            java.lang.String r0 = r0.getVendors()
            if (r0 == 0) goto L_0x0130
            int r1 = r0.hashCode()
            switch(r1) {
                case -1896108446: goto L_0x010e;
                case -220784900: goto L_0x00f2;
                case 1472291215: goto L_0x00d6;
                case 2127370337: goto L_0x00b9;
                default: goto L_0x00b7;
            }
        L_0x00b7:
            goto L_0x0130
        L_0x00b9:
            java.lang.String r1 = "nordvpn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00c3
            goto L_0x0130
        L_0x00c3:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85360k
            android.widget.EditText r0 = r0.getEditText()
            if (r0 != 0) goto L_0x00d2
            goto L_0x0130
        L_0x00d2:
            r1 = 2131960789(0x7f1323d5, float:1.9558257E38)
            goto L_0x0129
        L_0x00d6:
            java.lang.String r1 = "surfshark"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00df
            goto L_0x0130
        L_0x00df:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85360k
            android.widget.EditText r0 = r0.getEditText()
            if (r0 != 0) goto L_0x00ee
            goto L_0x0130
        L_0x00ee:
            r1 = 2131960820(0x7f1323f4, float:1.955832E38)
            goto L_0x0129
        L_0x00f2:
            java.lang.String r1 = "purevpn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00fb
            goto L_0x0130
        L_0x00fb:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85360k
            android.widget.EditText r0 = r0.getEditText()
            if (r0 != 0) goto L_0x010a
            goto L_0x0130
        L_0x010a:
            r1 = 2131960802(0x7f1323e2, float:1.9558283E38)
            goto L_0x0129
        L_0x010e:
            java.lang.String r1 = "ipvanish"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0117
            goto L_0x0130
        L_0x0117:
            t1.c r0 = r3.Y2()
            gk.st r0 = (gk.st) r0
            com.tplink.design.text.TPTextField r0 = r0.f85360k
            android.widget.EditText r0 = r0.getEditText()
            if (r0 != 0) goto L_0x0126
            goto L_0x0130
        L_0x0126:
            r1 = 2131960779(0x7f1323cb, float:1.9558236E38)
        L_0x0129:
            java.lang.String r1 = r3.getString(r1)
            r0.setHint(r1)
        L_0x0130:
            r3.l5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.OpenVpnFragment.j4():void");
    }

    /* access modifiers changed from: protected */
    public boolean l4() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        if (f0.g(text, Z3().getName())) {
            String username = Z3().getUsername();
            String str = "";
            if (username == null) {
                username = str;
            }
            if (f0.g(text2, username)) {
                String password = Z3().getPassword();
                if (password == null) {
                    password = str;
                }
                if (f0.g(text3, password)) {
                    String str2 = this.G6;
                    String cert = Z3().getCert();
                    if (cert != null) {
                        str = cert;
                    }
                    return !f0.g(str2, str);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void o4() {
        boolean z10 = true;
        if (!k4() ? !m4() || !p4() || !n4() || !l4() : !m4() || !p4() || !n4() || !h5()) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void r4() {
        g4().C0(b5());
    }

    /* access modifiers changed from: protected */
    public void w4() {
        super.w4();
        ((st) Y2()).f85356g.setOnClickListener(new e(this));
    }
}
