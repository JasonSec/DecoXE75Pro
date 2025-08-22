package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.config.VPNServerBaseFragment;
import gk.nt;
import gk.st;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\u0002H\u0014J\b\u0010\f\u001a\u00020\u0002H\u0014¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/PptpVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment;", "Lkotlin/d1;", "V4", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "U4", "j4", "w4", "o4", "", "l4", "R3", "r4", "<init>", "()V", "G6", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class PptpVpnFragment extends VPNServerBaseFragment {
    @NotNull
    public static final a G6 = new a((u) null);
    private static c P7;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/PptpVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "", "id", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/PptpVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PptpVpnFragment a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str) {
            f0.p(serverSettingBean, "setting");
            f0.p(str, "id");
            PptpVpnFragment pptpVpnFragment = new PptpVpnFragment();
            Bundle bundle = new Bundle();
            VPNServerBaseFragment.a aVar = VPNServerBaseFragment.f69520w2;
            bundle.putParcelable(VPNServerBaseFragment.f4(), serverSettingBean);
            bundle.putString(VPNServerBaseFragment.V3(), str);
            pptpVpnFragment.setArguments(bundle);
            return pptpVpnFragment;
        }
    }

    private final ServerSettingBean U4() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        if (f0.g(text, "")) {
            text = getString(R.string.port_service_type_pptp);
            f0.o(text, "{\n            getString(…vice_type_pptp)\n        }");
        }
        String str = text;
        String str2 = f0.g(text2, "") ? null : text2;
        String str3 = f0.g(text3, "") ? null : text3;
        String text4 = ((st) Y2()).f85366q.getText();
        CharSequence text5 = ((st) Y2()).f85357h.getContent().getText();
        return new ServerSettingBean(Z3().getId(), "pptpvpn", (String) null, str, (String) null, (String) null, (String) null, text4, (VpnServerConfigBean) null, str2, str3, (String) null, (String) null, (String) null, f0.g(text5, getString(R.string.advanced_ipv6_address_type_auto)) ? "auto" : f0.g(text5, getString(R.string.vpn_client_max_mppe)) ? "max" : "none", (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134199668, (u) null);
    }

    private final void V4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().G(R.string.vpn_client_encryption).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_vpn_client_encryption).g(new i(this));
        FragmentManager B0 = requireActivity().B0();
        f0.o(B0, "requireActivity().supportFragmentManager");
        g10.L(B0, "PPTP_Encryption_ModalSheet");
    }

    /* access modifiers changed from: private */
    public static final void W4(PptpVpnFragment pptpVpnFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(pptpVpnFragment, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        nt a10 = nt.a(view);
        f0.o(a10, "bind(view)");
        String obj = ((st) pptpVpnFragment.Y2()).f85357h.getContent().getText().toString();
        com.tplink.tpm5.component.more.vpn.adapter.client.c cVar = new com.tplink.tpm5.component.more.vpn.adapter.client.c(f0.g(obj, pptpVpnFragment.getString(R.string.advanced_ipv6_address_type_auto)) ? "auto" : f0.g(obj, pptpVpnFragment.getString(R.string.vpn_client_max_mppe)) ? "max" : "none");
        cVar.g(new k(pptpVpnFragment, tPModalBottomSheet));
        a10.f83975b.setAdapter(cVar);
    }

    /* access modifiers changed from: private */
    public static final void X4(PptpVpnFragment pptpVpnFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (P7 == null) {
            P7 = new c();
        }
        if (!P7.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/PptpVpnFragment", "gotoEncryption$lambda$2$lambda$1", new Object[]{view}))) {
            f0.p(pptpVpnFragment, "this$0");
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            TPTwoLineItemView tPTwoLineItemView = ((st) pptpVpnFragment.Y2()).f85357h;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type kotlin.Int");
            tPTwoLineItemView.setContentText(((Integer) tag).intValue());
            tPModalBottomSheet.dismiss();
            pptpVpnFragment.o4();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y4(PptpVpnFragment pptpVpnFragment, View view) {
        if (P7 == null) {
            P7 = new c();
        }
        if (!P7.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/PptpVpnFragment", "setListeners$lambda$0", new Object[]{view}))) {
            f0.p(pptpVpnFragment, "this$0");
            pptpVpnFragment.T3();
            pptpVpnFragment.V4();
        }
    }

    /* access modifiers changed from: protected */
    public void R3() {
        g4().N(U4(), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    public void j4() {
        super.j4();
        if (k4()) {
            C2(Integer.valueOf(R.string.vpn_client_add_pptp));
        }
        EditText editText = ((st) Y2()).f85360k.getEditText();
        if (editText != null) {
            editText.setHint(getString(R.string.port_service_type_pptp));
        }
        ((st) Y2()).f85366q.setVisibility(0);
        ((st) Y2()).f85364o.setVisibility(0);
        TPTwoLineItemView tPTwoLineItemView = ((st) Y2()).f85357h;
        String encryption = Z3().getEncryption();
        tPTwoLineItemView.setContentText(f0.g(encryption, "none") ? R.string.wireless_encryption_simple_none : f0.g(encryption, "max") ? R.string.vpn_client_max_mppe : R.string.advanced_ipv6_address_type_auto);
    }

    /* access modifiers changed from: protected */
    public boolean l4() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        String text4 = ((st) Y2()).f85366q.getText();
        CharSequence text5 = ((st) Y2()).f85357h.getContent().getText();
        String str = f0.g(text5, getString(R.string.advanced_ipv6_address_type_auto)) ? "auto" : f0.g(text5, getString(R.string.vpn_client_max_mppe)) ? "max" : "none";
        if (f0.g(text, Z3().getName()) && f0.g(text4, Z3().getVpnServer())) {
            String username = Z3().getUsername();
            String str2 = "";
            if (username == null) {
                username = str2;
            }
            if (f0.g(text2, username)) {
                String password = Z3().getPassword();
                if (password != null) {
                    str2 = password;
                }
                return !f0.g(text3, str2) || !f0.g(str, Z3().getEncryption());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void o4() {
        String text = ((st) Y2()).f85366q.getText();
        boolean z10 = true;
        if (!k4() ? !m4() || !p4() || !n4() || !q4() || f0.g(text, "") || !l4() : !m4() || !p4() || !n4() || !q4() || f0.g(text, "")) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void r4() {
        g4().C0(U4());
    }

    /* access modifiers changed from: protected */
    public void w4() {
        super.w4();
        ((st) Y2()).f85357h.setOnClickListener(new j(this));
    }
}
