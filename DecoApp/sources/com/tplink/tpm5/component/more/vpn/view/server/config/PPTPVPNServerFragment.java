package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.view.server.detail.AccountListFragment;
import com.tplink.tpm5.component.more.vpn.view.server.detail.ClientIPAddressFragment;
import gk.pr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0014J\u001a\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0014J\b\u0010\u0015\u001a\u00020\bH\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0014J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\bH\u0014R\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment;", "Lgk/pr;", "Lkotlin/d1;", "x4", "u4", "", "clientCount", "", "isAdd", "D4", "t4", "s4", "F3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "r4", "H3", "P3", "K3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "B3", "R3", "S3", "readOnly", "U3", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "V2", "Ljava/util/List;", "accountList", "<init>", "()V", "w3", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class PPTPVPNServerFragment extends VPNBaseFragment<pr> {
    private static final int E3 = 64;
    private static sb.c E4 = null;
    @NotNull
    private static final String M3 = "10.0.0.11-10.0.0.20";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f69854w3 = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull
    public List<AccountBean> V2 = new ArrayList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "settings", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment;", "a", "", "DEFAULT_CLIENT_IP", "Ljava/lang/String;", "", "MAX_NAME_LENGTH", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PPTPVPNServerFragment a(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, a.c.f59419o4);
            PPTPVPNServerFragment pPTPVPNServerFragment = new PPTPVPNServerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("vpn_server", vPNServerBean);
            pPTPVPNServerFragment.setArguments(bundle);
            return pPTPVPNServerFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PPTPVPNServerFragment f69855a;

        b(PPTPVPNServerFragment pPTPVPNServerFragment) {
            this.f69855a = pPTPVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                if (valueOf.length() > 64) {
                    tPTextField = PPTPVPNServerFragment.p4(this.f69855a).f84524l;
                    str = this.f69855a.getString(R.string.common_invalid_params_exceed_limit, 64);
                } else if (!this.f69855a.L3(valueOf)) {
                    tPTextField = PPTPVPNServerFragment.p4(this.f69855a).f84524l;
                    str = this.f69855a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69855a.P3();
            }
            PPTPVPNServerFragment.p4(this.f69855a).f84524l.setError((CharSequence) null);
            this.f69855a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment$c", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$b;", "", "clientIP", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ClientIPAddressFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PPTPVPNServerFragment f69856a;

        c(PPTPVPNServerFragment pPTPVPNServerFragment) {
            this.f69856a = pPTPVPNServerFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "clientIP");
            PPTPVPNServerFragment.p4(this.f69856a).f84521i.setContentText(str);
            this.f69856a.P3();
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment$d", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "list", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements AccountListFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PPTPVPNServerFragment f69857a;

        d(PPTPVPNServerFragment pPTPVPNServerFragment) {
            this.f69857a = pPTPVPNServerFragment;
        }

        public void a(@NotNull List<AccountBean> list) {
            f0.p(list, "list");
            this.f69857a.V2 = list;
            TextView content = PPTPVPNServerFragment.p4(this.f69857a).f84516d.getContent();
            s0 s0Var = s0.f92571a;
            int i10 = 0;
            String format = String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f69857a.V2.size())}, 1));
            f0.o(format, "format(locale, format, *args)");
            content.setText(format);
            TextView textView = PPTPVPNServerFragment.p4(this.f69857a).f84515c;
            if (!this.f69857a.V2.isEmpty()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            this.f69857a.P3();
        }
    }

    /* access modifiers changed from: private */
    public static final void A4(PPTPVPNServerFragment pPTPVPNServerFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(pPTPVPNServerFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        pPTPVPNServerFragment.s4();
        pPTPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void B4(PPTPVPNServerFragment pPTPVPNServerFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(pPTPVPNServerFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        pPTPVPNServerFragment.s4();
        pPTPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void C4(PPTPVPNServerFragment pPTPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment", "setListeners$lambda$5", new Object[]{view}))) {
            f0.p(pPTPVPNServerFragment, "this$0");
            pPTPVPNServerFragment.s4();
            if (pPTPVPNServerFragment.I3()) {
                pPTPVPNServerFragment.D4(0, true);
                return;
            }
            List<ClientBean> clientList = pPTPVPNServerFragment.D3().getClientList();
            pPTPVPNServerFragment.D4(clientList != null ? clientList.size() : 0, false);
        }
    }

    private final void D4(int i10, boolean z10) {
        AccountListFragment.a aVar = AccountListFragment.V2;
        int P0 = C3().P0();
        List<AccountBean> list = this.V2;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
        AccountListFragment a10 = aVar.a(i10, P0, (ArrayList) list, "pptpvpn", z10);
        a10.b4(new d(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, AccountListFragment.class.getName());
    }

    public static final /* synthetic */ pr p4(PPTPVPNServerFragment pPTPVPNServerFragment) {
        return (pr) pPTPVPNServerFragment.Y2();
    }

    private final void s4() {
        nk.b.x(requireActivity(), getDialog(), ((pr) Y2()).f84524l);
        ((pr) Y2()).f84524l.clearFocus();
    }

    private final boolean t4() {
        if (!this.V2.isEmpty()) {
            ((pr) Y2()).f84515c.setVisibility(8);
            return true;
        }
        ((pr) Y2()).f84515c.setVisibility(0);
        return false;
    }

    private final void u4() {
        ((pr) Y2()).f84526n.setActionCheckedChangeListener(new c0(this));
        ((pr) Y2()).f84522j.setOnClickListener(new d0(this));
    }

    /* access modifiers changed from: private */
    public static final void v4(PPTPVPNServerFragment pPTPVPNServerFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(pPTPVPNServerFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        pPTPVPNServerFragment.U3(!z10);
        pPTPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void w4(PPTPVPNServerFragment pPTPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment", "setEditListeners$lambda$7", new Object[]{view}))) {
            f0.p(pPTPVPNServerFragment, "this$0");
            if (f0.g(pPTPVPNServerFragment.D3().getEnable(), Boolean.TRUE)) {
                pPTPVPNServerFragment.Z3();
            } else {
                pPTPVPNServerFragment.W3();
            }
        }
    }

    private final void x4() {
        ((pr) Y2()).f84524l.addTextChangedListener(new b(this));
        EditText editText = ((pr) Y2()).f84524l.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new e0(editText, this));
        }
        ((pr) Y2()).f84520h.setOnClickListener(new f0(this));
        ((pr) Y2()).f84517e.setActionCheckedChangeListener(new g0(this));
        ((pr) Y2()).f84518f.setActionCheckedChangeListener(new h0(this));
        ((pr) Y2()).f84516d.setOnClickListener(new i0(this));
    }

    /* access modifiers changed from: private */
    public static final void y4(EditText editText, PPTPVPNServerFragment pPTPVPNServerFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(pPTPVPNServerFragment, "this$0");
        if (z10) {
            editText.setSelection(((pr) pPTPVPNServerFragment.Y2()).f84524l.getText().length());
            ((pr) pPTPVPNServerFragment.Y2()).f84524l.setError((CharSequence) null);
        }
        pPTPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void z4(PPTPVPNServerFragment pPTPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/PPTPVPNServerFragment", "setListeners$lambda$2", new Object[]{view}))) {
            f0.p(pPTPVPNServerFragment, "this$0");
            pPTPVPNServerFragment.s4();
            ClientIPAddressFragment a10 = ClientIPAddressFragment.f69989w2.a(((pr) pPTPVPNServerFragment.Y2()).f84521i.getContent().getText().toString(), pPTPVPNServerFragment.C3().Q0());
            a10.M3(new c(pPTPVPNServerFragment));
            FragmentManager childFragmentManager = pPTPVPNServerFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, ClientIPAddressFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public VPNServerBean B3() {
        String text = ((pr) Y2()).f84524l.getText();
        String obj = ((pr) Y2()).f84521i.getContent().getText().toString();
        boolean I = ((pr) Y2()).f84517e.I();
        boolean I2 = ((pr) Y2()).f84518f.I();
        if (f0.g(text, "")) {
            text = getString(R.string.port_service_type_pptp);
            f0.o(text, "getString(R.string.port_service_type_pptp)");
        }
        return new VPNServerBean(text, "pptpvpn", (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, Boolean.valueOf(I), Boolean.valueOf(I2), (IpSecBean) null, obj, this.V2, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1034748, (u) null);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        super.F3();
        D2(getString(R.string.vpn_server_add_vpn, getString(R.string.port_service_type_pptp)));
        S1(Integer.valueOf(R.layout.sheet_pptp_vpn_server));
    }

    /* access modifiers changed from: protected */
    public void H3() {
        super.H3();
        List<AccountBean> accountList = D3().getAccountList();
        if (accountList == null) {
            accountList = this.V2;
        }
        this.V2 = accountList;
        TPTextField tPTextField = ((pr) Y2()).f84524l;
        String name = D3().getName();
        if (name == null) {
            name = "";
        }
        tPTextField.setText(name);
        TPTwoLineItemView tPTwoLineItemView = ((pr) Y2()).f84521i;
        String clientIP = D3().getClientIP();
        if (clientIP == null) {
            clientIP = M3;
        }
        tPTwoLineItemView.setContentText(clientIP);
        TPSingleLineItemView tPSingleLineItemView = ((pr) Y2()).f84517e;
        Boolean netBIOS = D3().getNetBIOS();
        tPSingleLineItemView.setActionChecked(netBIOS != null ? netBIOS.booleanValue() : true);
        TPSingleLineItemView tPSingleLineItemView2 = ((pr) Y2()).f84518f;
        Boolean unencryptedAccess = D3().getUnencryptedAccess();
        tPSingleLineItemView2.setActionChecked(unencryptedAccess != null ? unencryptedAccess.booleanValue() : true);
        TPTwoLineItemView tPTwoLineItemView2 = ((pr) Y2()).f84516d;
        s0 s0Var = s0.f92571a;
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[1];
        List<AccountBean> accountList2 = D3().getAccountList();
        objArr[0] = Integer.valueOf(accountList2 != null ? accountList2.size() : 0);
        String format = String.format(locale, "%d", Arrays.copyOf(objArr, 1));
        f0.o(format, "format(locale, format, *args)");
        tPTwoLineItemView2.setContentText(format);
        ((pr) Y2()).f84515c.setVisibility(this.V2.isEmpty() ? 0 : 8);
        if (I3()) {
            ((pr) Y2()).f84524l.requestFocus();
            com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            ((pr) Y2()).f84526n.setVisibility(0);
            TPSingleLineItemView tPSingleLineItemView3 = ((pr) Y2()).f84526n;
            Boolean enable = D3().getEnable();
            tPSingleLineItemView3.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((pr) Y2()).f84525m.setVisibility(0);
            ((pr) Y2()).f84522j.setVisibility(0);
            u4();
        }
        x4();
        if (f0.g(D3().getEnable(), Boolean.FALSE)) {
            U3(true);
        }
        TextView textView = ((pr) Y2()).f84525m;
        f0.o(textView, "viewBinding.pptpVpnServerTv");
        g.g(textView).t();
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return !f0.g(((pr) Y2()).f84524l.getText(), D3().getName()) || !f0.g(Boolean.valueOf(((pr) Y2()).f84526n.I()), D3().getEnable()) || !f0.g(((pr) Y2()).f84521i.getContent().getText().toString(), D3().getClientIP()) || !f0.g(Boolean.valueOf(((pr) Y2()).f84517e.I()), D3().getNetBIOS()) || !f0.g(Boolean.valueOf(((pr) Y2()).f84518f.I()), D3().getUnencryptedAccess());
    }

    /* access modifiers changed from: protected */
    public void P3() {
        String text = ((pr) Y2()).f84524l.getText();
        String obj = ((pr) Y2()).f84521i.getContent().getText().toString();
        boolean I3 = I3();
        boolean z10 = true;
        boolean N3 = N3(text);
        if (!I3 ? !N3 || !J3(obj) || !t4() || !K3() : !N3 || !J3(obj) || !t4()) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void R3() {
        VPNServerBean B3 = B3();
        B3.setEnable(Boolean.valueOf(((pr) Y2()).f84526n.I()));
        B3.setAccountList((List<AccountBean>) null);
        C3().L1(B3);
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void S3() {
        C3().d2("pptpvpn");
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(boolean z10) {
        ((pr) Y2()).f84524l.setEnabled(!z10);
        ((pr) Y2()).f84520h.setEnabled(!z10);
        ((pr) Y2()).f84521i.getTitle().setEnabled(!z10);
        ((pr) Y2()).f84521i.getContent().setEnabled(!z10);
        ((pr) Y2()).f84519g.setEnabled(!z10);
        ((pr) Y2()).f84517e.getTitle().setEnabled(!z10);
        ((pr) Y2()).f84517e.getActionSwitch().setEnabled(!z10);
        ((pr) Y2()).f84518f.getTitle().setEnabled(!z10);
        ((pr) Y2()).f84518f.getActionSwitch().setEnabled(!z10);
        ((pr) Y2()).f84514b.setEnabled(!z10);
        ((pr) Y2()).f84516d.getTitle().setEnabled(!z10);
        ((pr) Y2()).f84516d.getContent().setEnabled(!z10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: r4 */
    public pr G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        pr a10 = pr.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
