package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartyWebViewActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gk.rs;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u001a\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010\"\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010#\u001a\u00020\u0003H\u0016R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010@\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010;¨\u0006E"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/rs;", "Lkotlin/d1;", "U3", "X3", "n4", "Landroid/view/View;", "currentFocus", "T3", "S3", "R3", "", "d4", "", "O3", "Landroid/widget/EditText;", "currentInput", "beforeInput", "afterInput", "g4", "isClear", "f4", "e4", "V3", "l4", "m4", "k4", "Q3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "container", "N3", "q3", "onDestroyView", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "V1", "Lkotlin/p;", "P3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "viewModel", "", "Landroid/widget/TextView;", "b2", "Ljava/util/List;", "list", "Ljava/lang/Runnable;", "i2", "Ljava/lang/Runnable;", "timerRunnable", "", "v2", "I", "resendTime", "w2", "Z", "isAutoVerify", "x2", "Ljava/lang/String;", "token", "y2", "username", "O2", "password", "<init>", "()V", "V2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SurfSharkMfaFragment extends BaseMvvmModalSheet<rs> {
    @NotNull
    private static final String E3 = "SURF_SHARK_PASSWORD";
    private static final long E4 = 1000;
    @NotNull
    private static final String M3 = "SURF_SHARK_TOKEN";
    private static final int M4 = 60;
    private static c S4 = null;
    @NotNull
    public static final a V2 = new a((u) null);
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private static final String f69755w3 = "SURF_SHARK_USERNAME";
    @NotNull
    private String O2 = "";
    @NotNull
    private final p V1 = r.a(new SurfSharkMfaFragment$viewModel$2(this));
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private final List<TextView> f69756b2 = new ArrayList();
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private Runnable f69757i2;

    /* renamed from: v2  reason: collision with root package name */
    private int f69758v2 = 60;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f69759w2 = true;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    public String f69760x2 = "";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private String f69761y2 = "";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment$a;", "", "", "username", "password", "token", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment;", "a", "", "DEFAULT_DELAY_TIME", "J", "", "RESEND_TIME", "I", "SURF_SHARK_PASSWORD", "Ljava/lang/String;", "SURF_SHARK_TOKEN", "SURF_SHARK_USERNAME", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SurfSharkMfaFragment a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            f0.p(str, "username");
            f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
            f0.p(str3, "token");
            SurfSharkMfaFragment surfSharkMfaFragment = new SurfSharkMfaFragment();
            Bundle bundle = new Bundle();
            bundle.putString(SurfSharkMfaFragment.f69755w3, str);
            bundle.putString(SurfSharkMfaFragment.E3, str2);
            bundle.putString(SurfSharkMfaFragment.M3, str3);
            surfSharkMfaFragment.setArguments(bundle);
            return surfSharkMfaFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f69762a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EditText f69763b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SurfSharkMfaFragment f69764c;

        b(EditText editText, EditText editText2, SurfSharkMfaFragment surfSharkMfaFragment) {
            this.f69762a = editText;
            this.f69763b = editText2;
            this.f69764c = surfSharkMfaFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            if (this.f69763b == null) {
                EditText editText = this.f69762a;
                editText.setSelection(editText.length());
            } else if (!TextUtils.isEmpty(this.f69762a.getText())) {
                this.f69763b.requestFocus();
            }
            this.f69764c.f4(false);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            EditText editText;
            CharSequence charSequence2;
            f0.p(charSequence, "s");
            if (i12 == 1 && charSequence.length() == 2) {
                if (i10 == 1) {
                    editText = this.f69762a;
                    charSequence2 = charSequence.subSequence(1, 2);
                } else {
                    editText = this.f69762a;
                    charSequence2 = charSequence.subSequence(0, 1);
                }
                editText.setText(charSequence2);
            }
        }
    }

    public static final /* synthetic */ rs F3(SurfSharkMfaFragment surfSharkMfaFragment) {
        return (rs) surfSharkMfaFragment.Y2();
    }

    private final String O3() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((rs) Y2()).f85089c.getText());
        sb2.append(((rs) Y2()).f85090d.getText());
        sb2.append(((rs) Y2()).f85091e.getText());
        sb2.append(((rs) Y2()).f85092f.getText());
        sb2.append(((rs) Y2()).f85093g.getText());
        sb2.append(((rs) Y2()).f85094h.getText());
        return new String(sb2);
    }

    /* access modifiers changed from: private */
    public final ThirdPartyVPNClientViewModel P3() {
        return (ThirdPartyVPNClientViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: private */
    public final void Q3() {
        String str = P3().B0() ? "wireguardvpn" : "openvpn";
        String s42 = P3().s4();
        String C3 = P3().C3();
        VpnServerConfigBean vpnServerConfigBean = r13;
        VpnServerConfigBean vpnServerConfigBean2 = new VpnServerConfigBean((String) null, (String) null, (String) null, P3().r4(), 7, (u) null);
        ThirdPartyVpnBaseFragment c10 = n.f69721a.c(new ServerSettingBean((String) null, str, "surfshark", (String) null, (String) null, (String) null, (String) null, (String) null, vpnServerConfigBean, s42, C3, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134215929, (u) null));
        if (c10 != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            c10.show(parentFragmentManager, "surfshark");
        }
        dismiss();
    }

    private final void R3() {
        f4(true);
        if (PlatformUtils.t(requireContext())) {
            P3().e5(this.f69761y2, this.O2);
            l4();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.internet_unavailable_notice);
        TPTopBar W0 = W0();
        nk.b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
    }

    private final void S3() {
        if (PlatformUtils.t(requireContext())) {
            P3().W2(this.f69760x2, O3());
        } else {
            int i10 = 0;
            ((rs) Y2()).f85088b.setInProgress(false);
            Dialog dialog = getDialog();
            String string = getString(R.string.internet_unavailable_notice);
            TPTopBar W0 = W0();
            if (W0 != null) {
                i10 = W0.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
        sk.c.k().u(a.b.Q0, a.C0470a.G4);
    }

    private final void T3(View view) {
        if (view != null) {
            nk.b.y(requireActivity(), view);
            view.clearFocus();
            ((rs) Y2()).f85088b.setInProgress(true);
            S3();
        }
    }

    private final void U3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f69755w3, "");
            f0.o(string, "bundle.getString(SURF_SHARK_USERNAME, \"\")");
            this.f69761y2 = string;
            String string2 = arguments.getString(E3, "");
            f0.o(string2, "bundle.getString(SURF_SHARK_PASSWORD, \"\")");
            this.O2 = string2;
            String string3 = arguments.getString(M3, "");
            f0.o(string3, "bundle.getString(SURF_SHARK_TOKEN, \"\")");
            this.f69760x2 = string3;
        }
    }

    private final void V3() {
        this.f69758v2 = 60;
        this.f69757i2 = new x(this);
    }

    /* access modifiers changed from: private */
    public static final void W3(SurfSharkMfaFragment surfSharkMfaFragment) {
        f0.p(surfSharkMfaFragment, "this$0");
        int i10 = surfSharkMfaFragment.f69758v2 - 1;
        surfSharkMfaFragment.f69758v2 = i10;
        if (i10 < 1) {
            surfSharkMfaFragment.f69758v2 = 60;
            ((rs) surfSharkMfaFragment.Y2()).f85099m.setVisibility(0);
            ((rs) surfSharkMfaFragment.Y2()).f85098l.setVisibility(4);
            Runnable runnable = surfSharkMfaFragment.f69757i2;
            if (runnable != null) {
                surfSharkMfaFragment.U2().removeCallbacks(runnable);
                return;
            }
            return;
        }
        TextView textView = ((rs) surfSharkMfaFragment.Y2()).f85098l;
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%s (%ds)", Arrays.copyOf(new Object[]{surfSharkMfaFragment.getString(R.string.mfa_resend_code), Integer.valueOf(surfSharkMfaFragment.f69758v2)}, 2));
        f0.o(format, "format(locale, format, *args)");
        textView.setText(format);
        ((rs) surfSharkMfaFragment.Y2()).f85098l.setVisibility(0);
        ((rs) surfSharkMfaFragment.Y2()).f85099m.setVisibility(4);
        Runnable runnable2 = surfSharkMfaFragment.f69757i2;
        if (runnable2 != null) {
            surfSharkMfaFragment.U2().postDelayed(runnable2, 1000);
        }
    }

    private final void X3() {
        ((rs) Y2()).f85107u.setText(this.f69761y2);
        ((rs) Y2()).f85099m.setOnClickListener(new d0(this));
        ((rs) Y2()).f85088b.setOnClickListener(new e0(this));
        ((rs) Y2()).f85097k.setOnClickListener(new f0(this));
        ((rs) Y2()).f85103q.setOnClickListener(new g0(this));
        ((rs) Y2()).f85104r.setOnClickListener(new h0(this));
        List<TextView> list = this.f69756b2;
        EditText editText = ((rs) Y2()).f85089c;
        f0.o(editText, "viewBinding.codeTv1");
        list.add(editText);
        EditText editText2 = ((rs) Y2()).f85089c;
        f0.o(editText2, "viewBinding.codeTv1");
        g4(editText2, (EditText) null, ((rs) Y2()).f85090d);
        List<TextView> list2 = this.f69756b2;
        EditText editText3 = ((rs) Y2()).f85090d;
        f0.o(editText3, "viewBinding.codeTv2");
        list2.add(editText3);
        EditText editText4 = ((rs) Y2()).f85090d;
        f0.o(editText4, "viewBinding.codeTv2");
        g4(editText4, ((rs) Y2()).f85089c, ((rs) Y2()).f85091e);
        List<TextView> list3 = this.f69756b2;
        EditText editText5 = ((rs) Y2()).f85091e;
        f0.o(editText5, "viewBinding.codeTv3");
        list3.add(editText5);
        EditText editText6 = ((rs) Y2()).f85091e;
        f0.o(editText6, "viewBinding.codeTv3");
        g4(editText6, ((rs) Y2()).f85090d, ((rs) Y2()).f85092f);
        List<TextView> list4 = this.f69756b2;
        EditText editText7 = ((rs) Y2()).f85092f;
        f0.o(editText7, "viewBinding.codeTv4");
        list4.add(editText7);
        EditText editText8 = ((rs) Y2()).f85092f;
        f0.o(editText8, "viewBinding.codeTv4");
        g4(editText8, ((rs) Y2()).f85091e, ((rs) Y2()).f85093g);
        List<TextView> list5 = this.f69756b2;
        EditText editText9 = ((rs) Y2()).f85093g;
        f0.o(editText9, "viewBinding.codeTv5");
        list5.add(editText9);
        EditText editText10 = ((rs) Y2()).f85093g;
        f0.o(editText10, "viewBinding.codeTv5");
        g4(editText10, ((rs) Y2()).f85092f, ((rs) Y2()).f85094h);
        List<TextView> list6 = this.f69756b2;
        EditText editText11 = ((rs) Y2()).f85094h;
        f0.o(editText11, "viewBinding.codeTv6");
        list6.add(editText11);
        EditText editText12 = ((rs) Y2()).f85094h;
        f0.o(editText12, "viewBinding.codeTv6");
        g4(editText12, ((rs) Y2()).f85093g, (EditText) null);
        ((rs) Y2()).f85089c.requestFocus();
        nk.b.A(requireActivity(), requireDialog(), ((rs) Y2()).f85089c);
        ((rs) Y2()).f85088b.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public static final void Y3(SurfSharkMfaFragment surfSharkMfaFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(surfSharkMfaFragment, "this$0");
            surfSharkMfaFragment.R3();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z3(SurfSharkMfaFragment surfSharkMfaFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(surfSharkMfaFragment, "this$0");
            surfSharkMfaFragment.S3();
        }
    }

    /* access modifiers changed from: private */
    public static final void a4(SurfSharkMfaFragment surfSharkMfaFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(surfSharkMfaFragment, "this$0");
            Intent intent = new Intent(surfSharkMfaFragment.requireActivity(), ThirdPartyWebViewActivity.class);
            intent.putExtra("url", ThirdPartyVPNClientViewModel.M5);
            surfSharkMfaFragment.requireActivity().startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final void b4(SurfSharkMfaFragment surfSharkMfaFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        int i10 = 0;
        if (!S4.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(surfSharkMfaFragment, "this$0");
            try {
                Uri parse = Uri.parse(ThirdPartyVPNClientViewModel.M4);
                f0.o(parse, "parse(this)");
                surfSharkMfaFragment.requireActivity().startActivity(new Intent("android.intent.action.VIEW", parse));
            } catch (Exception unused) {
                Dialog dialog = surfSharkMfaFragment.getDialog();
                String string = surfSharkMfaFragment.getString(R.string.common_failed);
                TPTopBar W0 = surfSharkMfaFragment.W0();
                if (W0 != null) {
                    i10 = W0.getMeasuredHeight();
                }
                nk.b.B(dialog, string, i10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void c4(SurfSharkMfaFragment surfSharkMfaFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/SurfSharkMfaFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(surfSharkMfaFragment, "this$0");
            ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, "surfshark", false, false, 2, (Object) null);
            if (b10 != null) {
                FragmentManager parentFragmentManager = surfSharkMfaFragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                b10.show(parentFragmentManager, SurfSharkLoginFragment.class.getSimpleName());
            }
            surfSharkMfaFragment.dismiss();
        }
    }

    private final boolean d4() {
        return !TextUtils.isEmpty(((rs) Y2()).f85089c.getText()) && !TextUtils.isEmpty(((rs) Y2()).f85090d.getText()) && !TextUtils.isEmpty(((rs) Y2()).f85091e.getText()) && !TextUtils.isEmpty(((rs) Y2()).f85092f.getText()) && !TextUtils.isEmpty(((rs) Y2()).f85093g.getText()) && !TextUtils.isEmpty(((rs) Y2()).f85094h.getText());
    }

    /* access modifiers changed from: private */
    public final void e4() {
        for (TextView activated : this.f69756b2) {
            activated.setActivated(true);
        }
        ((rs) Y2()).f85088b.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public final void f4(boolean z10) {
        Iterator<TextView> it2 = this.f69756b2.iterator();
        TextView textView = null;
        while (true) {
            boolean z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            TextView next = it2.next();
            if (z10) {
                next.setText((CharSequence) null);
                next.clearFocus();
            }
            next.setActivated(false);
            if (!z10 && next.hasFocus()) {
                z11 = true;
            }
            next.setSelected(z11);
            if (next.hasFocus()) {
                textView = next;
            }
        }
        ((rs) Y2()).f85095i.setVisibility(8);
        ((rs) Y2()).f85088b.setEnabled(d4());
        if (this.f69759w2 && !z10 && ((rs) Y2()).f85088b.isEnabled()) {
            this.f69759w2 = false;
            T3(textView);
        }
        if (z10) {
            ((rs) Y2()).f85089c.requestFocus();
            nk.b.A(requireActivity(), requireDialog(), ((rs) Y2()).f85089c);
        }
    }

    private final void g4(EditText editText, EditText editText2, EditText editText3) {
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new i0(this, editText));
        editText.setOnFocusChangeListener(new y(editText));
        editText.addTextChangedListener(new b(editText, editText3, this));
        if (editText2 != null) {
            editText.setOnKeyListener(new z(editText, editText2));
        }
    }

    /* access modifiers changed from: private */
    public static final void h4(EditText editText, View view, boolean z10) {
        f0.p(editText, "$currentInput");
        if (z10) {
            editText.setSelection(editText.length());
        }
        editText.setSelected(z10);
    }

    /* access modifiers changed from: private */
    public static final boolean i4(EditText editText, EditText editText2, View view, int i10, KeyEvent keyEvent) {
        f0.p(editText, "$currentInput");
        if (!TextUtils.isEmpty(editText.getText()) || i10 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        editText2.requestFocus();
        editText2.setText((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean j4(SurfSharkMfaFragment surfSharkMfaFragment, EditText editText, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(surfSharkMfaFragment, "this$0");
        f0.p(editText, "$currentInput");
        if (6 != i10 || !surfSharkMfaFragment.d4()) {
            return false;
        }
        ((rs) surfSharkMfaFragment.Y2()).f85088b.setEnabled(true);
        surfSharkMfaFragment.T3(editText);
        return false;
    }

    /* access modifiers changed from: private */
    public final void k4() {
        m4();
        ((rs) Y2()).f85096j.setVisibility(8);
        ((rs) Y2()).f85099m.setVisibility(8);
        ((rs) Y2()).f85098l.setVisibility(8);
        ((rs) Y2()).f85095i.setVisibility(8);
        ((rs) Y2()).f85102p.setVisibility(0);
    }

    private final void l4() {
        TextView textView = ((rs) Y2()).f85098l;
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%s (%ds)", Arrays.copyOf(new Object[]{getString(R.string.mfa_resend_code), 60}, 2));
        f0.o(format, "format(locale, format, *args)");
        textView.setText(format);
        ((rs) Y2()).f85098l.setVisibility(0);
        ((rs) Y2()).f85099m.setVisibility(4);
        Runnable runnable = this.f69757i2;
        if (runnable != null) {
            U2().postDelayed(runnable, 1000);
        }
    }

    /* access modifiers changed from: private */
    public final void m4() {
        this.f69758v2 = 60;
        ((rs) Y2()).f85099m.setVisibility(0);
        ((rs) Y2()).f85098l.setVisibility(4);
        Runnable runnable = this.f69757i2;
        if (runnable != null) {
            U2().removeCallbacks(runnable);
        }
    }

    private final void n4() {
        P3().h4().j(getViewLifecycleOwner(), new a0(new SurfSharkMfaFragment$subscribeToViewModel$1(this)));
        P3().g4().j(getViewLifecycleOwner(), new b0(new SurfSharkMfaFragment$subscribeToViewModel$2(this)));
        P3().k4().j(getViewLifecycleOwner(), new c0(new SurfSharkMfaFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void o4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_surf_shark_mfa));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        D2(getString(R.string.vpn_client_setup_third_party_vpn, getString(R.string.vpn_client_surk_shark)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N3 */
    public rs G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        rs a10 = rs.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public void onDestroyView() {
        super.onDestroyView();
        Runnable runnable = this.f69757i2;
        if (runnable != null) {
            U2().removeCallbacks(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        U3();
        X3();
        n4();
        V3();
        l4();
    }
}
