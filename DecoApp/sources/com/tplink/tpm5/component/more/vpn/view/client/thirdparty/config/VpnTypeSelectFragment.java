package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.tpm5.R;
import gk.ut;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/ut;", "Lkotlin/d1;", "x3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "w3", "q3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment$b;", "listener", "C3", "V1", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment$b;", "", "b2", "Ljava/lang/String;", "vendors", "i2", "type", "<init>", "()V", "v2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VpnTypeSelectFragment extends BaseMvvmModalSheet<ut> {
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final a f69722v2 = new a((u) null);
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private static final String f69723w2 = "VPN_VENDORS";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private static final String f69724x2 = "VPN_TYPE";

    /* renamed from: y2  reason: collision with root package name */
    private static c f69725y2;
    private b V1;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private String f69726b2 = "surfshark";
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private String f69727i2 = "openvpn";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment$a;", "", "", "vendors", "type", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment;", "a", "VPN_TYPE", "Ljava/lang/String;", "VPN_VENDORS", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final VpnTypeSelectFragment a(@NotNull String str, @NotNull String str2) {
            f0.p(str, "vendors");
            f0.p(str2, "type");
            VpnTypeSelectFragment vpnTypeSelectFragment = new VpnTypeSelectFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VpnTypeSelectFragment.f69723w2, str);
            bundle.putString("VPN_TYPE", str2);
            vpnTypeSelectFragment.setArguments(bundle);
            return vpnTypeSelectFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment$b;", "", "", "type", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull String str);
    }

    /* access modifiers changed from: private */
    public static final void A3(VpnTypeSelectFragment vpnTypeSelectFragment, View view) {
        if (f69725y2 == null) {
            f69725y2 = new c();
        }
        if (!f69725y2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(vpnTypeSelectFragment, "this$0");
            ((ut) vpnTypeSelectFragment.Y2()).f85817f.setActionChecked(false);
            ((ut) vpnTypeSelectFragment.Y2()).f85814c.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void B3(VpnTypeSelectFragment vpnTypeSelectFragment, View view) {
        if (f69725y2 == null) {
            f69725y2 = new c();
        }
        if (!f69725y2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(vpnTypeSelectFragment, "this$0");
            ((ut) vpnTypeSelectFragment.Y2()).f85817f.setActionChecked(false);
            ((ut) vpnTypeSelectFragment.Y2()).f85814c.setActionChecked(true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x3() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f69726b2
            java.lang.String r1 = "nordvpn"
            boolean r1 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r1 == 0) goto L_0x0019
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            android.widget.TextView r0 = r0.f85815d
            r1 = 2131960798(0x7f1323de, float:1.9558275E38)
        L_0x0015:
            r0.setText(r1)
            goto L_0x002d
        L_0x0019:
            java.lang.String r1 = "surfshark"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x002d
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            android.widget.TextView r0 = r0.f85815d
            r1 = 2131960799(0x7f1323df, float:1.9558277E38)
            goto L_0x0015
        L_0x002d:
            java.lang.String r0 = r4.f69727i2
            java.lang.String r1 = "wireguardvpn"
            boolean r1 = kotlin.jvm.internal.f0.g(r0, r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0050
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85817f
            r0.setActionChecked(r2)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85814c
            r0.setActionChecked(r3)
            goto L_0x006e
        L_0x0050:
            java.lang.String r1 = "openvpn"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x006e
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85817f
            r0.setActionChecked(r3)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85814c
            r0.setActionChecked(r2)
        L_0x006e:
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85817f
            com.tplink.design.radio.TPRadioButton r0 = r0.getActionRadio()
            r0.setClickable(r3)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85817f
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.o r1 = new com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.o
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            android.widget.TextView r0 = r0.f85818g
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.p r1 = new com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.p
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85814c
            com.tplink.design.radio.TPRadioButton r0 = r0.getActionRadio()
            r0.setClickable(r3)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85814c
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.q r1 = new com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.q
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.Y2()
            gk.ut r0 = (gk.ut) r0
            android.widget.TextView r0 = r0.f85815d
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.r r1 = new com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.r
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.VpnTypeSelectFragment.x3():void");
    }

    /* access modifiers changed from: private */
    public static final void y3(VpnTypeSelectFragment vpnTypeSelectFragment, View view) {
        if (f69725y2 == null) {
            f69725y2 = new c();
        }
        if (!f69725y2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(vpnTypeSelectFragment, "this$0");
            ((ut) vpnTypeSelectFragment.Y2()).f85817f.setActionChecked(true);
            ((ut) vpnTypeSelectFragment.Y2()).f85814c.setActionChecked(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void z3(VpnTypeSelectFragment vpnTypeSelectFragment, View view) {
        if (f69725y2 == null) {
            f69725y2 = new c();
        }
        if (!f69725y2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(vpnTypeSelectFragment, "this$0");
            ((ut) vpnTypeSelectFragment.Y2()).f85817f.setActionChecked(true);
            ((ut) vpnTypeSelectFragment.Y2()).f85814c.setActionChecked(false);
        }
    }

    public final void C3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V1 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_client_vpn_type));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        S1(Integer.valueOf(R.layout.sheet_vpn_type_select));
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        b bVar = this.V1;
        if (bVar != null) {
            if (bVar == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                bVar = null;
            }
            bVar.a(((ut) Y2()).f85817f.I() ? "wireguardvpn" : "openvpn");
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f69723w2, "surfshark");
            f0.o(string, "bundle.getString(VPN_VEN…, VendorsType.SURF_SHARK)");
            this.f69726b2 = string;
            String string2 = arguments.getString("VPN_TYPE", "wireguardvpn");
            f0.o(string2, "bundle.getString(VPN_TYP…erverType.WIRE_GUARD_VPN)");
            this.f69727i2 = string2;
        }
        x3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w3 */
    public ut G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        ut a10 = ut.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
