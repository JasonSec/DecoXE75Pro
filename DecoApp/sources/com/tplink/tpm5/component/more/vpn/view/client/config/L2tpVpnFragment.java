package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.config.VPNServerBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.common.IPSecPreSharedKeyFragment;
import gk.st;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\u0002H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\b\u0010\f\u001a\u00020\u0002H\u0014J\b\u0010\r\u001a\u00020\u0002H\u0014¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/L2tpVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment;", "Lkotlin/d1;", "U4", "", "V4", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "T4", "j4", "w4", "o4", "l4", "R3", "r4", "<init>", "()V", "G6", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class L2tpVpnFragment extends VPNServerBaseFragment {
    @NotNull
    public static final a G6 = new a((u) null);
    private static c P7;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/L2tpVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "", "id", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/L2tpVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final L2tpVpnFragment a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str) {
            f0.p(serverSettingBean, "setting");
            f0.p(str, "id");
            L2tpVpnFragment l2tpVpnFragment = new L2tpVpnFragment();
            Bundle bundle = new Bundle();
            VPNServerBaseFragment.a aVar = VPNServerBaseFragment.f69520w2;
            bundle.putParcelable(VPNServerBaseFragment.f4(), serverSettingBean);
            bundle.putString(VPNServerBaseFragment.V3(), str);
            l2tpVpnFragment.setArguments(bundle);
            return l2tpVpnFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/L2tpVpnFragment$b", "Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$b;", "", "psk", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements IPSecPreSharedKeyFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ L2tpVpnFragment f69516a;

        b(L2tpVpnFragment l2tpVpnFragment) {
            this.f69516a = l2tpVpnFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "psk");
            L2tpVpnFragment.S4(this.f69516a).f85355f.setContentText(str);
            this.f69516a.o4();
        }
    }

    public static final /* synthetic */ st S4(L2tpVpnFragment l2tpVpnFragment) {
        return (st) l2tpVpnFragment.Y2();
    }

    private final ServerSettingBean T4() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        if (f0.g(text, "")) {
            text = getString(R.string.advanced_ipv4_l2tp);
            f0.o(text, "{\n            getString(…nced_ipv4_l2tp)\n        }");
        }
        String str = text;
        String str2 = f0.g(text2, "") ? null : text2;
        String str3 = f0.g(text3, "") ? null : text3;
        String text4 = ((st) Y2()).f85366q.getText();
        String obj = ((st) Y2()).f85355f.getContent().getText().toString();
        String id2 = Z3().getId();
        ClientIpSecBean clientIpSecBean = r1;
        ClientIpSecBean clientIpSecBean2 = new ClientIpSecBean(obj);
        return new ServerSettingBean(id2, "l2tpvpn", (String) null, str, (String) null, (String) null, (String) null, text4, (VpnServerConfigBean) null, str2, str3, (String) null, (String) null, (String) null, (String) null, clientIpSecBean, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134183284, (u) null);
    }

    private final void U4() {
        String obj = ((st) Y2()).f85355f.getContent().getText().toString();
        if (f0.g(obj, getString(R.string.vpn_server_ipsec_key_hint))) {
            obj = "";
        }
        IPSecPreSharedKeyFragment a10 = IPSecPreSharedKeyFragment.f69823b2.a(obj);
        a10.B3(new b(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, IPSecPreSharedKeyFragment.class.getName());
    }

    private final boolean V4() {
        String obj = ((st) Y2()).f85355f.getContent().getText().toString();
        return !f0.g(obj, getString(R.string.vpn_server_ipsec_key_hint)) && !f0.g(obj, "");
    }

    /* access modifiers changed from: private */
    public static final void W4(L2tpVpnFragment l2tpVpnFragment, View view) {
        if (P7 == null) {
            P7 = new c();
        }
        if (!P7.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/config/L2tpVpnFragment", "setListeners$lambda$0", new Object[]{view}))) {
            f0.p(l2tpVpnFragment, "this$0");
            l2tpVpnFragment.T3();
            l2tpVpnFragment.U4();
        }
    }

    /* access modifiers changed from: protected */
    public void R3() {
        g4().N(T4(), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    public void j4() {
        super.j4();
        if (k4()) {
            C2(Integer.valueOf(R.string.vpn_client_add_l2tp));
        }
        EditText editText = ((st) Y2()).f85360k.getEditText();
        if (editText != null) {
            editText.setHint(getString(R.string.advanced_ipv4_l2tp));
        }
        ((st) Y2()).f85366q.setVisibility(0);
        ((st) Y2()).f85361l.setVisibility(0);
        ClientIpSecBean ipSec = Z3().getIpSec();
        String psk = ipSec != null ? ipSec.getPsk() : null;
        if (psk != null && !f0.g(psk, "")) {
            ((st) Y2()).f85355f.setContentText(psk);
        }
    }

    /* access modifiers changed from: protected */
    public boolean l4() {
        String text = ((st) Y2()).f85360k.getText();
        String text2 = ((st) Y2()).f85365p.getText();
        String text3 = ((st) Y2()).f85363n.getText();
        String text4 = ((st) Y2()).f85366q.getText();
        String obj = ((st) Y2()).f85355f.getContent().getText().toString();
        if (f0.g(text, Z3().getName()) && f0.g(text4, Z3().getVpnServer())) {
            String username = Z3().getUsername();
            String str = "";
            if (username == null) {
                username = str;
            }
            if (f0.g(text2, username)) {
                String password = Z3().getPassword();
                if (password != null) {
                    str = password;
                }
                if (f0.g(text3, str)) {
                    ClientIpSecBean ipSec = Z3().getIpSec();
                    return !f0.g(obj, ipSec != null ? ipSec.getPsk() : null);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void o4() {
        String text = ((st) Y2()).f85366q.getText();
        boolean z10 = true;
        if (!k4() ? !m4() || !p4() || !n4() || !q4() || !V4() || f0.g(text, "") || !l4() : !m4() || !p4() || !n4() || !q4() || !V4() || f0.g(text, "")) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void r4() {
        g4().C0(T4());
    }

    /* access modifiers changed from: protected */
    public void w4() {
        super.w4();
        ((st) Y2()).f85355f.setOnClickListener(new a(this));
    }
}
