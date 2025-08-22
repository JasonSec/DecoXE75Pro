package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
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
import com.tplink.tpm5.component.more.vpn.view.common.IPSecPreSharedKeyFragment;
import com.tplink.tpm5.component.more.vpn.view.server.detail.AccountListFragment;
import com.tplink.tpm5.component.more.vpn.view.server.detail.ClientIPAddressFragment;
import gk.lp;
import gk.qt;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0017\u001a\u00020\u0003H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\b\u0010\u0019\u001a\u00020\tH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0014J\b\u0010\u001d\u001a\u00020\u0003H\u0014J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\tH\u0014R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment;", "Lgk/lp;", "Lkotlin/d1;", "D4", "A4", "v4", "", "psk", "", "z4", "", "clientCount", "isAdd", "J4", "y4", "u4", "F3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t4", "H3", "P3", "K3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "B3", "R3", "S3", "readOnly", "U3", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "V2", "Ljava/util/List;", "accountList", "<init>", "()V", "w3", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class L2TPVPNServerFragment extends VPNBaseFragment<lp> {
    private static final int E3 = 64;
    private static sb.c E4 = null;
    @NotNull
    private static final String M3 = "10.9.0.11-10.9.0.20";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f69844w3 = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull
    public List<AccountBean> V2 = new ArrayList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "settings", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment;", "a", "", "DEFAULT_CLIENT_IP", "Ljava/lang/String;", "", "MAX_NAME_LENGTH", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final L2TPVPNServerFragment a(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, a.c.f59419o4);
            L2TPVPNServerFragment l2TPVPNServerFragment = new L2TPVPNServerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("vpn_server", vPNServerBean);
            l2TPVPNServerFragment.setArguments(bundle);
            return l2TPVPNServerFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ L2TPVPNServerFragment f69845a;

        b(L2TPVPNServerFragment l2TPVPNServerFragment) {
            this.f69845a = l2TPVPNServerFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                if (valueOf.length() > 64) {
                    tPTextField = L2TPVPNServerFragment.r4(this.f69845a).f83570i;
                    str = this.f69845a.getString(R.string.common_invalid_params_exceed_limit, 64);
                } else if (!this.f69845a.L3(valueOf)) {
                    tPTextField = L2TPVPNServerFragment.r4(this.f69845a).f83570i;
                    str = this.f69845a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69845a.P3();
            }
            L2TPVPNServerFragment.r4(this.f69845a).f83570i.setError((CharSequence) null);
            this.f69845a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment$c", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$b;", "", "clientIP", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ClientIPAddressFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ L2TPVPNServerFragment f69846a;

        c(L2TPVPNServerFragment l2TPVPNServerFragment) {
            this.f69846a = l2TPVPNServerFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "clientIP");
            L2TPVPNServerFragment.r4(this.f69846a).f83567f.setContentText(str);
            this.f69846a.P3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment$d", "Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$b;", "", "psk", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements IPSecPreSharedKeyFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ L2TPVPNServerFragment f69847a;

        d(L2TPVPNServerFragment l2TPVPNServerFragment) {
            this.f69847a = l2TPVPNServerFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "psk");
            L2TPVPNServerFragment.r4(this.f69847a).f83573l.setContentText(str);
            this.f69847a.P3();
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment$e", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "list", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements AccountListFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ L2TPVPNServerFragment f69848a;

        e(L2TPVPNServerFragment l2TPVPNServerFragment) {
            this.f69848a = l2TPVPNServerFragment;
        }

        public void a(@NotNull List<AccountBean> list) {
            f0.p(list, "list");
            this.f69848a.V2 = list;
            TextView content = L2TPVPNServerFragment.r4(this.f69848a).f83565d.getContent();
            s0 s0Var = s0.f92571a;
            int i10 = 0;
            String format = String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f69848a.V2.size())}, 1));
            f0.o(format, "format(locale, format, *args)");
            content.setText(format);
            TextView textView = L2TPVPNServerFragment.r4(this.f69848a).f83564c;
            if (!this.f69848a.V2.isEmpty()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            this.f69848a.P3();
        }
    }

    private final void A4() {
        ((lp) Y2()).f83575n.setActionCheckedChangeListener(new a(this));
        ((lp) Y2()).f83568g.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void B4(L2TPVPNServerFragment l2TPVPNServerFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(l2TPVPNServerFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        l2TPVPNServerFragment.U3(!z10);
        l2TPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void C4(L2TPVPNServerFragment l2TPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "setEditListeners$lambda$7", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            if (f0.g(l2TPVPNServerFragment.D3().getEnable(), Boolean.TRUE)) {
                l2TPVPNServerFragment.Z3();
            } else {
                l2TPVPNServerFragment.W3();
            }
        }
    }

    private final void D4() {
        ((lp) Y2()).f83570i.addTextChangedListener(new b(this));
        EditText editText = ((lp) Y2()).f83570i.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new e(editText, this));
        }
        ((lp) Y2()).f83567f.setOnClickListener(new f(this));
        ((lp) Y2()).f83571j.setOnClickListener(new g(this));
        ((lp) Y2()).f83573l.setOnClickListener(new h(this));
        ((lp) Y2()).f83565d.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void E4(EditText editText, L2TPVPNServerFragment l2TPVPNServerFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(l2TPVPNServerFragment, "this$0");
        if (z10) {
            editText.setSelection(((lp) l2TPVPNServerFragment.Y2()).f83570i.getText().length());
            ((lp) l2TPVPNServerFragment.Y2()).f83570i.setError((CharSequence) null);
        }
        l2TPVPNServerFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void F4(L2TPVPNServerFragment l2TPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "setListeners$lambda$2", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            l2TPVPNServerFragment.u4();
            ClientIPAddressFragment a10 = ClientIPAddressFragment.f69989w2.a(((lp) l2TPVPNServerFragment.Y2()).f83567f.getContent().getText().toString(), l2TPVPNServerFragment.C3().N0());
            a10.M3(new c(l2TPVPNServerFragment));
            FragmentManager childFragmentManager = l2TPVPNServerFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, ClientIPAddressFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void G4(L2TPVPNServerFragment l2TPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "setListeners$lambda$3", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            l2TPVPNServerFragment.u4();
            l2TPVPNServerFragment.v4();
        }
    }

    /* access modifiers changed from: private */
    public static final void H4(L2TPVPNServerFragment l2TPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "setListeners$lambda$4", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            l2TPVPNServerFragment.u4();
            String obj = ((lp) l2TPVPNServerFragment.Y2()).f83573l.getContent().getText().toString();
            if (f0.g(obj, l2TPVPNServerFragment.getString(R.string.common_required))) {
                obj = "";
            }
            IPSecPreSharedKeyFragment a10 = IPSecPreSharedKeyFragment.f69823b2.a(obj);
            a10.B3(new d(l2TPVPNServerFragment));
            FragmentManager childFragmentManager = l2TPVPNServerFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, IPSecPreSharedKeyFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void I4(L2TPVPNServerFragment l2TPVPNServerFragment, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "setListeners$lambda$5", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            l2TPVPNServerFragment.u4();
            if (l2TPVPNServerFragment.I3()) {
                l2TPVPNServerFragment.J4(0, true);
                return;
            }
            List<ClientBean> clientList = l2TPVPNServerFragment.D3().getClientList();
            l2TPVPNServerFragment.J4(clientList != null ? clientList.size() : 0, false);
        }
    }

    private final void J4(int i10, boolean z10) {
        AccountListFragment.a aVar = AccountListFragment.V2;
        int M0 = C3().M0();
        List<AccountBean> list = this.V2;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
        AccountListFragment a10 = aVar.a(i10, M0, (ArrayList) list, "l2tpvpn", z10);
        a10.b4(new e(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, AccountListFragment.class.getName());
    }

    public static final /* synthetic */ lp r4(L2TPVPNServerFragment l2TPVPNServerFragment) {
        return (lp) l2TPVPNServerFragment.Y2();
    }

    private final void u4() {
        nk.b.x(requireActivity(), getDialog(), ((lp) Y2()).f83570i);
        ((lp) Y2()).f83570i.clearFocus();
    }

    private final void v4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().G(R.string.vpn_server_ipsec_encryption).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_vpn_select_options).g(new d(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        String name = L2TPVPNServerFragment.class.getName();
        f0.o(name, "L2TPVPNServerFragment::class.java.name");
        g10.L(childFragmentManager, name);
    }

    /* access modifiers changed from: private */
    public static final void w4(L2TPVPNServerFragment l2TPVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(l2TPVPNServerFragment, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        qt a10 = qt.a(view);
        f0.o(a10, "bind(view)");
        String str = "Encrypted";
        List M = CollectionsKt__CollectionsKt.M(new com.tplink.tpm5.component.more.vpn.bean.b(str, R.string.vpn_server_encrypted), new com.tplink.tpm5.component.more.vpn.bean.b("Unencrypted", R.string.vpn_server_unencrypted));
        if (f0.g(((lp) l2TPVPNServerFragment.Y2()).f83571j.getContent().getText().toString(), l2TPVPNServerFragment.getString(R.string.vpn_server_unencrypted))) {
            str = "Unencrypted";
        }
        com.tplink.tpm5.component.more.vpn.adapter.server.d dVar = new com.tplink.tpm5.component.more.vpn.adapter.server.d(M, str);
        dVar.g(new c(l2TPVPNServerFragment, tPModalBottomSheet));
        a10.f84845b.setAdapter(dVar);
    }

    /* access modifiers changed from: private */
    public static final void x4(L2TPVPNServerFragment l2TPVPNServerFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/L2TPVPNServerFragment", "gotoEncryptionSheet$lambda$9$lambda$8", new Object[]{view}))) {
            f0.p(l2TPVPNServerFragment, "this$0");
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.VPNOptionBean");
            if (f0.g(((com.tplink.tpm5.component.more.vpn.bean.b) tag).e(), "Encrypted")) {
                ((lp) l2TPVPNServerFragment.Y2()).f83571j.K(true);
                ((lp) l2TPVPNServerFragment.Y2()).f83573l.setVisibility(0);
            } else {
                ((lp) l2TPVPNServerFragment.Y2()).f83571j.K(false);
                ((lp) l2TPVPNServerFragment.Y2()).f83573l.setVisibility(8);
            }
            TextView content = ((lp) l2TPVPNServerFragment.Y2()).f83571j.getContent();
            Object tag2 = view.getTag();
            f0.n(tag2, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.VPNOptionBean");
            content.setText(((com.tplink.tpm5.component.more.vpn.bean.b) tag2).f());
            l2TPVPNServerFragment.P3();
            tPModalBottomSheet.dismiss();
        }
    }

    private final boolean y4() {
        if (!this.V2.isEmpty()) {
            ((lp) Y2()).f83564c.setVisibility(8);
            return true;
        }
        ((lp) Y2()).f83564c.setVisibility(0);
        return false;
    }

    private final boolean z4(String str) {
        TPTwoLineItemView tPTwoLineItemView = ((lp) Y2()).f83573l;
        f0.o(tPTwoLineItemView, "viewBinding.l2tpVpnServerKeyTw");
        if (tPTwoLineItemView.getVisibility() == 0) {
            return !f0.g(str, "") && !f0.g(str, getString(R.string.common_required));
        }
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public VPNServerBean B3() {
        String text = ((lp) Y2()).f83570i.getText();
        String obj = ((lp) Y2()).f83567f.getContent().getText().toString();
        IpSecBean ipSecBean = f0.g(((lp) Y2()).f83571j.getContent().getText().toString(), getString(R.string.vpn_server_encrypted)) ? new IpSecBean(true, ((lp) Y2()).f83573l.getContent().getText().toString()) : new IpSecBean(false, (String) null);
        if (f0.g(text, "")) {
            text = getString(R.string.advanced_ipv4_l2tp);
            f0.o(text, "getString(R.string.advanced_ipv4_l2tp)");
        }
        return new VPNServerBean(text, "l2tpvpn", (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, ipSecBean, obj, this.V2, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1034236, (u) null);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        super.F3();
        D2(getString(R.string.vpn_server_add_vpn, getString(R.string.vpn_server_l2tp_ipsec)));
        S1(Integer.valueOf(R.layout.sheet_l2tp_vpn_server));
    }

    /* access modifiers changed from: protected */
    public void H3() {
        int i10;
        super.H3();
        List<AccountBean> accountList = D3().getAccountList();
        if (accountList == null) {
            accountList = this.V2;
        }
        this.V2 = accountList;
        TPTextField tPTextField = ((lp) Y2()).f83570i;
        String name = D3().getName();
        if (name == null) {
            name = "";
        }
        tPTextField.setText(name);
        TPTwoLineItemView tPTwoLineItemView = ((lp) Y2()).f83567f;
        String clientIP = D3().getClientIP();
        if (clientIP == null) {
            clientIP = M3;
        }
        tPTwoLineItemView.setContentText(clientIP);
        TPTwoLineItemView tPTwoLineItemView2 = ((lp) Y2()).f83571j;
        IpSecBean ipSec = D3().getIpSec();
        int i11 = 8;
        if (ipSec != null && !ipSec.getEncryption()) {
            ((lp) Y2()).f83571j.K(false);
            ((lp) Y2()).f83573l.setVisibility(8);
            i10 = R.string.vpn_server_unencrypted;
        } else {
            i10 = R.string.vpn_server_encrypted;
        }
        tPTwoLineItemView2.setContentText(i10);
        IpSecBean ipSec2 = D3().getIpSec();
        String str = null;
        if ((ipSec2 != null ? ipSec2.getPsk() : null) != null) {
            TPTwoLineItemView tPTwoLineItemView3 = ((lp) Y2()).f83573l;
            IpSecBean ipSec3 = D3().getIpSec();
            if (ipSec3 != null) {
                str = ipSec3.getPsk();
            }
            tPTwoLineItemView3.setContentText(str);
        }
        TPTwoLineItemView tPTwoLineItemView4 = ((lp) Y2()).f83565d;
        s0 s0Var = s0.f92571a;
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[1];
        List<AccountBean> accountList2 = D3().getAccountList();
        objArr[0] = Integer.valueOf(accountList2 != null ? accountList2.size() : 0);
        String format = String.format(locale, "%d", Arrays.copyOf(objArr, 1));
        f0.o(format, "format(locale, format, *args)");
        tPTwoLineItemView4.setContentText(format);
        TextView textView = ((lp) Y2()).f83564c;
        if (this.V2.isEmpty()) {
            i11 = 0;
        }
        textView.setVisibility(i11);
        if (I3()) {
            ((lp) Y2()).f83570i.requestFocus();
            com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            TPSingleLineItemView tPSingleLineItemView = ((lp) Y2()).f83575n;
            Boolean enable = D3().getEnable();
            tPSingleLineItemView.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((lp) Y2()).f83575n.setVisibility(0);
            ((lp) Y2()).f83574m.setVisibility(0);
            ((lp) Y2()).f83568g.setVisibility(0);
            A4();
        }
        D4();
        if (f0.g(D3().getEnable(), Boolean.FALSE)) {
            U3(true);
        }
        TextView textView2 = ((lp) Y2()).f83574m;
        f0.o(textView2, "viewBinding.l2tpVpnServerTv");
        g.g(textView2).t();
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        String text = ((lp) Y2()).f83570i.getText();
        String obj = ((lp) Y2()).f83567f.getContent().getText().toString();
        boolean I = ((lp) Y2()).f83575n.I();
        boolean g10 = f0.g(((lp) Y2()).f83571j.getContent().getText().toString(), getString(R.string.vpn_server_encrypted));
        String obj2 = ((lp) Y2()).f83573l.getContent().getText().toString();
        if (!f0.g(text, D3().getName()) || !f0.g(Boolean.valueOf(I), D3().getEnable()) || !f0.g(obj, D3().getClientIP())) {
            return true;
        }
        IpSecBean ipSec = D3().getIpSec();
        if (!(ipSec != null && g10 == ipSec.getEncryption())) {
            return true;
        }
        IpSecBean ipSec2 = D3().getIpSec();
        return !f0.g(obj2, ipSec2 != null ? ipSec2.getPsk() : null);
    }

    /* access modifiers changed from: protected */
    public void P3() {
        String text = ((lp) Y2()).f83570i.getText();
        String obj = ((lp) Y2()).f83567f.getContent().getText().toString();
        String obj2 = ((lp) Y2()).f83573l.getContent().getText().toString();
        boolean I3 = I3();
        boolean z10 = true;
        boolean N3 = N3(text);
        if (!I3 ? !N3 || !J3(obj) || !y4() || !z4(obj2) || !K3() : !N3 || !J3(obj) || !y4() || !z4(obj2)) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void R3() {
        VPNServerBean B3 = B3();
        B3.setEnable(Boolean.valueOf(((lp) Y2()).f83575n.I()));
        B3.setAccountList((List<AccountBean>) null);
        C3().L1(B3);
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void S3() {
        C3().d2("l2tpvpn");
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(boolean z10) {
        ((lp) Y2()).f83570i.setEnabled(!z10);
        ((lp) Y2()).f83567f.setEnabled(!z10);
        ((lp) Y2()).f83567f.getTitle().setEnabled(!z10);
        ((lp) Y2()).f83567f.getContent().setEnabled(!z10);
        ((lp) Y2()).f83571j.setEnabled(!z10);
        ((lp) Y2()).f83571j.getTitle().setEnabled(!z10);
        ((lp) Y2()).f83571j.getContent().setEnabled(!z10);
        ((lp) Y2()).f83573l.setEnabled(!z10);
        ((lp) Y2()).f83573l.getTitle().setEnabled(!z10);
        ((lp) Y2()).f83573l.getContent().setEnabled(!z10);
        ((lp) Y2()).f83563b.setEnabled(!z10);
        ((lp) Y2()).f83565d.getTitle().setEnabled(!z10);
        ((lp) Y2()).f83565d.getContent().setEnabled(!z10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t4 */
    public lp G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        lp a10 = lp.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
