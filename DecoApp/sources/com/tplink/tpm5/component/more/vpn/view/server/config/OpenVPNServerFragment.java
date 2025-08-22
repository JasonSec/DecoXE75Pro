package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import b.b;
import com.tplink.apps.design.media.o;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gk.br;
import gk.qt;
import gm.l;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0014J\u001a\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0003H\u0014J\b\u0010\u001b\u001a\u00020\u0003H\u0014J\b\u0010\u001c\u001a\u00020\bH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u0003H\u0014J\b\u0010 \u001a\u00020\u0003H\u0014J\b\u0010!\u001a\u00020\u0003H\u0014J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\bH\u0014R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment;", "Lgk/br;", "Lkotlin/d1;", "Z4", "V4", "P4", "M4", "", "errorCode", "S4", "(Ljava/lang/Boolean;)V", "F4", "I4", "Landroidx/activity/result/g;", "Landroid/net/Uri;", "K4", "uri", "U4", "J4", "F3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E4", "H3", "P3", "K3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "B3", "R3", "S3", "f4", "readOnly", "U3", "V2", "Landroidx/activity/result/g;", "directoryLauncher", "<init>", "()V", "w3", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OpenVPNServerFragment extends VPNBaseFragment<br> {
    private static final int E3 = 1194;
    private static final int E4 = 65535;
    private static final int G5 = 64;
    private static final int M3 = 1024;
    @NotNull
    private static final String M4 = "10.8.0.0";
    private static sb.c M5 = null;
    @NotNull
    private static final String S4 = "255.255.255.0";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f69849w3 = new a((u) null);
    @NotNull
    private final g<Uri> V2 = K4();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment;", "a", "", "DEFAULT_MASK", "Ljava/lang/String;", "", "DEFAULT_PORT", "I", "DEFAULT_SUBNET", "MAX_NAME_LENGTH", "MAX_PORT", "MIN_PORT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final OpenVPNServerFragment a(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, "server");
            OpenVPNServerFragment openVPNServerFragment = new OpenVPNServerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("vpn_server", vPNServerBean);
            openVPNServerFragment.setArguments(bundle);
            return openVPNServerFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OpenVPNServerFragment f69850a;

        b(OpenVPNServerFragment openVPNServerFragment) {
            this.f69850a = openVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                if (valueOf.length() > 64) {
                    tPTextField = OpenVPNServerFragment.B4(this.f69850a).f80826f;
                    str = this.f69850a.getString(R.string.common_invalid_params_exceed_limit, 64);
                } else if (!this.f69850a.L3(valueOf)) {
                    tPTextField = OpenVPNServerFragment.B4(this.f69850a).f80826f;
                    str = this.f69850a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69850a.P3();
            }
            OpenVPNServerFragment.B4(this.f69850a).f80826f.setError((CharSequence) null);
            this.f69850a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OpenVPNServerFragment f69851a;

        c(OpenVPNServerFragment openVPNServerFragment) {
            this.f69851a = openVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            OpenVPNServerFragment.B4(this.f69851a).f80830j.setError((CharSequence) null);
            this.f69851a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OpenVPNServerFragment f69852a;

        d(OpenVPNServerFragment openVPNServerFragment) {
            this.f69852a = openVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            OpenVPNServerFragment.B4(this.f69852a).f80832l.setError((CharSequence) null);
            this.f69852a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OpenVPNServerFragment f69853a;

        e(OpenVPNServerFragment openVPNServerFragment) {
            this.f69853a = openVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            OpenVPNServerFragment.B4(this.f69853a).f80829i.setError((CharSequence) null);
            this.f69853a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ br B4(OpenVPNServerFragment openVPNServerFragment) {
        return (br) openVPNServerFragment.Y2();
    }

    private final void F4() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(C3().z1()).g(true).f(new j(this)).e(new t(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void G4(OpenVPNServerFragment openVPNServerFragment) {
        f0.p(openVPNServerFragment, "this$0");
        openVPNServerFragment.C3().s2();
    }

    /* access modifiers changed from: private */
    public static final void H4(OpenVPNServerFragment openVPNServerFragment) {
        f0.p(openVPNServerFragment, "this$0");
        openVPNServerFragment.I4();
    }

    private final void I4() {
        if (Build.VERSION.SDK_INT >= 29) {
            Uri uri = Uri.EMPTY;
            f0.o(uri, "EMPTY");
            U4(uri);
            return;
        }
        VPNServerViewModel C3 = C3();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        Uri J0 = C3.J0(requireContext);
        if (J0 != null) {
            this.V2.b(J0);
        }
    }

    private final void J4() {
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        ((br) Y2()).f80826f.clearFocus();
        ((br) Y2()).f80830j.clearFocus();
        ((br) Y2()).f80832l.clearFocus();
        ((br) Y2()).f80829i.clearFocus();
    }

    private final g<Uri> K4() {
        g<Uri> registerForActivityResult = registerForActivityResult(new b.g(), new r(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void L4(OpenVPNServerFragment openVPNServerFragment, Uri uri) {
        f0.p(openVPNServerFragment, "this$0");
        if (uri != null) {
            openVPNServerFragment.U4(uri);
        }
    }

    private final void M4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().G(R.string.vpn_server_client_access).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_vpn_select_options).g(new m(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        String name = OpenVPNServerFragment.class.getName();
        f0.o(name, "OpenVPNServerFragment::class.java.name");
        g10.L(childFragmentManager, name);
    }

    /* access modifiers changed from: private */
    public static final void N4(OpenVPNServerFragment openVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(openVPNServerFragment, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        qt a10 = qt.a(view);
        f0.o(a10, "bind(view)");
        String str = "internet";
        List M = CollectionsKt__CollectionsKt.M(new com.tplink.tpm5.component.more.vpn.bean.b(str, R.string.vpn_server_internet_and_home_network), new com.tplink.tpm5.component.more.vpn.bean.b("home", R.string.vpn_server_home_network_only));
        if (f0.g(((br) openVPNServerFragment.Y2()).f80822b.getContent().getText().toString(), openVPNServerFragment.getString(R.string.vpn_server_home_network_only))) {
            str = "home";
        }
        com.tplink.tpm5.component.more.vpn.adapter.server.d dVar = new com.tplink.tpm5.component.more.vpn.adapter.server.d(M, str);
        dVar.g(new v(openVPNServerFragment, tPModalBottomSheet));
        a10.f84845b.setAdapter(dVar);
    }

    /* access modifiers changed from: private */
    public static final void O4(OpenVPNServerFragment openVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "gotoClientAccessSheet$lambda$16$lambda$15", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            TPTwoLineItemView tPTwoLineItemView = ((br) openVPNServerFragment.Y2()).f80822b;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.VPNOptionBean");
            tPTwoLineItemView.setContentText(((com.tplink.tpm5.component.more.vpn.bean.b) tag).f());
            openVPNServerFragment.P3();
            tPModalBottomSheet.dismiss();
        }
    }

    private final void P4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().G(R.string.port_service_type).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_vpn_select_options).g(new q(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        String name = OpenVPNServerFragment.class.getName();
        f0.o(name, "OpenVPNServerFragment::class.java.name");
        g10.L(childFragmentManager, name);
    }

    /* access modifiers changed from: private */
    public static final void Q4(OpenVPNServerFragment openVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(openVPNServerFragment, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        qt a10 = qt.a(view);
        f0.o(a10, "bind(view)");
        String str = "udp";
        List M = CollectionsKt__CollectionsKt.M(new com.tplink.tpm5.component.more.vpn.bean.b(str, R.string.port_protocol_udp), new com.tplink.tpm5.component.more.vpn.bean.b("tcp", R.string.port_protocol_tcp));
        if (!f0.g(((br) openVPNServerFragment.Y2()).f80831k.getContent().getText().toString(), openVPNServerFragment.getString(R.string.port_protocol_udp))) {
            str = "tcp";
        }
        com.tplink.tpm5.component.more.vpn.adapter.server.d dVar = new com.tplink.tpm5.component.more.vpn.adapter.server.d(M, str);
        dVar.g(new u(openVPNServerFragment, tPModalBottomSheet));
        a10.f84845b.setAdapter(dVar);
    }

    /* access modifiers changed from: private */
    public static final void R4(OpenVPNServerFragment openVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "gotoServiceTypeSheet$lambda$14$lambda$13", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            TPTwoLineItemView tPTwoLineItemView = ((br) openVPNServerFragment.Y2()).f80831k;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.VPNOptionBean");
            tPTwoLineItemView.setContentText(((com.tplink.tpm5.component.more.vpn.bean.b) tag).f());
            openVPNServerFragment.P3();
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final void S4(Boolean bool) {
        if (bool == null) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            return;
        }
        int i10 = 0;
        if (!f0.g(bool, Boolean.TRUE)) {
            com.tplink.design.dialog.b.f46261a.d();
            Dialog dialog = getDialog();
            String string = getString(R.string.common_save_failed);
            TPTopBar W0 = W0();
            if (W0 != null) {
                i10 = W0.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        } else if (Build.VERSION.SDK_INT >= 29) {
            com.tplink.design.dialog.b.f46261a.d();
            x2.b bVar = new x2.b(requireContext());
            bVar.d(false);
            s0 s0Var = s0.f92571a;
            String format = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{getString(R.string.vpn_server_file_save), C3().L0()}, 2));
            f0.o(format, "format(format, *args)");
            bVar.n(format);
            bVar.B(R.string.common_ok, new s());
            bVar.O();
        } else {
            b.a aVar2 = com.tplink.design.dialog.b.f46261a;
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            aVar2.H(requireContext2, Integer.valueOf(R.string.account_change_pwd_successful), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void T4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void U4(Uri uri) {
        if (f0.g(a1(), Boolean.TRUE)) {
            VPNServerBean B3 = B3();
            B3.setEnable(Boolean.valueOf(((br) Y2()).f80834n.I()));
            VPNServerViewModel C3 = C3();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            C3.O1(B3, requireContext, uri);
            return;
        }
        VPNServerViewModel C32 = C3();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        C32.A0(requireContext2, uri);
    }

    private final void V4() {
        ((br) Y2()).f80834n.setActionCheckedChangeListener(new n(this));
        ((br) Y2()).f80828h.setOnClickListener(new o(this));
        ((br) Y2()).f80824d.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public static final void W4(OpenVPNServerFragment openVPNServerFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(openVPNServerFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        openVPNServerFragment.U3(!z10);
        openVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void X4(OpenVPNServerFragment openVPNServerFragment, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "setEditListeners$lambda$11", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            openVPNServerFragment.J4();
            openVPNServerFragment.F4();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y4(OpenVPNServerFragment openVPNServerFragment, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "setEditListeners$lambda$12", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            if (f0.g(openVPNServerFragment.D3().getEnable(), Boolean.TRUE)) {
                openVPNServerFragment.Z3();
            } else {
                openVPNServerFragment.W3();
            }
        }
    }

    private final void Z4() {
        ((br) Y2()).f80826f.addTextChangedListener(new b(this));
        EditText editText = ((br) Y2()).f80826f.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new y(editText, this));
        }
        ((br) Y2()).f80831k.setOnClickListener(new z(this));
        ((br) Y2()).f80830j.addTextChangedListener(new c(this));
        EditText editText2 = ((br) Y2()).f80830j.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new a0(editText2, this));
        }
        ((br) Y2()).f80832l.addTextChangedListener(new d(this));
        EditText editText3 = ((br) Y2()).f80832l.getEditText();
        if (editText3 != null) {
            editText3.setOnFocusChangeListener(new b0(editText3, this));
        }
        ((br) Y2()).f80829i.addTextChangedListener(new e(this));
        EditText editText4 = ((br) Y2()).f80829i.getEditText();
        if (editText4 != null) {
            editText4.setOnFocusChangeListener(new k(editText4, this));
        }
        ((br) Y2()).f80822b.setOnClickListener(new l(this));
    }

    /* access modifiers changed from: private */
    public static final void a5(EditText editText, OpenVPNServerFragment openVPNServerFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(openVPNServerFragment, "this$0");
        if (z10) {
            editText.setSelection(((br) openVPNServerFragment.Y2()).f80826f.getText().length());
            ((br) openVPNServerFragment.Y2()).f80826f.setError((CharSequence) null);
        }
        openVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void b5(OpenVPNServerFragment openVPNServerFragment, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "setListeners$lambda$2", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            openVPNServerFragment.J4();
            openVPNServerFragment.P4();
        }
    }

    /* access modifiers changed from: private */
    public static final void c5(EditText editText, OpenVPNServerFragment openVPNServerFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(openVPNServerFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(((br) openVPNServerFragment.Y2()).f80830j.getText().length());
        } else {
            String text = ((br) openVPNServerFragment.Y2()).f80830j.getText();
            if (!(text.length() == 0) && !openVPNServerFragment.O3(text)) {
                tPTextField = ((br) openVPNServerFragment.Y2()).f80830j;
                str = openVPNServerFragment.getString(R.string.common_invalid_params_with_range, 1024, 65535);
                tPTextField.setError((CharSequence) str);
                openVPNServerFragment.P3();
            }
        }
        tPTextField = ((br) openVPNServerFragment.Y2()).f80830j;
        tPTextField.setError((CharSequence) str);
        openVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void d5(EditText editText, OpenVPNServerFragment openVPNServerFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(openVPNServerFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(((br) openVPNServerFragment.Y2()).f80832l.getText().length());
        } else {
            String text = ((br) openVPNServerFragment.Y2()).f80832l.getText();
            if (!(text.length() == 0) && !openVPNServerFragment.Q3(text)) {
                tPTextField = ((br) openVPNServerFragment.Y2()).f80832l;
                str = openVPNServerFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                openVPNServerFragment.P3();
            }
        }
        tPTextField = ((br) openVPNServerFragment.Y2()).f80832l;
        tPTextField.setError((CharSequence) str);
        openVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void e5(EditText editText, OpenVPNServerFragment openVPNServerFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(openVPNServerFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(((br) openVPNServerFragment.Y2()).f80829i.getText().length());
        } else {
            String text = ((br) openVPNServerFragment.Y2()).f80829i.getText();
            if (!(text.length() == 0) && !openVPNServerFragment.M3(text)) {
                tPTextField = ((br) openVPNServerFragment.Y2()).f80829i;
                str = openVPNServerFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                openVPNServerFragment.P3();
            }
        }
        tPTextField = ((br) openVPNServerFragment.Y2()).f80829i;
        tPTextField.setError((CharSequence) str);
        openVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void f5(OpenVPNServerFragment openVPNServerFragment, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/OpenVPNServerFragment", "setListeners$lambda$9", new Object[]{view}))) {
            f0.p(openVPNServerFragment, "this$0");
            openVPNServerFragment.J4();
            openVPNServerFragment.M4();
        }
    }

    /* access modifiers changed from: private */
    public static final void g5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public VPNServerBean B3() {
        String text = ((br) Y2()).f80826f.getText();
        String text2 = ((br) Y2()).f80830j.getText();
        String text3 = ((br) Y2()).f80832l.getText();
        String text4 = ((br) Y2()).f80829i.getText();
        String str = f0.g(((br) Y2()).f80831k.getContent().getText().toString(), getString(R.string.port_protocol_tcp)) ? "tcp" : "udp";
        String str2 = f0.g(((br) Y2()).f80822b.getContent().getText().toString(), getString(R.string.vpn_server_home_network_only)) ? "home" : "internet";
        if (f0.g(text, "")) {
            text = getString(R.string.vpn_server_open_vpn);
            f0.o(text, "getString(R.string.vpn_server_open_vpn)");
        }
        return new VPNServerBean(text, "openvpn", (Boolean) null, (List) null, str, str2, Integer.valueOf(Integer.parseInt(text2)), text3, text4, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048076, (u) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E4 */
    public br G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        br a10 = br.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void F3() {
        super.F3();
        C2(Integer.valueOf(R.string.vpn_server_add_open_vpn));
        S1(Integer.valueOf(R.layout.sheet_open_vpn_server));
    }

    /* access modifiers changed from: protected */
    public void H3() {
        super.H3();
        TPTextField tPTextField = ((br) Y2()).f80826f;
        String name = D3().getName();
        if (name == null) {
            name = "";
        }
        tPTextField.setText(name);
        ((br) Y2()).f80831k.setContentText(getString(f0.g(D3().getProtocol(), "tcp") ? R.string.port_protocol_tcp : R.string.port_protocol_udp));
        ((br) Y2()).f80830j.setText(D3().getPort() == null ? "1194" : String.valueOf(D3().getPort()));
        TPTextField tPTextField2 = ((br) Y2()).f80832l;
        String subnet = D3().getSubnet();
        if (subnet == null) {
            subnet = M4;
        }
        tPTextField2.setText(subnet);
        TPTextField tPTextField3 = ((br) Y2()).f80829i;
        String mask = D3().getMask();
        if (mask == null) {
            mask = "255.255.255.0";
        }
        tPTextField3.setText(mask);
        ((br) Y2()).f80822b.setContentText(getString(f0.g(D3().getClientAccessType(), "internet") ? R.string.vpn_server_internet_and_home_network : R.string.vpn_server_home_network_only));
        if (I3()) {
            ((br) Y2()).f80826f.requestFocus();
            com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
            P3();
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            TPSingleLineItemView tPSingleLineItemView = ((br) Y2()).f80834n;
            Boolean enable = D3().getEnable();
            tPSingleLineItemView.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((br) Y2()).f80834n.setVisibility(0);
            ((br) Y2()).f80833m.setVisibility(0);
            ((br) Y2()).f80827g.setVisibility(0);
            ((br) Y2()).f80824d.setVisibility(0);
            V4();
        }
        Z4();
        if (f0.g(D3().getEnable(), Boolean.FALSE)) {
            U3(true);
        }
        TextView textView = ((br) Y2()).f80833m;
        f0.o(textView, "viewBinding.openVpnServerTv");
        com.tplink.design.util.accessibility.g.g(textView).t();
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return !f0.g(((br) Y2()).f80826f.getText(), D3().getName()) || !f0.g(Boolean.valueOf(((br) Y2()).f80834n.I()), D3().getEnable()) || !f0.g(f0.g(((br) Y2()).f80831k.getContent().getText().toString(), getString(R.string.port_protocol_tcp)) ? "tcp" : "udp", D3().getProtocol()) || !f0.g(((br) Y2()).f80830j.getText(), String.valueOf(D3().getPort())) || !f0.g(((br) Y2()).f80832l.getText(), D3().getSubnet()) || !f0.g(((br) Y2()).f80829i.getText(), D3().getMask()) || !f0.g(f0.g(((br) Y2()).f80822b.getContent().getText().toString(), getString(R.string.vpn_server_home_network_only)) ? "home" : "internet", D3().getClientAccessType());
    }

    /* access modifiers changed from: protected */
    public void P3() {
        String text = ((br) Y2()).f80826f.getText();
        String text2 = ((br) Y2()).f80830j.getText();
        String text3 = ((br) Y2()).f80832l.getText();
        String text4 = ((br) Y2()).f80829i.getText();
        boolean I3 = I3();
        boolean z10 = true;
        boolean N3 = N3(text);
        if (!I3 ? !N3 || !O3(text2) || !Q3(text3) || !M3(text4) || !K3() : !N3 || !O3(text2) || !Q3(text3) || !M3(text4)) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void R3() {
        VPNServerBean B3 = B3();
        B3.setEnable(Boolean.valueOf(((br) Y2()).f80834n.I()));
        C3().L1(B3);
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void S3() {
        C3().d2("openvpn");
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(boolean z10) {
        ((br) Y2()).f80826f.setEnabled(!z10);
        ((br) Y2()).f80831k.setEnabled(!z10);
        ((br) Y2()).f80831k.getTitle().setEnabled(!z10);
        ((br) Y2()).f80831k.getContent().setEnabled(!z10);
        ((br) Y2()).f80830j.setEnabled(!z10);
        ((br) Y2()).f80832l.setEnabled(!z10);
        ((br) Y2()).f80829i.setEnabled(!z10);
        ((br) Y2()).f80822b.setEnabled(!z10);
        ((br) Y2()).f80822b.getTitle().setEnabled(!z10);
        ((br) Y2()).f80822b.getContent().setEnabled(!z10);
        ((br) Y2()).f80827g.setEnabled(!z10);
    }

    /* access modifiers changed from: protected */
    public void f4() {
        super.f4();
        C3().K0().j(getViewLifecycleOwner(), new w(new OpenVPNServerFragment$subscribeToViewModel$1(this)));
        C3().S0().j(getViewLifecycleOwner(), new x(new OpenVPNServerFragment$subscribeToViewModel$2(this)));
    }
}
