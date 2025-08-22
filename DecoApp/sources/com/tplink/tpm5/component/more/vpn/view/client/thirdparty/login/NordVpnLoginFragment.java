package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tplink.libtpinappmessaging.utils.n;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import com.tplink.tpm5.util.spannable.d;
import gk.zs;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment;", "Lkotlin/d1;", "q4", "S3", "", "T3", "d4", "Q3", "", "J3", "G3", "<init>", "()V", "V2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NordVpnLoginFragment extends ThirdPartyLoginBaseFragment {
    @NotNull
    public static final a V2 = new a((u) null);

    /* renamed from: w3  reason: collision with root package name */
    private static c f69749w3;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment$a;", "", "", "vendors", "", "expired", "subscribed", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ NordVpnLoginFragment b(a aVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = true;
            }
            return aVar.a(str, z10, z11);
        }

        @NotNull
        public final NordVpnLoginFragment a(@NotNull String str, boolean z10, boolean z11) {
            f0.p(str, "vendors");
            NordVpnLoginFragment nordVpnLoginFragment = new NordVpnLoginFragment();
            Bundle bundle = new Bundle();
            ThirdPartyLoginBaseFragment.a aVar = ThirdPartyLoginBaseFragment.f69694w2;
            bundle.putString(ThirdPartyLoginBaseFragment.K3(), str);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.I3(), z10);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.F3(), z11);
            nordVpnLoginFragment.setArguments(bundle);
            return nordVpnLoginFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NordVpnLoginFragment f69750a;

        b(NordVpnLoginFragment nordVpnLoginFragment) {
            this.f69750a = nordVpnLoginFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            NordVpnLoginFragment.n4(this.f69750a).f86960g.setError((CharSequence) null);
            NordVpnLoginFragment.n4(this.f69750a).f86961h.setEnabled(this.f69750a.T3());
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ zs n4(NordVpnLoginFragment nordVpnLoginFragment) {
        return (zs) nordVpnLoginFragment.Y2();
    }

    private final void q4() {
        ((zs) Y2()).f86971r.setImageResource(R.drawable.svg_nordvpn_logo);
        ((zs) Y2()).f86963j.setText(B3(R.string.vpn_client_nord_vpn));
        ((zs) Y2()).f86963j.setMovementMethod(d.H().I());
        ((zs) Y2()).f86960g.V(new b(this));
        EditText editText = ((zs) Y2()).f86960g.getEditText();
        if (editText != null) {
            editText.setSingleLine();
            editText.setImeOptions(6);
            editText.setOnEditorActionListener(new j(this));
        }
        ((zs) Y2()).f86958e.setOnClickListener(new k(this));
        ((zs) Y2()).f86961h.setOnClickListener(new l(this));
        ((zs) Y2()).f86961h.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public static final boolean r4(NordVpnLoginFragment nordVpnLoginFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(nordVpnLoginFragment, "this$0");
        if (6 != i10 || !nordVpnLoginFragment.T3()) {
            return false;
        }
        nordVpnLoginFragment.Q3();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void s4(NordVpnLoginFragment nordVpnLoginFragment, View view) {
        if (f69749w3 == null) {
            f69749w3 = new c();
        }
        if (!f69749w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment", "initLoginView$lambda$4", new Object[]{view}))) {
            f0.p(nordVpnLoginFragment, "this$0");
            nordVpnLoginFragment.N3(ThirdPartyVPNClientViewModel.f70089sa);
            sk.c.k().u(a.b.Q0, a.C0470a.I4);
        }
    }

    /* access modifiers changed from: private */
    public static final void t4(NordVpnLoginFragment nordVpnLoginFragment, View view) {
        if (f69749w3 == null) {
            f69749w3 = new c();
        }
        if (!f69749w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment", "initLoginView$lambda$5", new Object[]{view}))) {
            f0.p(nordVpnLoginFragment, "this$0");
            nordVpnLoginFragment.Q3();
        }
    }

    /* access modifiers changed from: private */
    public static final void u4(NordVpnLoginFragment nordVpnLoginFragment, View view) {
        if (f69749w3 == null) {
            f69749w3 = new c();
        }
        if (!f69749w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(nordVpnLoginFragment, "this$0");
            nordVpnLoginFragment.b4();
            ((zs) nordVpnLoginFragment.Y2()).f86960g.requestFocus();
            EditText editText = ((zs) nordVpnLoginFragment.Y2()).f86960g.getEditText();
            if (editText != null) {
                editText.setSelection(((zs) nordVpnLoginFragment.Y2()).f86960g.getText().length());
            }
            FragmentActivity requireActivity = nordVpnLoginFragment.requireActivity();
            Dialog dialog = nordVpnLoginFragment.getDialog();
            Dialog dialog2 = nordVpnLoginFragment.getDialog();
            nk.b.A(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("nordvpn", Boolean.TRUE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void v4(NordVpnLoginFragment nordVpnLoginFragment, View view) {
        if (f69749w3 == null) {
            f69749w3 = new c();
        }
        if (!f69749w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/NordVpnLoginFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(nordVpnLoginFragment, "this$0");
            nordVpnLoginFragment.N3(ThirdPartyVPNClientViewModel.G6);
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("nordvpn", Boolean.FALSE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void w4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String G3() {
        return ThirdPartyVPNClientViewModel.P7;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String J3() {
        return ThirdPartyVPNClientViewModel.S7;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        z3();
        if (n.d(requireContext())) {
            M3().i5(((zs) Y2()).f86960g.getText());
            return;
        }
        ((zs) Y2()).f86960g.setError((CharSequence) getString(R.string.internet_unavailable_notice));
        ((zs) Y2()).f86961h.setEnabled(T3());
    }

    /* access modifiers changed from: protected */
    public void S3() {
        String str;
        if (E3()) {
            str = getString(R.string.vpn_client_edit_vpn, getString(R.string.vpn_client_nord_vpn));
        } else {
            str = getString(R.string.vpn_client_setup_third_party_vpn, getString(R.string.vpn_client_nord_vpn));
        }
        D2(str);
        ((zs) Y2()).f86970q.setImageResource(R.drawable.svg_nordvpn_logo);
        ((zs) Y2()).f86956c.setText(R.string.vpn_client_login_with_token);
        ((zs) Y2()).f86956c.setOnClickListener(new h(this));
        ((zs) Y2()).f86957d.setText(getString(R.string.vpn_client_no_account, getString(R.string.vpn_client_nord_vpn)));
        ((zs) Y2()).f86957d.setOnClickListener(new i(this));
        q4();
        c4();
    }

    /* access modifiers changed from: protected */
    public boolean T3() {
        return !xd.b.i(((zs) Y2()).f86960g.getText());
    }

    /* access modifiers changed from: protected */
    public void d4() {
        M3().A3().j(getViewLifecycleOwner(), new g(new NordVpnLoginFragment$subscribeToViewModel$1(this)));
    }
}
