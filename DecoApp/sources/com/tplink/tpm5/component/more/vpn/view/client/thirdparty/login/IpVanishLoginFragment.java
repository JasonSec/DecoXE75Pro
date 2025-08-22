package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.libtpinappmessaging.utils.n;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.zs;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment;", "Lkotlin/d1;", "r4", "S3", "", "T3", "d4", "Q3", "", "J3", "G3", "<init>", "()V", "V2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class IpVanishLoginFragment extends ThirdPartyLoginBaseFragment {
    @NotNull
    public static final a V2 = new a((u) null);

    /* renamed from: w3  reason: collision with root package name */
    private static sb.c f69746w3;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment$a;", "", "", "vendors", "", "expired", "subscribed", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ IpVanishLoginFragment b(a aVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = true;
            }
            return aVar.a(str, z10, z11);
        }

        @NotNull
        public final IpVanishLoginFragment a(@NotNull String str, boolean z10, boolean z11) {
            f0.p(str, "vendors");
            IpVanishLoginFragment ipVanishLoginFragment = new IpVanishLoginFragment();
            Bundle bundle = new Bundle();
            ThirdPartyLoginBaseFragment.a aVar = ThirdPartyLoginBaseFragment.f69694w2;
            bundle.putString(ThirdPartyLoginBaseFragment.K3(), str);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.I3(), z10);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.F3(), z11);
            ipVanishLoginFragment.setArguments(bundle);
            return ipVanishLoginFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpVanishLoginFragment f69747a;

        b(IpVanishLoginFragment ipVanishLoginFragment) {
            this.f69747a = ipVanishLoginFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            IpVanishLoginFragment.n4(this.f69747a).f86974u.setError((CharSequence) null);
            ThirdPartyLoginBaseFragment.a4(this.f69747a, false, (String) null, 2, (Object) null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpVanishLoginFragment f69748a;

        c(IpVanishLoginFragment ipVanishLoginFragment) {
            this.f69748a = ipVanishLoginFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            IpVanishLoginFragment.n4(this.f69748a).f86964k.setError((CharSequence) null);
            ThirdPartyLoginBaseFragment.a4(this.f69748a, false, (String) null, 2, (Object) null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ zs n4(IpVanishLoginFragment ipVanishLoginFragment) {
        return (zs) ipVanishLoginFragment.Y2();
    }

    private final void r4() {
        ((zs) Y2()).f86971r.setImageResource(R.drawable.svg_ipvanish_logo);
        ((zs) Y2()).f86968o.setText(B3(R.string.vpn_client_ipvanish));
        ((zs) Y2()).f86968o.setMovementMethod(d.H().I());
        ((zs) Y2()).f86974u.V(new b(this));
        EditText editText = ((zs) Y2()).f86974u.getEditText();
        if (editText != null) {
            editText.setSingleLine();
            editText.setImeOptions(5);
            editText.setOnFocusChangeListener(new d(this));
        }
        TPInnerErrorTextField tPInnerErrorTextField = ((zs) Y2()).f86964k;
        f0.o(tPInnerErrorTextField, "viewBinding.passwordInput");
        ExtensionsKt.f(tPInnerErrorTextField);
        ((zs) Y2()).f86964k.V(new c(this));
        EditText editText2 = ((zs) Y2()).f86964k.getEditText();
        if (editText2 != null) {
            editText2.setSingleLine();
            editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText2.setImeOptions(6);
            editText2.setOnEditorActionListener(new e(this));
        }
        ((zs) Y2()).f86969p.setOnClickListener(new f(this));
        ((zs) Y2()).f86969p.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public static final void s4(IpVanishLoginFragment ipVanishLoginFragment, View view, boolean z10) {
        String str;
        TPInnerErrorTextField tPInnerErrorTextField;
        f0.p(ipVanishLoginFragment, "this$0");
        if (!z10) {
            if (xd.b.i(((zs) ipVanishLoginFragment.Y2()).f86974u.getText()) || xd.b.h(((zs) ipVanishLoginFragment.Y2()).f86974u.getText())) {
                tPInnerErrorTextField = ((zs) ipVanishLoginFragment.Y2()).f86974u;
                str = null;
            } else {
                tPInnerErrorTextField = ((zs) ipVanishLoginFragment.Y2()).f86974u;
                str = ipVanishLoginFragment.getString(R.string.quicksetup_ip_setting_username_invalid);
            }
            tPInnerErrorTextField.setError((CharSequence) str);
        }
        ((zs) ipVanishLoginFragment.Y2()).f86969p.setEnabled(ipVanishLoginFragment.T3());
    }

    /* access modifiers changed from: private */
    public static final boolean t4(IpVanishLoginFragment ipVanishLoginFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(ipVanishLoginFragment, "this$0");
        if (6 != i10 || !ipVanishLoginFragment.T3()) {
            return false;
        }
        ipVanishLoginFragment.Q3();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void u4(IpVanishLoginFragment ipVanishLoginFragment, View view) {
        if (f69746w3 == null) {
            f69746w3 = new sb.c();
        }
        if (!f69746w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment", "initLoginView$lambda$6", new Object[]{view}))) {
            f0.p(ipVanishLoginFragment, "this$0");
            ipVanishLoginFragment.Q3();
        }
    }

    /* access modifiers changed from: private */
    public static final void v4(IpVanishLoginFragment ipVanishLoginFragment, View view) {
        if (f69746w3 == null) {
            f69746w3 = new sb.c();
        }
        if (!f69746w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ipVanishLoginFragment, "this$0");
            ipVanishLoginFragment.b4();
            ((zs) ipVanishLoginFragment.Y2()).f86974u.requestFocus();
            ((zs) ipVanishLoginFragment.Y2()).f86974u.setSelectionEnd();
            FragmentActivity requireActivity = ipVanishLoginFragment.requireActivity();
            Dialog dialog = ipVanishLoginFragment.getDialog();
            Dialog dialog2 = ipVanishLoginFragment.getDialog();
            nk.b.A(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("ipvanish", Boolean.TRUE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void w4(IpVanishLoginFragment ipVanishLoginFragment, View view) {
        if (f69746w3 == null) {
            f69746w3 = new sb.c();
        }
        if (!f69746w3.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/IpVanishLoginFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(ipVanishLoginFragment, "this$0");
            ipVanishLoginFragment.N3(ThirdPartyVPNClientViewModel.f70077i2);
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("ipvanish", Boolean.FALSE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void x4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String G3() {
        return ThirdPartyVPNClientViewModel.f70093v2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String J3() {
        return ThirdPartyVPNClientViewModel.f70095w2;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        z3();
        if (n.d(requireContext())) {
            M3().z4(((zs) Y2()).f86974u.getText(), ((zs) Y2()).f86964k.getText());
            return;
        }
        String string = getString(R.string.internet_unavailable_notice);
        f0.o(string, "getString(R.string.internet_unavailable_notice)");
        Z3(true, string);
    }

    /* access modifiers changed from: protected */
    public void S3() {
        D2(getString(R.string.vpn_client_setup_third_party_vpn, getString(R.string.vpn_client_ipvanish)));
        ((zs) Y2()).f86970q.setImageResource(R.drawable.svg_ipvanish_logo);
        ((zs) Y2()).f86956c.setText(getString(R.string.vpn_client_have_third_party_account, getString(R.string.vpn_client_ipvanish)));
        ((zs) Y2()).f86956c.setOnClickListener(new b(this));
        ((zs) Y2()).f86957d.setText(getString(R.string.vpn_client_no_account, getString(R.string.vpn_client_ipvanish)));
        ((zs) Y2()).f86957d.setOnClickListener(new c(this));
        r4();
        if (H3()) {
            c4();
            return;
        }
        b4();
        ((zs) Y2()).f86974u.requestFocus();
        ((zs) Y2()).f86974u.setSelectionEnd();
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        nk.b.A(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
    }

    /* access modifiers changed from: protected */
    public boolean T3() {
        TextView textView = ((zs) Y2()).f86955b;
        f0.o(textView, "viewBinding.errorTv");
        if (textView.getVisibility() == 8) {
            return xd.b.h(((zs) Y2()).f86974u.getText()) && !xd.b.i(((zs) Y2()).f86964k.getText());
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void d4() {
        M3().o3().j(getViewLifecycleOwner(), new a(new IpVanishLoginFragment$subscribeToViewModel$1(this)));
    }
}
