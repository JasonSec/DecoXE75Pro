package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartyWebViewActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import com.tplink.tpm5.util.spannable.d;
import gk.zs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\b&\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b@\u0010AJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\u0013\u001a\u00020\u0007H\u0014J\b\u0010\u0014\u001a\u00020\u0007H\u0004J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0003H\u0004J\b\u0010\u0017\u001a\u00020\u0007H\u0004J\b\u0010\u0018\u001a\u00020\u0007H\u0004J\u001a\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0004J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0004J\b\u0010\u001d\u001a\u00020\u0007H\u0004J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004J\b\u0010\"\u001a\u00020\u0007H$J\b\u0010#\u001a\u00020\u0003H$J\b\u0010$\u001a\u00020\u0007H$J\b\u0010%\u001a\u00020\u0007H$J\b\u0010&\u001a\u00020\u0005H$J\b\u0010'\u001a\u00020\u0005H$R\u001b\u0010-\u001a\u00020(8DX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00104\u001a\u00020\u00058\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010;\u001a\u00020\u00038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010?\u001a\u00020\u00038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:¨\u0006D"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/zs;", "", "U3", "", "url", "Lkotlin/d1;", "P3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroyView", "onResume", "L2", "Landroid/view/View;", "container", "y3", "q3", "R3", "z3", "clickable", "W3", "c4", "b4", "error", "errorText", "Z3", "N3", "O3", "", "vendorsRes", "Landroid/text/SpannableString;", "B3", "S3", "T3", "d4", "Q3", "J3", "G3", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "V1", "Lkotlin/p;", "M3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "viewModel", "b2", "Ljava/lang/String;", "L3", "()Ljava/lang/String;", "Y3", "(Ljava/lang/String;)V", "vendors", "i2", "Z", "E3", "()Z", "V3", "(Z)V", "expired", "v2", "H3", "X3", "subscribed", "<init>", "()V", "w2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class ThirdPartyLoginBaseFragment extends BaseMvvmModalSheet<zs> {
    /* access modifiers changed from: private */
    @NotNull
    public static final String O2 = "IS_SUBSCRIBED";
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public static final a f69694w2 = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    public static final String f69695x2 = "VPN_VENDORS";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final String f69696y2 = "TOKEN_EXPIRED";
    @NotNull
    private final p V1 = r.a(new ThirdPartyLoginBaseFragment$viewModel$2(this));
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private String f69697b2 = "";

    /* renamed from: i2  reason: collision with root package name */
    private boolean f69698i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f69699v2 = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment$a;", "", "", "VPN_VENDORS", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "getVPN_VENDORS$annotations", "()V", "TOKEN_EXPIRED", "c", "getTOKEN_EXPIRED$annotations", "IS_SUBSCRIBED", "a", "getIS_SUBSCRIBED$annotations", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        protected static /* synthetic */ void b() {
        }

        @JvmStatic
        protected static /* synthetic */ void d() {
        }

        @JvmStatic
        protected static /* synthetic */ void f() {
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String a() {
            return ThirdPartyLoginBaseFragment.O2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String c() {
            return ThirdPartyLoginBaseFragment.f69696y2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String e() {
            return ThirdPartyLoginBaseFragment.f69695x2;
        }
    }

    /* access modifiers changed from: private */
    public static final void A3(ThirdPartyLoginBaseFragment thirdPartyLoginBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(thirdPartyLoginBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        Integer o12 = thirdPartyLoginBaseFragment.o1();
        if (o12 != null && o12.intValue() == R.drawable.mp_svg_nav_cross) {
            thirdPartyLoginBaseFragment.dismiss();
            return;
        }
        thirdPartyLoginBaseFragment.z3();
        thirdPartyLoginBaseFragment.c4();
    }

    /* access modifiers changed from: private */
    public static final void C3(ThirdPartyLoginBaseFragment thirdPartyLoginBaseFragment, View view) {
        f0.p(thirdPartyLoginBaseFragment, "this$0");
        thirdPartyLoginBaseFragment.P3(thirdPartyLoginBaseFragment.J3());
    }

    /* access modifiers changed from: private */
    public static final void D3(ThirdPartyLoginBaseFragment thirdPartyLoginBaseFragment, View view) {
        f0.p(thirdPartyLoginBaseFragment, "this$0");
        thirdPartyLoginBaseFragment.P3(thirdPartyLoginBaseFragment.G3());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public static final String F3() {
        return f69694w2.a();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public static final String I3() {
        return f69694w2.c();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public static final String K3() {
        return f69694w2.e();
    }

    private final void P3(String str) {
        Intent intent = new Intent(requireActivity(), ThirdPartyWebViewActivity.class);
        intent.putExtra("url", str);
        requireActivity().startActivity(intent);
    }

    private final boolean U3() {
        return f0.g(this.f69697b2, "surfshark") || f0.g(this.f69697b2, "nordvpn");
    }

    public static /* synthetic */ void a4(ThirdPartyLoginBaseFragment thirdPartyLoginBaseFragment, boolean z10, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str = "";
            }
            thirdPartyLoginBaseFragment.Z3(z10, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showThirdPartyLoginErrorView");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SpannableString B3(int i10) {
        SpannableString t10 = d.H().t(requireContext(), R.string.vpn_client_third_party_vpn_about_tip, getString(i10), getString(R.string.about_item_title_terms), getString(R.string.about_item_title_privacy), b.t(this), b.w(this), new b(this), new c(this));
        f0.o(t10, "getInstance().generateSp…licyUrl())\n            })");
        return t10;
    }

    /* access modifiers changed from: protected */
    public final boolean E3() {
        return this.f69698i2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String G3();

    /* access modifiers changed from: protected */
    public final boolean H3() {
        return this.f69699v2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String J3();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_third_party_vpn_login));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        b2(new a(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String L3() {
        return this.f69697b2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ThirdPartyVPNClientViewModel M3() {
        return (ThirdPartyVPNClientViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: protected */
    public final void N3(@NotNull String str) {
        f0.p(str, "url");
        try {
            Uri parse = Uri.parse(str);
            f0.o(parse, "parse(this)");
            requireActivity().startActivity(new Intent("android.intent.action.VIEW", parse));
        } catch (ActivityNotFoundException unused) {
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            TPTopBar W0 = W0();
            b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0042, code lost:
        if (r1 != null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00e8, code lost:
        if (r1 != null) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O3() {
        /*
            r34 = this;
            r0 = r34
            boolean r1 = r0.f69698i2
            java.lang.String r2 = "parentFragmentManager"
            java.lang.String r3 = "purevpn"
            if (r1 == 0) goto L_0x0052
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = r1.Y()
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r4 = r1.getVpnServerInfo()
            if (r4 != 0) goto L_0x0019
            goto L_0x0035
        L_0x0019:
            java.lang.String r5 = r0.f69697b2
            boolean r3 = kotlin.jvm.internal.f0.g(r5, r3)
            if (r3 == 0) goto L_0x002a
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r3 = r34.M3()
            java.lang.String r3 = r3.V3()
            goto L_0x0032
        L_0x002a:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r3 = r34.M3()
            java.lang.String r3 = r3.r4()
        L_0x0032:
            r4.setToken(r3)
        L_0x0035:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r3 = r34.M3()
            r3.h5(r1)
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n r3 = com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n.f69721a
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment r1 = r3.c(r1)
            if (r1 == 0) goto L_0x00ec
        L_0x0044:
            androidx.fragment.app.FragmentManager r3 = r34.getParentFragmentManager()
            kotlin.jvm.internal.f0.o(r3, r2)
            java.lang.String r2 = r0.f69697b2
            r1.show(r3, r2)
            goto L_0x00ec
        L_0x0052:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            boolean r1 = r1.B0()
            if (r1 == 0) goto L_0x005f
            java.lang.String r1 = "wireguardvpn"
            goto L_0x0061
        L_0x005f:
            java.lang.String r1 = "openvpn"
        L_0x0061:
            r6 = r1
            java.lang.String r7 = r0.f69697b2
            boolean r1 = r34.U3()
            r4 = 0
            if (r1 == 0) goto L_0x0075
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            java.lang.String r1 = r1.s4()
            r14 = r1
            goto L_0x0076
        L_0x0075:
            r14 = r4
        L_0x0076:
            boolean r1 = r34.U3()
            if (r1 == 0) goto L_0x0086
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            java.lang.String r1 = r1.C3()
            r15 = r1
            goto L_0x0087
        L_0x0086:
            r15 = r4
        L_0x0087:
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r13 = new com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean
            r17 = 0
            r18 = 0
            r19 = 0
            java.lang.String r1 = r0.f69697b2
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x00a0
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            java.lang.String r1 = r1.V3()
            goto L_0x00a8
        L_0x00a0:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r34.M3()
            java.lang.String r1 = r1.r4()
        L_0x00a8:
            r20 = r1
            r21 = 7
            r22 = 0
            r16 = r13
            r16.<init>(r17, r18, r19, r20, r21, r22)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r4 = r1
            r5 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 134215929(0x7fff8f9, float:3.8514469E-34)
            r33 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n r3 = com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n.f69721a
            com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment r1 = r3.c(r1)
            if (r1 == 0) goto L_0x00ec
            goto L_0x0044
        L_0x00ec:
            r34.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment.O3():void");
    }

    /* access modifiers changed from: protected */
    public abstract void Q3();

    /* access modifiers changed from: protected */
    public void R3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f69695x2, "");
            f0.o(string, "bundle.getString(VPN_VENDORS, \"\")");
            this.f69697b2 = string;
            this.f69698i2 = arguments.getBoolean(f69696y2, false);
            this.f69699v2 = arguments.getBoolean(O2, true);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void S3();

    /* access modifiers changed from: protected */
    public abstract boolean T3();

    /* access modifiers changed from: protected */
    public final void V3(boolean z10) {
        this.f69698i2 = z10;
    }

    /* access modifiers changed from: protected */
    public final void W3(boolean z10) {
        TPInnerErrorTextField tPInnerErrorTextField;
        r2(Boolean.valueOf(z10));
        String str = this.f69697b2;
        int hashCode = str.hashCode();
        if (hashCode != -1896108446) {
            if (hashCode != 1472291215) {
                if (hashCode == 2127370337 && str.equals("nordvpn")) {
                    tPInnerErrorTextField = ((zs) Y2()).f86960g;
                    tPInnerErrorTextField.setEnabled(z10);
                }
                return;
            } else if (!str.equals("surfshark")) {
                return;
            }
        } else if (!str.equals("ipvanish")) {
            return;
        }
        ((zs) Y2()).f86974u.setEnabled(z10);
        tPInnerErrorTextField = ((zs) Y2()).f86964k;
        tPInnerErrorTextField.setEnabled(z10);
    }

    /* access modifiers changed from: protected */
    public final void X3(boolean z10) {
        this.f69699v2 = z10;
    }

    /* access modifiers changed from: protected */
    public final void Y3(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f69697b2 = str;
    }

    /* access modifiers changed from: protected */
    public final void Z3(boolean z10, @NotNull String str) {
        f0.p(str, "errorText");
        ((zs) Y2()).f86955b.setText(str);
        ((zs) Y2()).f86955b.setVisibility(z10 ? 0 : 8);
        ((zs) Y2()).f86969p.setEnabled(T3());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00b7, code lost:
        if (r5.f69699v2 != false) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00b9, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00ba, code lost:
        r0.setVisibility(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x008d, code lost:
        if (r5.f69698i2 != false) goto L_0x00ba;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b4() {
        /*
            r5 = this;
            r0 = 2131232918(0x7f080896, float:1.8081959E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.u2(r0)
            r0 = 2131959691(0x7f131f8b, float:1.955603E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.q2(r0)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.ImageView r0 = r0.f86970q
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.TextView r0 = r0.f86973t
            r0.setVisibility(r1)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.Button r0 = r0.f86956c
            r0.setVisibility(r1)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.Button r0 = r0.f86957d
            r0.setVisibility(r1)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.ImageView r0 = r0.f86971r
            r2 = 0
            r0.setVisibility(r2)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.TextView r0 = r0.f86972s
            r0.setVisibility(r2)
            java.lang.String r0 = r5.f69697b2
            int r3 = r0.hashCode()
            r4 = -1896108446(0xffffffff8efbae62, float:-6.20442E-30)
            if (r3 == r4) goto L_0x0099
            r4 = 1472291215(0x57c1618f, float:4.2524951E14)
            if (r3 == r4) goto L_0x0090
            r4 = 2127370337(0x7ecd1861, float:1.3630916E38)
            if (r3 == r4) goto L_0x006f
            goto L_0x00bd
        L_0x006f:
            java.lang.String r3 = "nordvpn"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0078
            goto L_0x00bd
        L_0x0078:
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            androidx.constraintlayout.widget.Group r0 = r0.f86962i
            r0.setVisibility(r2)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.TextView r0 = r0.f86963j
            boolean r3 = r5.f69698i2
            if (r3 == 0) goto L_0x00b9
            goto L_0x00ba
        L_0x0090:
            java.lang.String r3 = "surfshark"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x00bd
            goto L_0x00a2
        L_0x0099:
            java.lang.String r3 = "ipvanish"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x00a2
            goto L_0x00bd
        L_0x00a2:
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            androidx.constraintlayout.widget.Group r0 = r0.f86967n
            r0.setVisibility(r2)
            t1.c r0 = r5.Y2()
            gk.zs r0 = (gk.zs) r0
            android.widget.TextView r0 = r0.f86968o
            boolean r3 = r5.f69699v2
            if (r3 == 0) goto L_0x00ba
        L_0x00b9:
            r1 = r2
        L_0x00ba:
            r0.setVisibility(r1)
        L_0x00bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment.b4():void");
    }

    /* access modifiers changed from: protected */
    public final void c4() {
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        int i10 = 0;
        ((zs) Y2()).f86970q.setVisibility(0);
        ((zs) Y2()).f86973t.setVisibility(this.f69698i2 ? 0 : 8);
        ((zs) Y2()).f86956c.setVisibility(0);
        Button button = ((zs) Y2()).f86957d;
        if (this.f69698i2) {
            i10 = 8;
        }
        button.setVisibility(i10);
        ((zs) Y2()).f86971r.setVisibility(8);
        ((zs) Y2()).f86967n.setVisibility(8);
        ((zs) Y2()).f86968o.setVisibility(8);
        ((zs) Y2()).f86962i.setVisibility(8);
        ((zs) Y2()).f86963j.setVisibility(8);
        ((zs) Y2()).f86972s.setVisibility(8);
        ((zs) Y2()).f86964k.setText("");
        ((zs) Y2()).f86960g.setText("");
        ((zs) Y2()).f86955b.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public abstract void d4();

    public void onCreate(@Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        requireActivity().getWindow().clearFlags(8192);
        super.onDestroyView();
    }

    public void onResume() {
        com.tplink.tpm5.component.account.login.adapter.a aVar;
        AutoCompleteTextView autoCompleteTextView;
        super.onResume();
        ((zs) Y2()).f86964k.setText("");
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        if (g.q(requireContext)) {
            EditText editText = ((zs) Y2()).f86974u.getEditText();
            f0.n(editText, "null cannot be cast to non-null type android.widget.AutoCompleteTextView");
            autoCompleteTextView = (AutoCompleteTextView) editText;
            aVar = null;
        } else {
            EditText editText2 = ((zs) Y2()).f86974u.getEditText();
            f0.n(editText2, "null cannot be cast to non-null type android.widget.AutoCompleteTextView");
            autoCompleteTextView = (AutoCompleteTextView) editText2;
            aVar = new com.tplink.tpm5.component.account.login.adapter.a(requireContext());
        }
        autoCompleteTextView.setAdapter(aVar);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        R3();
        S3();
        d4();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y3 */
    public zs G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        zs a10 = zs.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public final void z3() {
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        ((zs) Y2()).f86960g.clearFocus();
        ((zs) Y2()).f86974u.clearFocus();
        ((zs) Y2()).f86964k.clearFocus();
    }
}
