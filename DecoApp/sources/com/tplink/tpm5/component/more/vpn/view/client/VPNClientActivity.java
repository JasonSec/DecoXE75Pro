package com.tplink.tpm5.component.more.vpn.view.client;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.appwidget.vpn.VpnProvider;
import com.tplink.tpm5.component.more.vpn.adapter.client.ClientListAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.config.L2tpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.OpenVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.PptpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment;
import com.tplink.tpm5.component.more.vpn.view.client.detail.AccessPermissionActivity;
import com.tplink.tpm5.component.more.vpn.view.client.detail.ClientManageActivity;
import com.tplink.tpm5.component.more.vpn.view.client.detail.SelectClientFragment;
import com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity;
import com.tplink.tpm5.component.more.vpn.view.client.guide.CreateVpnWidgetGuideFragment;
import com.tplink.tpm5.component.more.vpn.view.client.guide.VPNClientInfoActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import ej.b;
import gk.f7;
import gk.il;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\bV\u0010WJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u0018\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0012\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010!H\u0002J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020'H\u0002J\b\u0010,\u001a\u00020\u0006H\u0002J\u0012\u0010/\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0014J\u0012\u00100\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0014J\u0010\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0003H\u0016J\b\u00103\u001a\u00020\u0006H\u0014J\u0012\u00106\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u000104H\u0016J\u0010\u00109\u001a\u00020\u00032\u0006\u00108\u001a\u000207H\u0016J\b\u0010:\u001a\u00020\u0006H\u0014J\b\u0010;\u001a\u00020\u0006H\u0014R\u001b\u0010A\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bI\u0010GR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bK\u0010GR\u0018\u0010O\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006Z"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/f7;", "", "u3", "t3", "Lkotlin/d1;", "a3", "h3", "X2", "b3", "k3", "W2", "z3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "info", "S2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "U2", "G3", "E3", "I3", "H3", "F3", "J3", "i3", "j3", "D3", "v3", "", "action", "T2", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "N2", "L2", "P2", "intent", "V2", "", "vendor", "y3", "vpnType", "x3", "w3", "Landroid/os/Bundle;", "savedInstanceState", "K2", "e2", "hasFocus", "onWindowFocusChanged", "q1", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "onPause", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "S", "Lkotlin/p;", "R2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter;", "W", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter;", "clientAdapter", "X", "Landroidx/activity/result/g;", "serverManageLauncher", "Y", "accessPermissionLauncher", "Z", "showVPNSubscribeLauncher", "b1", "Landroid/view/MenuItem;", "helpMenu", "i1", "guideMenu", "Lgk/il;", "v1", "Lgk/il;", "thirdPartyBinding", "<init>", "()V", "x1", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNClientActivity extends Hilt_VPNClientActivity<f7> {
    private static sb.c O2 = null;
    @NotNull
    public static final String V1 = "DELAY FLAG";
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final String f69488b2 = "ACCESS PERMISSION";
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final String f69489i2 = "OpenVPN-Config";

    /* renamed from: v2  reason: collision with root package name */
    private static final int f69490v2 = 0;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f69491w2 = 1;
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final a f69492x1 = new a((u) null);

    /* renamed from: x2  reason: collision with root package name */
    private static final int f69493x2 = 2;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final String f69494y1 = "SERVER MANAGE";

    /* renamed from: y2  reason: collision with root package name */
    private static final int f69495y2 = 3;
    @NotNull
    private final p S = r.a(new VPNClientActivity$viewModel$2(this));
    private ClientListAdapter W;
    private g<Intent> X;
    private g<Intent> Y;
    private g<Intent> Z;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private MenuItem f69496b1;
    @Nullable

    /* renamed from: i1  reason: collision with root package name */
    private MenuItem f69497i1;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private il f69498v1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity$a;", "", "", "ACCESS_PERMISSION", "Ljava/lang/String;", "DELAY_FLAG", "NORD_VPN_OPENVPN_SERVER", "SERVER_MANAGE", "", "VPN_TYPE_L2TP", "I", "VPN_TYPE_OPEN", "VPN_TYPE_PPTP", "VPN_TYPE_WIREGUARD", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity$b", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;", "Lkotlin/d1;", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ThirdPartyVpnBaseFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNClientActivity f69499a;

        b(VPNClientActivity vPNClientActivity) {
            this.f69499a = vPNClientActivity;
        }

        public void a() {
            VPNClientActivity.F2(this.f69499a).f81830q.setText(this.f69499a.getString(R.string.vpn_client_server_info_ip, new Object[]{"--"}));
            VPNClientActivity.F2(this.f69499a).f81828o.setText(this.f69499a.getString(R.string.vpn_client_server_info_dns, new Object[]{"--"}));
        }

        public void b() {
            this.f69499a.R2().X0(0);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity$c", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List<String> f69500a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<Integer> f69501b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ VPNClientActivity f69502c;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity$c$a", "Lej/b$a;", "", "action", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements b.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ VPNClientActivity f69503a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.c f69504b;

            a(VPNClientActivity vPNClientActivity, androidx.appcompat.app.c cVar) {
                this.f69503a = vPNClientActivity;
                this.f69504b = cVar;
            }

            public void a(int i10) {
                this.f69503a.T2(i10);
                this.f69504b.dismiss();
            }
        }

        c(List<String> list, List<Integer> list2, VPNClientActivity vPNClientActivity) {
            this.f69500a = list;
            this.f69501b = list2;
            this.f69502c = vPNClientActivity;
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
            ej.b bVar = new ej.b(this.f69500a, this.f69501b);
            bVar.i(new a(this.f69502c, cVar));
            if (recyclerView != null) {
                recyclerView.setAdapter(bVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void A3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void D3(VPNClientInfoBean vPNClientInfoBean) {
        View view;
        TPTwoLineItemView tPTwoLineItemView = ((f7) J1()).f81820g;
        ClientAccessBean clientAccess = vPNClientInfoBean.getClientAccess();
        ClientListAdapter clientListAdapter = null;
        tPTwoLineItemView.setContentText(f0.g(clientAccess != null ? clientAccess.getType() : null, "list") ? R.string.vpn_client_client_list : R.string.vpn_client_all_clients);
        ClientAccessBean clientAccess2 = vPNClientInfoBean.getClientAccess();
        if (f0.g(clientAccess2 != null ? clientAccess2.getType() : null, "list")) {
            ((f7) J1()).f81824k.setVisibility(0);
            ClientAccessBean clientAccess3 = vPNClientInfoBean.getClientAccess();
            if (clientAccess3 != null) {
                ArrayList arrayList = new ArrayList();
                VPNClientViewModel R2 = R2();
                List clientList = clientAccess3.getClientList();
                if (clientList == null) {
                    clientList = new ArrayList();
                }
                R2.S(arrayList, clientList);
                ClientListAdapter clientListAdapter2 = this.W;
                if (clientListAdapter2 == null) {
                    f0.S("clientAdapter");
                    clientListAdapter2 = null;
                }
                clientListAdapter2.g(arrayList);
            }
            ClientListAdapter clientListAdapter3 = this.W;
            if (clientListAdapter3 == null) {
                f0.S("clientAdapter");
            } else {
                clientListAdapter = clientListAdapter3;
            }
            if (clientListAdapter.getItemCount() == 1) {
                ((f7) J1()).f81827n.setVisibility(0);
                view = ((f7) J1()).B;
            } else {
                ((f7) J1()).f81827n.setVisibility(8);
                ((f7) J1()).B.setVisibility(0);
                return;
            }
        } else {
            view = ((f7) J1()).f81824k;
        }
        view.setVisibility(8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0062, code lost:
        r0 = getString(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r7) {
        /*
            r6 = this;
            t1.c r0 = r6.J1()
            gk.f7 r0 = (gk.f7) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81832s
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = r7.getServerSetting()
            java.lang.String r2 = "--"
            if (r1 == 0) goto L_0x0016
            java.lang.String r1 = r1.getName()
            if (r1 != 0) goto L_0x0017
        L_0x0016:
            r1 = r2
        L_0x0017:
            r0.setTitleText((java.lang.String) r1)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r7.getServerSetting()
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r0.getType()
            goto L_0x0026
        L_0x0025:
            r0 = 0
        L_0x0026:
            if (r0 == 0) goto L_0x0067
            int r1 = r0.hashCode()
            switch(r1) {
                case -1847375948: goto L_0x0056;
                case -1391810702: goto L_0x0049;
                case -1263171990: goto L_0x003d;
                case -361755912: goto L_0x0030;
                default: goto L_0x002f;
            }
        L_0x002f:
            goto L_0x0067
        L_0x0030:
            java.lang.String r1 = "pptpvpn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0039
            goto L_0x0067
        L_0x0039:
            r0 = 2131958793(0x7f131c09, float:1.9554208E38)
            goto L_0x0062
        L_0x003d:
            java.lang.String r1 = "openvpn"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0067
            r0 = 2131960914(0x7f132452, float:1.955851E38)
            goto L_0x0062
        L_0x0049:
            java.lang.String r1 = "l2tpvpn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0052
            goto L_0x0067
        L_0x0052:
            r0 = 2131952011(0x7f13018b, float:1.9540453E38)
            goto L_0x0062
        L_0x0056:
            java.lang.String r1 = "wireguardvpn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x005f
            goto L_0x0067
        L_0x005f:
            r0 = 2131960974(0x7f13248e, float:1.9558632E38)
        L_0x0062:
            java.lang.String r0 = r6.getString(r0)
            goto L_0x0068
        L_0x0067:
            r0 = r2
        L_0x0068:
            java.lang.String r1 = "when (info.serverSetting…   else -> \"--\"\n        }"
            kotlin.jvm.internal.f0.o(r0, r1)
            t1.c r1 = r6.J1()
            gk.f7 r1 = (gk.f7) r1
            android.widget.TextView r1 = r1.f81834u
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r5 = 0
            r4[r5] = r0
            r0 = 2131960813(0x7f1323ed, float:1.9558305E38)
            java.lang.String r0 = r6.getString(r0, r4)
            r1.setText(r0)
            t1.c r0 = r6.J1()
            gk.f7 r0 = (gk.f7) r0
            android.widget.TextView r0 = r0.f81830q
            java.lang.Object[] r1 = new java.lang.Object[r3]
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r4 = r7.getServerSetting()
            if (r4 == 0) goto L_0x009b
            java.lang.String r4 = r4.getServerIP()
            if (r4 != 0) goto L_0x009c
        L_0x009b:
            r4 = r2
        L_0x009c:
            r1[r5] = r4
            r4 = 2131960812(0x7f1323ec, float:1.9558303E38)
            java.lang.String r1 = r6.getString(r4, r1)
            r0.setText(r1)
            t1.c r0 = r6.J1()
            gk.f7 r0 = (gk.f7) r0
            android.widget.TextView r0 = r0.f81828o
            java.lang.Object[] r1 = new java.lang.Object[r3]
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r3 = r7.getServerSetting()
            if (r3 == 0) goto L_0x00c0
            java.lang.String r3 = r3.getServerDNS()
            if (r3 != 0) goto L_0x00bf
            goto L_0x00c0
        L_0x00bf:
            r2 = r3
        L_0x00c0:
            r1[r5] = r2
            r2 = 2131960811(0x7f1323eb, float:1.9558301E38)
            java.lang.String r1 = r6.getString(r2, r1)
            r0.setText(r1)
            r6.I3(r7)
            r6.J3(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.E3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean):void");
    }

    public static final /* synthetic */ f7 F2(VPNClientActivity vPNClientActivity) {
        return (f7) vPNClientActivity.J1();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L_0x0003
            return
        L_0x0003:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r7.R2()
            boolean r0 = r0.s0()
            r1 = 1
            r2 = 8
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L_0x0064
            java.lang.Boolean r0 = r8.getEnable()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            if (r0 == 0) goto L_0x0064
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r7.R2()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r0.Y()
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L_0x0035
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            r0 = r3
            goto L_0x0036
        L_0x0035:
            r0 = r1
        L_0x0036:
            if (r0 != 0) goto L_0x0064
            t1.c r0 = r7.J1()
            gk.f7 r0 = (gk.f7) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81839z
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5 = r8.getServerSetting()
            if (r5 == 0) goto L_0x004b
            java.lang.String r5 = r5.getVendors()
            goto L_0x004c
        L_0x004b:
            r5 = r4
        L_0x004c:
            if (r5 == 0) goto L_0x006c
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5 = r8.getServerSetting()
            if (r5 == 0) goto L_0x0059
            java.lang.String r5 = r5.getVendors()
            goto L_0x005a
        L_0x0059:
            r5 = r4
        L_0x005a:
            java.lang.String r6 = "custom"
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 != 0) goto L_0x006c
            r2 = r3
            goto L_0x006c
        L_0x0064:
            t1.c r0 = r7.J1()
            gk.f7 r0 = (gk.f7) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81839z
        L_0x006c:
            r0.setVisibility(r2)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r8.getServerSetting()
            if (r0 == 0) goto L_0x007a
            java.lang.String r0 = r0.getVendors()
            goto L_0x007b
        L_0x007a:
            r0 = r4
        L_0x007b:
            java.lang.String r2 = "nordvpn"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x00db
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r8.getServerSetting()
            if (r0 == 0) goto L_0x008e
            java.lang.String r0 = r0.getType()
            goto L_0x008f
        L_0x008e:
            r0 = r4
        L_0x008f:
            java.lang.String r2 = "openvpn"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x00db
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r8.getServerSetting()
            if (r0 == 0) goto L_0x00a1
            java.lang.String r4 = r0.getFilename()
        L_0x00a1:
            if (r4 == 0) goto L_0x00ab
            int r0 = r4.length()
            if (r0 != 0) goto L_0x00aa
            goto L_0x00ab
        L_0x00aa:
            r1 = r3
        L_0x00ab:
            if (r1 == 0) goto L_0x00bb
            t1.c r8 = r7.J1()
            gk.f7 r8 = (gk.f7) r8
            com.tplink.design.list.TPTwoLineItemView r8 = r8.A
            java.lang.String r0 = "OpenVPN-Config"
        L_0x00b7:
            r8.setContentText((java.lang.String) r0)
            goto L_0x00f0
        L_0x00bb:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r8 = r8.getServerSetting()
            if (r8 == 0) goto L_0x00f0
            java.lang.String r0 = r8.getFilename()
            if (r0 == 0) goto L_0x00f0
            t1.c r8 = r7.J1()
            gk.f7 r8 = (gk.f7) r8
            com.tplink.design.list.TPTwoLineItemView r8 = r8.A
            java.lang.String r1 = ".ovpn"
            java.lang.String r2 = ""
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r0 = kotlin.text.u.k2(r0, r1, r2, r3, r4, r5)
            goto L_0x00b7
        L_0x00db:
            t1.c r0 = r7.J1()
            gk.f7 r0 = (gk.f7) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.A
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r8 = r8.getServerSetting()
            if (r8 == 0) goto L_0x00ed
            java.lang.String r4 = r8.getThirdPartyDisplayName()
        L_0x00ed:
            r0.setContentText((java.lang.String) r4)
        L_0x00f0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.F3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean):void");
    }

    private final void G3(VPNClientInfoBean vPNClientInfoBean) {
        a7.g gVar;
        ((f7) J1()).f81823j.setLoading(false);
        if (R2().u0()) {
            ((f7) J1()).f81816c.getRoot().setVisibility(0);
        } else {
            ((f7) J1()).f81816c.getRoot().setVisibility(8);
        }
        if (R2().t0()) {
            ServerSettingBean serverSetting = vPNClientInfoBean.getServerSetting();
            TPMaterialToolBar tPMaterialToolBar = null;
            String id2 = serverSetting != null ? serverSetting.getId() : null;
            boolean z10 = true;
            if (id2 == null || id2.length() == 0) {
                ServerListBean f10 = R2().i0().f();
                Collection serverList = f10 != null ? f10.getServerList() : null;
                if (serverList != null && !serverList.isEmpty()) {
                    z10 = false;
                }
                if (z10) {
                    ((f7) J1()).f81817d.setVisibility(0);
                    il ilVar = this.f69498v1;
                    if (!(ilVar == null || (gVar = ilVar.f82727k) == null)) {
                        tPMaterialToolBar = gVar.f22378b;
                    }
                    f1(tPMaterialToolBar);
                    ((f7) J1()).f81837x.setVisibility(8);
                    MenuItem menuItem = this.f69497i1;
                    if (menuItem != null) {
                        menuItem.setVisible(false);
                    }
                    MenuItem menuItem2 = this.f69496b1;
                    if (menuItem2 != null) {
                        menuItem2.setVisible(false);
                        return;
                    }
                    return;
                }
            }
        }
        ((f7) J1()).f81817d.setVisibility(8);
        f1(((f7) J1()).f81818e.f22378b);
        ((f7) J1()).f81837x.setVisibility(0);
        MenuItem menuItem3 = this.f69497i1;
        if (menuItem3 != null) {
            menuItem3.setVisible(u3());
        }
        MenuItem menuItem4 = this.f69496b1;
        if (menuItem4 != null) {
            menuItem4.setVisible(t3());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void H3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r7) {
        /*
            r6 = this;
            java.lang.Boolean r0 = r7.getKillEnable()
            if (r0 == 0) goto L_0x00b4
            boolean r0 = r0.booleanValue()
            t1.c r1 = r6.J1()
            gk.f7 r1 = (gk.f7) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.H
            r1.setActionChecked(r0)
            java.lang.Boolean r1 = r7.getEnable()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 8
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x004b
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = r7.getServerSetting()
            if (r1 == 0) goto L_0x0030
            java.lang.String r1 = r1.getId()
            goto L_0x0031
        L_0x0030:
            r1 = 0
        L_0x0031:
            if (r1 == 0) goto L_0x003c
            int r1 = r1.length()
            if (r1 != 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r1 = r4
            goto L_0x003d
        L_0x003c:
            r1 = r3
        L_0x003d:
            if (r1 != 0) goto L_0x004b
            t1.c r1 = r6.J1()
            gk.f7 r1 = (gk.f7) r1
            androidx.constraintlayout.widget.Group r1 = r1.D
            r1.setVisibility(r4)
            goto L_0x0056
        L_0x004b:
            t1.c r1 = r6.J1()
            gk.f7 r1 = (gk.f7) r1
            androidx.constraintlayout.widget.Group r1 = r1.D
            r1.setVisibility(r2)
        L_0x0056:
            if (r0 == 0) goto L_0x0072
            t1.c r0 = r6.J1()
            gk.f7 r0 = (gk.f7) r0
            androidx.constraintlayout.widget.Group r0 = r0.D
            java.lang.String r1 = "viewBinding.vpnKillGroup"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x006d
            r0 = r3
            goto L_0x006e
        L_0x006d:
            r0 = r4
        L_0x006e:
            if (r0 == 0) goto L_0x0072
            r0 = r3
            goto L_0x0073
        L_0x0072:
            r0 = r4
        L_0x0073:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r1 = r6.R2()
            boolean r1 = r1.v0()
            boolean r7 = r7.isVPNClientKillEnable(r1)
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r1 = r6.R2()
            boolean r1 = r1.w0()
            java.lang.String r5 = "viewBinding.vpnKillTipsCv"
            if (r1 == 0) goto L_0x00a3
            t1.c r1 = r6.J1()
            gk.f7 r1 = (gk.f7) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.J
            kotlin.jvm.internal.f0.o(r1, r5)
            if (r0 == 0) goto L_0x009b
            if (r7 == 0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r3 = r4
        L_0x009c:
            if (r3 == 0) goto L_0x009f
            r2 = r4
        L_0x009f:
            r1.setVisibility(r2)
            goto L_0x00b1
        L_0x00a3:
            t1.c r7 = r6.J1()
            gk.f7 r7 = (gk.f7) r7
            com.tplink.design.card.TPConstraintCardView r7 = r7.J
            kotlin.jvm.internal.f0.o(r7, r5)
            r7.setVisibility(r2)
        L_0x00b1:
            kotlin.d1 r7 = kotlin.d1.f92397a
            goto L_0x00b9
        L_0x00b4:
            com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity$updateVpnKillSwitchView$2 r7 = new com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity$updateVpnKillSwitchView$2
            r7.<init>(r6)
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.H3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r4.setContentText(r0);
        ((gk.f7) J1()).f81832s.getContent().setEnabled(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007f, code lost:
        r4.setContentText(r0);
        ((gk.f7) J1()).f81832s.getContent().setEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r4) {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r4 = r4.getServerSetting()
            if (r4 == 0) goto L_0x000b
            java.lang.String r4 = r4.getStatus()
            goto L_0x000c
        L_0x000b:
            r4 = 0
        L_0x000c:
            if (r4 == 0) goto L_0x0092
            int r0 = r4.hashCode()
            r1 = 1
            r2 = 0
            switch(r0) {
                case -1381388741: goto L_0x006b;
                case -775651656: goto L_0x0044;
                case -579210487: goto L_0x002f;
                case 126626246: goto L_0x0019;
                default: goto L_0x0017;
            }
        L_0x0017:
            goto L_0x0092
        L_0x0019:
            java.lang.String r0 = "disconnecting"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x0023
            goto L_0x0092
        L_0x0023:
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            r0 = 2131960763(0x7f1323bb, float:1.9558204E38)
            goto L_0x007f
        L_0x002f:
            java.lang.String r0 = "connected"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x0038
            goto L_0x0092
        L_0x0038:
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            r0 = 2131954808(0x7f130c78, float:1.9546126E38)
            goto L_0x0058
        L_0x0044:
            java.lang.String r0 = "connecting"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x004d
            goto L_0x0092
        L_0x004d:
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            r0 = 2131953062(0x7f1305a6, float:1.9542584E38)
        L_0x0058:
            r4.setContentText((int) r0)
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            android.widget.TextView r4 = r4.getContent()
            r4.setEnabled(r1)
            goto L_0x009f
        L_0x006b:
            java.lang.String r0 = "disconnected"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x0074
            goto L_0x0092
        L_0x0074:
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            r0 = 2131954809(0x7f130c79, float:1.9546128E38)
        L_0x007f:
            r4.setContentText((int) r0)
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            android.widget.TextView r4 = r4.getContent()
            r4.setEnabled(r2)
            goto L_0x009f
        L_0x0092:
            t1.c r4 = r3.J1()
            gk.f7 r4 = (gk.f7) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81832s
            java.lang.String r0 = ""
            r4.setContentText((java.lang.String) r0)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.I3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0076, code lost:
        r3.setEndIcon(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r2.R2()
            boolean r0 = r0.s0()
            if (r0 == 0) goto L_0x0085
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r3 = r3.getServerSetting()
            r0 = 0
            if (r3 == 0) goto L_0x0019
            java.lang.String r3 = r3.getVendors()
            goto L_0x001a
        L_0x0019:
            r3 = r0
        L_0x001a:
            if (r3 == 0) goto L_0x007a
            int r1 = r3.hashCode()
            switch(r1) {
                case -1896108446: goto L_0x0062;
                case -220784900: goto L_0x004d;
                case 1472291215: goto L_0x0039;
                case 2127370337: goto L_0x0024;
                default: goto L_0x0023;
            }
        L_0x0023:
            goto L_0x007a
        L_0x0024:
            java.lang.String r1 = "nordvpn"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x002d
            goto L_0x007a
        L_0x002d:
            t1.c r3 = r2.J1()
            gk.f7 r3 = (gk.f7) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f81832s
            r0 = 2131233849(0x7f080c39, float:1.8083847E38)
            goto L_0x0076
        L_0x0039:
            java.lang.String r1 = "surfshark"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x007a
            t1.c r3 = r2.J1()
            gk.f7 r3 = (gk.f7) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f81832s
            r0 = 2131234037(0x7f080cf5, float:1.8084228E38)
            goto L_0x0076
        L_0x004d:
            java.lang.String r1 = "purevpn"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0056
            goto L_0x007a
        L_0x0056:
            t1.c r3 = r2.J1()
            gk.f7 r3 = (gk.f7) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f81832s
            r0 = 2131233922(0x7f080c82, float:1.8083995E38)
            goto L_0x0076
        L_0x0062:
            java.lang.String r1 = "ipvanish"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x006b
            goto L_0x007a
        L_0x006b:
            t1.c r3 = r2.J1()
            gk.f7 r3 = (gk.f7) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f81832s
            r0 = 2131233700(0x7f080ba4, float:1.8083545E38)
        L_0x0076:
            r3.setEndIcon((int) r0)
            goto L_0x0085
        L_0x007a:
            t1.c r3 = r2.J1()
            gk.f7 r3 = (gk.f7) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f81832s
            r3.setEndIcon((android.graphics.drawable.Drawable) r0)
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.J3(com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean):void");
    }

    private final g<Intent> L2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new r(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r12.b();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void M2(com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r11, androidx.activity.result.ActivityResult r12) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r11, r0)
            if (r12 == 0) goto L_0x0014
            android.content.Intent r0 = r12.b()
            if (r0 == 0) goto L_0x0014
            java.lang.String r1 = "ACCESS PERMISSION"
            java.lang.String r0 = r0.getStringExtra(r1)
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            r2 = r0
            r0 = 0
            if (r12 == 0) goto L_0x0021
            int r12 = r12.c()
            r1 = -1
            if (r12 != r1) goto L_0x0021
            r0 = 1
        L_0x0021:
            if (r0 == 0) goto L_0x0049
            if (r2 == 0) goto L_0x0049
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r11 = r11.R2()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r12 = new com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean
            r0 = 0
            r8 = 0
            r9 = 0
            com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean r10 = new com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 14
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1 = 7
            r2 = 0
            r3 = r12
            r4 = r0
            r5 = r8
            r6 = r9
            r7 = r10
            r8 = r1
            r9 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11.S0(r12)
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.M2(com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity, androidx.activity.result.ActivityResult):void");
    }

    private final g<Intent> N2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new o(this));
        f0.o(registerForActivityResult, "registerForActivityResul…}\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r2 = r37.b();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void O2(com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity r36, androidx.activity.result.ActivityResult r37) {
        /*
            java.lang.String r0 = "this$0"
            r1 = r36
            kotlin.jvm.internal.f0.p(r1, r0)
            r0 = 0
            if (r37 == 0) goto L_0x0018
            android.content.Intent r2 = r37.b()
            if (r2 == 0) goto L_0x0018
            java.lang.String r3 = "SERVER MANAGE"
            java.lang.String r2 = r2.getStringExtra(r3)
            r4 = r2
            goto L_0x0019
        L_0x0018:
            r4 = r0
        L_0x0019:
            r2 = 0
            if (r37 == 0) goto L_0x0029
            android.content.Intent r3 = r37.b()
            if (r3 == 0) goto L_0x0029
            java.lang.String r5 = "DELAY FLAG"
            boolean r3 = r3.getBooleanExtra(r5, r2)
            goto L_0x002a
        L_0x0029:
            r3 = r2
        L_0x002a:
            if (r37 == 0) goto L_0x0034
            int r5 = r37.c()
            r6 = -1
            if (r5 != r6) goto L_0x0034
            r2 = 1
        L_0x0034:
            if (r2 == 0) goto L_0x00fc
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L_0x00fc
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r2 = r36.R2()
            androidx.lifecycle.LiveData r2 = r2.k0()
            java.lang.Object r2 = r2.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r2 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r2
            if (r2 == 0) goto L_0x0056
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = r2.getServerSetting()
            if (r2 == 0) goto L_0x0056
            java.lang.String r0 = r2.getId()
        L_0x0056:
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 != 0) goto L_0x00fc
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r36.R2()
            if (r3 == 0) goto L_0x00b2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r2 = new com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean
            r33 = 0
            r34 = 0
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r35 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r3 = r35
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 134217726(0x7fffffe, float:3.8518594E-34)
            r32 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r10 = 11
            r5 = r2
            r6 = r33
            r7 = r34
            r8 = r35
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r3 = 3
            r0.Z0(r2, r3)
            r36.j3()
            goto L_0x00fc
        L_0x00b2:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r1 = new com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean
            r2 = 0
            r33 = 0
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r34 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r3 = r34
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 134217726(0x7fffffe, float:3.8518594E-34)
            r32 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r10 = 11
            r5 = r1
            r6 = r2
            r7 = r33
            r8 = r34
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2 = 0
            r0.Z0(r1, r2)
        L_0x00fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.O2(com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity, androidx.activity.result.ActivityResult):void");
    }

    private final g<Intent> P2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new d(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void Q2(VPNClientActivity vPNClientActivity, ActivityResult activityResult) {
        f0.p(vPNClientActivity, "this$0");
        boolean z10 = false;
        if (activityResult != null && activityResult.c() == -1) {
            z10 = true;
        }
        if (z10) {
            vPNClientActivity.V2(activityResult.b());
        }
    }

    /* access modifiers changed from: private */
    public final VPNClientViewModel R2() {
        return (VPNClientViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void S2(VPNClientInfoBean vPNClientInfoBean) {
        i3();
        G3(vPNClientInfoBean);
        H3(vPNClientInfoBean);
        F3(vPNClientInfoBean);
        ((f7) J1()).f81835v.setVisibility(0);
        if (f0.g(vPNClientInfoBean.getEnable(), Boolean.TRUE)) {
            boolean z10 = true;
            ((f7) J1()).f81836w.setActionChecked(true);
            ((f7) J1()).f81826m.setVisibility(8);
            ((f7) J1()).f81833t.setVisibility(0);
            ServerSettingBean serverSetting = vPNClientInfoBean.getServerSetting();
            List<ServerSettingBean> list = null;
            if (TextUtils.isEmpty(serverSetting != null ? serverSetting.getId() : null)) {
                ServerListBean f10 = R2().i0().f();
                if (f10 != null) {
                    list = f10.getServerList();
                }
                Collection collection = list;
                if (collection != null && !collection.isEmpty()) {
                    z10 = false;
                }
                if (z10) {
                    ((f7) J1()).f81821h.setVisibility(0);
                } else {
                    ((f7) J1()).f81821h.setVisibility(8);
                    ((f7) J1()).f81815b.setVisibility(0);
                    j3();
                }
            } else {
                ((f7) J1()).f81821h.setVisibility(8);
                ((f7) J1()).f81815b.setVisibility(0);
                E3(vPNClientInfoBean);
            }
            D3(vPNClientInfoBean);
            return;
        }
        ((f7) J1()).f81836w.setActionChecked(false);
        ((f7) J1()).f81826m.setVisibility(0);
        ((f7) J1()).f81833t.setVisibility(8);
        ((f7) J1()).f81821h.setVisibility(8);
        ((f7) J1()).f81815b.setVisibility(8);
        ((f7) J1()).f81824k.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void T2(int i10) {
        FragmentManager fragmentManager;
        Class cls;
        TPModalBottomSheet tPModalBottomSheet;
        int i11 = i10;
        if (i11 == 0) {
            OpenVpnFragment.a aVar = OpenVpnFragment.S7;
            ServerSettingBean serverSettingBean = r3;
            ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "openvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
            tPModalBottomSheet = aVar.a(serverSettingBean, "");
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = OpenVpnFragment.class;
        } else if (i11 == 1) {
            PptpVpnFragment.a aVar2 = PptpVpnFragment.G6;
            ServerSettingBean serverSettingBean3 = r3;
            ServerSettingBean serverSettingBean4 = new ServerSettingBean((String) null, "pptpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
            tPModalBottomSheet = aVar2.a(serverSettingBean3, "");
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = PptpVpnFragment.class;
        } else if (i11 == 2) {
            L2tpVpnFragment.a aVar3 = L2tpVpnFragment.G6;
            ServerSettingBean serverSettingBean5 = r3;
            ServerSettingBean serverSettingBean6 = new ServerSettingBean((String) null, "l2tpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
            tPModalBottomSheet = aVar3.a(serverSettingBean5, "");
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = L2tpVpnFragment.class;
        } else if (i11 == 3) {
            WireGuardFragment.a aVar4 = WireGuardFragment.f69542ad;
            ServerSettingBean serverSettingBean7 = r3;
            ServerSettingBean serverSettingBean8 = new ServerSettingBean((String) null, "wireguardvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
            tPModalBottomSheet = aVar4.a(serverSettingBean7, "");
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = WireGuardFragment.class;
        } else {
            return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: private */
    public final void U2(ServerListBean serverListBean) {
        ServerSettingBean serverSetting;
        List<ServerSettingBean> serverList;
        Object obj;
        VPNClientInfoBean f10 = R2().k0().f();
        if (f10 != null && (serverSetting = f10.getServerSetting()) != null && (serverList = serverListBean.getServerList()) != null) {
            Iterator it2 = serverList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (f0.g(((ServerSettingBean) obj).getId(), serverSetting.getId())) {
                    break;
                }
            }
            ServerSettingBean serverSettingBean = (ServerSettingBean) obj;
            if (serverSettingBean != null) {
                TPTwoLineItemView tPTwoLineItemView = ((f7) J1()).f81832s;
                String name = serverSettingBean.getName();
                if (name == null) {
                    name = "--";
                }
                tPTwoLineItemView.setTitleText(name);
                F3(R2().k0().f());
                J3(R2().k0().f());
            }
        }
    }

    private final void V2(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra(ThirdPartySubscribeActivity.f69807x1);
            String stringExtra2 = intent.getStringExtra(ThirdPartySubscribeActivity.f69808y1);
            if (R2().u0() && (stringExtra != null || stringExtra2 != null)) {
                ConstraintLayout b10 = ((f7) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                onPageReadOnly(b10);
            } else if (stringExtra != null && !f0.g(stringExtra, "custom")) {
                y3(stringExtra);
            } else if (stringExtra2 != null) {
                x3(stringExtra2);
            }
        }
    }

    private final void W2() {
        TextView textView = ((f7) J1()).f81833t;
        f0.o(textView, "viewBinding.vpnClientServerTv");
        com.tplink.design.util.accessibility.g.g(textView).t();
        TextView textView2 = ((f7) J1()).f81838y;
        f0.o(textView2, "viewBinding.vpnClientSwitchTv");
        com.tplink.design.util.accessibility.g.g(textView2).g();
        TPConstraintCardView tPConstraintCardView = ((f7) J1()).f81831r;
        f0.o(tPConstraintCardView, "viewBinding.vpnClientServerSettingCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new VPNClientActivity$initAccessibility$1(this));
        TPConstraintCardView tPConstraintCardView2 = ((f7) J1()).J;
        f0.o(tPConstraintCardView2, "viewBinding.vpnKillTipsCv");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).r(new VPNClientActivity$initAccessibility$2(this));
        TPBlankView tPBlankView = ((f7) J1()).f81827n;
        String string = getString(R.string.accessibility_no_client);
        f0.o(string, "getString(R.string.accessibility_no_client)");
        tPBlankView.setBlankImageContentDescription(string);
    }

    private final void X2() {
        ClientListAdapter clientListAdapter = new ClientListAdapter(new ArrayList());
        this.W = clientListAdapter;
        clientListAdapter.e(new p(this));
        ClientListAdapter clientListAdapter2 = this.W;
        ClientListAdapter clientListAdapter3 = null;
        if (clientListAdapter2 == null) {
            f0.S("clientAdapter");
            clientListAdapter2 = null;
        }
        clientListAdapter2.f(new q(this));
        RecyclerView recyclerView = ((f7) J1()).B;
        ClientListAdapter clientListAdapter4 = this.W;
        if (clientListAdapter4 == null) {
            f0.S("clientAdapter");
        } else {
            clientListAdapter3 = clientListAdapter4;
        }
        recyclerView.setAdapter(clientListAdapter3);
    }

    /* access modifiers changed from: private */
    public static final void Y2(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initClientView$lambda$0", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            SelectClientFragment selectClientFragment = new SelectClientFragment();
            FragmentManager B0 = vPNClientActivity.B0();
            f0.o(B0, "supportFragmentManager");
            selectClientFragment.show(B0, SelectClientFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void Z2(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initClientView$lambda$1", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            vPNClientActivity.K1(ClientManageActivity.class);
        }
    }

    private final void a3() {
        this.X = N2();
        this.Y = L2();
        this.Z = P2();
    }

    private final void b3() {
        ((f7) J1()).f81817d.setOnInflateListener(new b(this));
        ((f7) J1()).A.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void c3(VPNClientActivity vPNClientActivity, ViewStub viewStub, View view) {
        Button button;
        TextView textView;
        a7.g gVar;
        TPMaterialToolBar tPMaterialToolBar;
        a7.g gVar2;
        TPMaterialToolBar tPMaterialToolBar2;
        f0.p(vPNClientActivity, "this$0");
        il a10 = il.a(view);
        vPNClientActivity.f69498v1 = a10;
        if (!(a10 == null || (gVar2 = a10.f82727k) == null || (tPMaterialToolBar2 = gVar2.f22378b) == null)) {
            tPMaterialToolBar2.setTitle((int) R.string.vpn_client);
        }
        il ilVar = vPNClientActivity.f69498v1;
        if (!(ilVar == null || (gVar = ilVar.f82727k) == null || (tPMaterialToolBar = gVar.f22378b) == null)) {
            tPMaterialToolBar.setNavigationOnClickListener(new a(vPNClientActivity));
        }
        il ilVar2 = vPNClientActivity.f69498v1;
        if (!(ilVar2 == null || (textView = ilVar2.f82720d) == null)) {
            textView.setOnClickListener(new l(vPNClientActivity));
        }
        il ilVar3 = vPNClientActivity.f69498v1;
        if (ilVar3 != null && (button = ilVar3.f82718b) != null) {
            button.setOnClickListener(new n(vPNClientActivity));
        }
    }

    /* access modifiers changed from: private */
    public static final void d3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initThirdPartyVpnView$lambda$5$lambda$2", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            vPNClientActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void e3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initThirdPartyVpnView$lambda$5$lambda$3", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            Intent intent = new Intent(vPNClientActivity, ThirdPartySubscribeActivity.class);
            intent.putExtra("entry", a.c.E4);
            g<Intent> gVar = vPNClientActivity.Z;
            if (gVar == null) {
                f0.S("showVPNSubscribeLauncher");
                gVar = null;
            }
            gVar.b(intent);
            sk.c.k().u(a.b.Q0, a.C0470a.C4);
        }
    }

    /* access modifiers changed from: private */
    public static final void f3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initThirdPartyVpnView$lambda$5$lambda$4", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            vPNClientActivity.v3();
        }
    }

    /* access modifiers changed from: private */
    public static final void g3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "initThirdPartyVpnView$lambda$6", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            ThirdPartyVpnBaseFragment c10 = n.f69721a.c(vPNClientActivity.R2().Y());
            if (c10 != null) {
                c10.R4(new b(vPNClientActivity));
            }
            if (c10 != null) {
                FragmentManager B0 = vPNClientActivity.B0();
                f0.o(B0, "supportFragmentManager");
                c10.show(B0, vPNClientActivity.R2().Y().getVendors());
            }
            vPNClientActivity.R2().Y0();
        }
    }

    private final void h3() {
        setTitle(R.string.vpn_client);
        ((f7) J1()).f81823j.setLoading(true);
        f1(((f7) J1()).f81818e.f22378b);
        X2();
        b3();
        k3();
        W2();
        V2(getIntent());
    }

    private final void i3() {
        i.e(this, new ComponentName(getApplicationContext(), VpnProvider.class));
    }

    private final void j3() {
        ((f7) J1()).f81832s.setTitleText("--");
        ((f7) J1()).f81832s.setContentText("");
        ((f7) J1()).f81834u.setText(getString(R.string.vpn_client_server_info_type, new Object[]{"--"}));
        ((f7) J1()).f81830q.setText(getString(R.string.vpn_client_server_info_ip, new Object[]{"--"}));
        ((f7) J1()).f81828o.setText(getString(R.string.vpn_client_server_info_dns, new Object[]{"--"}));
        ((f7) J1()).f81832s.setEndIcon((Drawable) null);
        ((f7) J1()).f81839z.setVisibility(8);
    }

    private final void k3() {
        ((f7) J1()).f81836w.setActionCheckedChangeListener(new e(this));
        ((f7) J1()).f81822i.setOnClickListener(new f(this));
        ((f7) J1()).C.setOnClickListener(new g(this));
        ((f7) J1()).H.setActionCheckedChangeListener(new h(this));
        ((f7) J1()).f81838y.setOnClickListener(new i(this));
        ((f7) J1()).f81820g.setOnClickListener(new j(this));
        ((f7) J1()).f81825l.setOnClickListener(new k(this));
        ((f7) J1()).f81827n.setBlankActionClickListener(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void l3(VPNClientActivity vPNClientActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(vPNClientActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (!z11) {
            return;
        }
        if (vPNClientActivity.R2().u0()) {
            ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            vPNClientActivity.onPageReadOnly(b10);
            ((f7) vPNClientActivity.J1()).H.setActionChecked(!z10);
            return;
        }
        vPNClientActivity.R2().S0(new VPNClientInfoBean((Boolean) null, Boolean.valueOf(z10), (ServerSettingBean) null, (ClientAccessBean) null, 13, (u) null));
    }

    /* access modifiers changed from: private */
    public static final void m3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$11", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            Intent intent = new Intent(vPNClientActivity, ServerManageActivity.class);
            g<Intent> gVar = vPNClientActivity.X;
            if (gVar == null) {
                f0.S("serverManageLauncher");
                gVar = null;
            }
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final void n3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$12", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            Intent intent = new Intent(vPNClientActivity, AccessPermissionActivity.class);
            g<Intent> gVar = vPNClientActivity.Y;
            if (gVar == null) {
                f0.S("accessPermissionLauncher");
                gVar = null;
            }
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final void o3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$13", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            vPNClientActivity.K1(ClientManageActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void p3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$14", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            SelectClientFragment selectClientFragment = new SelectClientFragment();
            FragmentManager B0 = vPNClientActivity.B0();
            f0.o(B0, "supportFragmentManager");
            selectClientFragment.show(B0, SelectClientFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void q3(VPNClientActivity vPNClientActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(vPNClientActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (!z11) {
            return;
        }
        if (vPNClientActivity.R2().u0()) {
            ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            vPNClientActivity.onPageReadOnly(b10);
            ((f7) vPNClientActivity.J1()).f81836w.setActionChecked(!z10);
            return;
        }
        vPNClientActivity.R2().S0(new VPNClientInfoBean(Boolean.valueOf(z10), (Boolean) null, (ServerSettingBean) null, (ClientAccessBean) null, 14, (u) null));
    }

    /* access modifiers changed from: private */
    public static final void r3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$8", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            if (vPNClientActivity.R2().u0()) {
                ConstraintLayout b10 = ((f7) vPNClientActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNClientActivity.onPageReadOnly(b10);
                return;
            }
            vPNClientActivity.v3();
        }
    }

    /* access modifiers changed from: private */
    public static final void s3(VPNClientActivity vPNClientActivity, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNClientActivity", "setVpnClientViewListener$lambda$9", new Object[]{view}))) {
            f0.p(vPNClientActivity, "this$0");
            vPNClientActivity.R2().V0(false);
            ((f7) vPNClientActivity.J1()).J.setVisibility(8);
        }
    }

    private final boolean t3() {
        if (R2().t0()) {
            return u3();
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r0 = r0.getServerSetting();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean u3() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r4.R2()
            androidx.lifecycle.LiveData r0 = r0.k0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r0
            r1 = 0
            if (r0 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r0.getServerSetting()
            if (r0 == 0) goto L_0x001c
            java.lang.String r0 = r0.getId()
            goto L_0x001d
        L_0x001c:
            r0 = r1
        L_0x001d:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x002a
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0028
            goto L_0x002a
        L_0x0028:
            r0 = r2
            goto L_0x002b
        L_0x002a:
            r0 = r3
        L_0x002b:
            if (r0 == 0) goto L_0x0051
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r4.R2()
            androidx.lifecycle.LiveData r0 = r0.i0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r0
            if (r0 == 0) goto L_0x0041
            java.util.List r1 = r0.getServerList()
        L_0x0041:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x004e
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r0 = r2
            goto L_0x004f
        L_0x004e:
            r0 = r3
        L_0x004f:
            if (r0 != 0) goto L_0x0052
        L_0x0051:
            r2 = r3
        L_0x0052:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.u3():boolean");
    }

    private final void v3() {
        if (R2().t0()) {
            VPNServerSelectFragment vPNServerSelectFragment = new VPNServerSelectFragment();
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            vPNServerSelectFragment.show(B0, VPNServerSelectFragment.class.getName());
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (R2().B0()) {
            String string = getString(R.string.vpn_wire_guard_vpn);
            f0.o(string, "getString(R.string.vpn_wire_guard_vpn)");
            arrayList.add(string);
            arrayList2.add(3);
        }
        if (R2().z0()) {
            String string2 = getString(R.string.vpn_server_open_vpn);
            f0.o(string2, "getString(R.string.vpn_server_open_vpn)");
            arrayList.add(string2);
            arrayList2.add(0);
        }
        if (R2().A0()) {
            String string3 = getString(R.string.port_service_type_pptp);
            f0.o(string3, "getString(R.string.port_service_type_pptp)");
            arrayList.add(string3);
            arrayList2.add(1);
        }
        if (R2().y0()) {
            String string4 = getString(R.string.vpn_server_l2tp_ipsec);
            f0.o(string4, "getString(R.string.vpn_server_l2tp_ipsec)");
            arrayList.add(string4);
            arrayList2.add(2);
        }
        x2.b F0 = new x2.b(this).L(R.layout.layout_vpn_type_select);
        f0.o(F0, "MaterialAlertDialogBuild…t.layout_vpn_type_select)");
        f.o(F0, new c(arrayList, arrayList2, this));
    }

    private final void w3() {
        CreateVpnWidgetGuideFragment createVpnWidgetGuideFragment = new CreateVpnWidgetGuideFragment();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        createVpnWidgetGuideFragment.show(B0, CreateVpnWidgetGuideFragment.class.getName());
    }

    private final void x3(String str) {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        String str2 = str;
        switch (str.hashCode()) {
            case -1847375948:
                if (str2.equals("wireguardvpn")) {
                    ServerSettingBean serverSettingBean = r0;
                    ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
                    tPModalBottomSheet = WireGuardFragment.f69542ad.a(serverSettingBean, "");
                    fragmentManager = B0();
                    f0.o(fragmentManager, "supportFragmentManager");
                    cls = WireGuardFragment.class;
                    break;
                } else {
                    return;
                }
            case -1391810702:
                if (str2.equals("l2tpvpn")) {
                    tPModalBottomSheet = L2tpVpnFragment.G6.a(new ServerSettingBean((String) null, "l2tpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null), "");
                    fragmentManager = B0();
                    f0.o(fragmentManager, "supportFragmentManager");
                    cls = L2tpVpnFragment.class;
                    break;
                } else {
                    return;
                }
            case -1263171990:
                if (str2.equals("openvpn")) {
                    tPModalBottomSheet = OpenVpnFragment.S7.a(new ServerSettingBean((String) null, "openvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null), "");
                    fragmentManager = B0();
                    f0.o(fragmentManager, "supportFragmentManager");
                    cls = OpenVpnFragment.class;
                    break;
                } else {
                    return;
                }
            case -361755912:
                if (str2.equals("pptpvpn")) {
                    tPModalBottomSheet = PptpVpnFragment.G6.a(new ServerSettingBean((String) null, "pptpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null), "");
                    fragmentManager = B0();
                    f0.o(fragmentManager, "supportFragmentManager");
                    cls = PptpVpnFragment.class;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private final void y3(String str) {
        ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, str, false, false, 6, (Object) null);
        if (b10 != null) {
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            b10.show(B0, str + " login page");
        }
    }

    private final void z3() {
        R2().k0().j(this, new s(new VPNClientActivity$subscribeToViewModel$1(this)));
        R2().i0().j(this, new t(new VPNClientActivity$subscribeToViewModel$2(this)));
        R2().j0().j(this, new u(new VPNClientActivity$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K2 */
    public f7 t1(@Nullable Bundle bundle) {
        f7 c10 = f7.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        a3();
        h3();
        z3();
        R2().g0();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vpn_guide_help, menu);
        MenuItem menuItem = null;
        MenuItem findItem = menu != null ? menu.findItem(R.id.menu_vpn_item_guide) : null;
        this.f69497i1 = findItem;
        if (findItem != null) {
            findItem.setVisible(u3());
        }
        if (menu != null) {
            menuItem = menu.findItem(R.id.menu_vpn_item_help);
        }
        this.f69496b1 = menuItem;
        if (menuItem == null) {
            return true;
        }
        menuItem.setVisible(t3());
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == R.id.menu_vpn_item_guide) {
            w3();
            return true;
        } else if (menuItem.getItemId() != R.id.menu_vpn_item_help) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            Intent intent = new Intent(this, VPNClientInfoActivity.class);
            g<Intent> gVar = this.Z;
            if (gVar == null) {
                f0.S("showVPNSubscribeLauncher");
                gVar = null;
            }
            gVar.b(intent);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        R2().Y0();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        R2().X0(0);
    }

    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10 && R2().e0()) {
            w3();
            R2().R0(false);
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }
}
