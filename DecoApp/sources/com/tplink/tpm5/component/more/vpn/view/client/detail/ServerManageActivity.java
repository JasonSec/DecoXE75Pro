package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.extentions.f;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.VPNServerSelectFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.L2tpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.OpenVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.PptpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel;
import ej.b;
import gk.a6;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\u0012\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X.¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/ServerManageActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/a6;", "Lkotlin/d1;", "F2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "server", "", "oldServer", "newServer", "Z2", "G2", "T2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "info", "a3", "", "errorCode", "C2", "", "E2", "H2", "action", "D2", "P2", "message", "id", "M2", "I2", "R2", "Landroid/os/Bundle;", "savedInstanceState", "z2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "finish", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "M", "Lkotlin/p;", "A2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "P", "B2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "wireGuardViewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter;", "Q", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter;", "serverAdapter", "S", "Landroid/view/MenuItem;", "addMenuItem", "W", "Z", "removeEnabledServer", "<init>", "()V", "X", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ServerManageActivity extends BaseMvvmActivity<a6> {
    @NotNull
    public static final a X = new a((u) null);
    private static final int Y = 6;
    private static final int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f69627b1 = 1;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f69628i1 = 2;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f69629v1 = 3;
    @NotNull
    private final p M = r.a(new ServerManageActivity$viewModel$2(this));
    @NotNull
    private final p P = r.a(new ServerManageActivity$wireGuardViewModel$2(this));
    private ServerListAdapter Q;
    @Nullable
    private MenuItem S;
    private boolean W;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/ServerManageActivity$a;", "", "", "MAX_SERVER_COUNT", "I", "VPN_TYPE_L2TP", "VPN_TYPE_OPEN", "VPN_TYPE_PPTP", "VPN_TYPE_WIREGUARD", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/detail/ServerManageActivity$b", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$b;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "server", "", "oldServer", "newServer", "Lkotlin/d1;", "a", "b", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ServerListAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ServerManageActivity f69630a;

        b(ServerManageActivity serverManageActivity) {
            this.f69630a = serverManageActivity;
        }

        public void a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str, @NotNull String str2) {
            f0.p(serverSettingBean, "server");
            f0.p(str, "oldServer");
            f0.p(str2, "newServer");
            this.f69630a.Z2(serverSettingBean, str, str2);
        }

        public void b(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "server");
            this.f69630a.I2(serverSettingBean);
        }

        public void c(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "server");
            this.f69630a.G2(serverSettingBean);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/detail/ServerManageActivity$c", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList<String> f69631a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<Integer> f69632b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ServerManageActivity f69633c;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/detail/ServerManageActivity$c$a", "Lej/b$a;", "", "action", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements b.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ServerManageActivity f69634a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.c f69635b;

            a(ServerManageActivity serverManageActivity, androidx.appcompat.app.c cVar) {
                this.f69634a = serverManageActivity;
                this.f69635b = cVar;
            }

            public void a(int i10) {
                this.f69634a.D2(i10);
                this.f69635b.dismiss();
            }
        }

        c(ArrayList<String> arrayList, ArrayList<Integer> arrayList2, ServerManageActivity serverManageActivity) {
            this.f69631a = arrayList;
            this.f69632b = arrayList2;
            this.f69633c = serverManageActivity;
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
            ej.b bVar = new ej.b(this.f69631a, this.f69632b);
            bVar.i(new a(this.f69633c, cVar));
            if (recyclerView != null) {
                recyclerView.setAdapter(bVar);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((ServerSettingBean) t10).getName(), ((ServerSettingBean) t11).getName());
        }
    }

    private final VPNClientViewModel A2() {
        return (VPNClientViewModel) this.M.getValue();
    }

    private final WireGuardVPNClientViewModel B2() {
        return (WireGuardVPNClientViewModel) this.P.getValue();
    }

    /* access modifiers changed from: private */
    public final void C2(int i10) {
        if (i10 != 0) {
            nk.b.D(getString(i10 == -5502 ? R.string.vpn_server_description_exists : R.string.common_save_failed), ((a6) J1()).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public final void D2(int i10) {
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
    public final void E2(boolean z10) {
        if (!z10) {
            nk.b.D(getString(R.string.common_save_failed), ((a6) J1()).getRoot());
        }
    }

    private final void F2() {
        String str;
        ServerSettingBean serverSetting;
        setTitle(R.string.advanced_vpn_server);
        ((a6) J1()).f80439c.setLoading(true);
        VPNClientInfoBean f10 = A2().k0().f();
        if (f10 == null || (serverSetting = f10.getServerSetting()) == null || (str = serverSetting.getId()) == null) {
            str = "";
        }
        ServerListAdapter serverListAdapter = new ServerListAdapter(str, new ArrayList(), A2().s0());
        this.Q = serverListAdapter;
        serverListAdapter.u(new b(this));
        RecyclerView recyclerView = ((a6) J1()).f80440d;
        ServerListAdapter serverListAdapter2 = this.Q;
        if (serverListAdapter2 == null) {
            f0.S("serverAdapter");
            serverListAdapter2 = null;
        }
        recyclerView.setAdapter(serverListAdapter2);
    }

    /* access modifiers changed from: private */
    public final void G2(ServerSettingBean serverSettingBean) {
        TPModalBottomSheet a10;
        FragmentManager B0;
        Class cls;
        String type = serverSettingBean.getType();
        if (type != null) {
            ServerListAdapter serverListAdapter = null;
            switch (type.hashCode()) {
                case -1847375948:
                    if (type.equals("wireguardvpn")) {
                        if (A2().B0()) {
                            WireGuardFragment.a aVar = WireGuardFragment.f69542ad;
                            ServerListAdapter serverListAdapter2 = this.Q;
                            if (serverListAdapter2 == null) {
                                f0.S("serverAdapter");
                            } else {
                                serverListAdapter = serverListAdapter2;
                            }
                            a10 = aVar.a(serverSettingBean, serverListAdapter.p());
                            B0 = B0();
                            f0.o(B0, "supportFragmentManager");
                            cls = WireGuardFragment.class;
                            break;
                        } else {
                            R2();
                            return;
                        }
                    } else {
                        return;
                    }
                case -1391810702:
                    if (type.equals("l2tpvpn")) {
                        L2tpVpnFragment.a aVar2 = L2tpVpnFragment.G6;
                        ServerListAdapter serverListAdapter3 = this.Q;
                        if (serverListAdapter3 == null) {
                            f0.S("serverAdapter");
                        } else {
                            serverListAdapter = serverListAdapter3;
                        }
                        a10 = aVar2.a(serverSettingBean, serverListAdapter.p());
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = L2tpVpnFragment.class;
                        break;
                    } else {
                        return;
                    }
                case -1263171990:
                    if (type.equals("openvpn")) {
                        OpenVpnFragment.a aVar3 = OpenVpnFragment.S7;
                        ServerListAdapter serverListAdapter4 = this.Q;
                        if (serverListAdapter4 == null) {
                            f0.S("serverAdapter");
                        } else {
                            serverListAdapter = serverListAdapter4;
                        }
                        a10 = aVar3.a(serverSettingBean, serverListAdapter.p());
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = OpenVpnFragment.class;
                        break;
                    } else {
                        return;
                    }
                case -361755912:
                    if (type.equals("pptpvpn")) {
                        PptpVpnFragment.a aVar4 = PptpVpnFragment.G6;
                        ServerListAdapter serverListAdapter5 = this.Q;
                        if (serverListAdapter5 == null) {
                            f0.S("serverAdapter");
                        } else {
                            serverListAdapter = serverListAdapter5;
                        }
                        a10 = aVar4.a(serverSettingBean, serverListAdapter.p());
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = PptpVpnFragment.class;
                        break;
                    } else {
                        return;
                    }
                default:
                    return;
            }
            a10.show(B0, cls.getName());
        }
    }

    private final void H2() {
        if (A2().t0()) {
            VPNServerSelectFragment vPNServerSelectFragment = new VPNServerSelectFragment();
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            vPNServerSelectFragment.show(B0, VPNServerSelectFragment.class.getName());
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (A2().B0()) {
            arrayList.add(getString(R.string.vpn_wire_guard_vpn));
            arrayList2.add(3);
        }
        if (A2().z0()) {
            arrayList.add(getString(R.string.vpn_server_open_vpn));
            arrayList2.add(0);
        }
        if (A2().A0()) {
            arrayList.add(getString(R.string.port_service_type_pptp));
            arrayList2.add(1);
        }
        if (A2().y0()) {
            arrayList.add(getString(R.string.vpn_server_l2tp_ipsec));
            arrayList2.add(2);
        }
        x2.b F0 = new x2.b(this).L(R.layout.layout_vpn_type_select);
        f0.o(F0, "MaterialAlertDialogBuild…t.layout_vpn_type_select)");
        f.o(F0, new c(arrayList, arrayList2, this));
    }

    /* access modifiers changed from: private */
    public final void I2(ServerSettingBean serverSettingBean) {
        DialogInterface.OnClickListener onClickListener;
        String str;
        x2.b bVar = new x2.b(this, 2132017987);
        String id2 = serverSettingBean.getId();
        ServerListAdapter serverListAdapter = this.Q;
        if (serverListAdapter == null) {
            f0.S("serverAdapter");
            serverListAdapter = null;
        }
        if (f0.g(id2, serverListAdapter.p())) {
            bVar.K(getString(R.string.vpn_server_delete_title, new Object[]{serverSettingBean.getName()}));
            bVar.n(getString(R.string.vpn_server_disconnect_delete_message, new Object[]{serverSettingBean.getName()}));
            str = getString(R.string.vpn_server_disconnect_delete);
            onClickListener = new i(serverSettingBean, this);
        } else {
            bVar.n(getString(R.string.vpn_server_delete_title, new Object[]{serverSettingBean.getName()}));
            str = getString(R.string.common_delete);
            onClickListener = new l(this, serverSettingBean);
        }
        bVar.C(str, onClickListener);
        bVar.r(R.string.common_cancel, new m());
        bVar.O();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001e, code lost:
        r0 = r0.getServerSetting();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void J2(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1, com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity r2, android.content.DialogInterface r3, int r4) {
        /*
            java.lang.String r4 = "$server"
            kotlin.jvm.internal.f0.p(r1, r4)
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.f0.p(r2, r4)
            java.lang.String r4 = r1.getId()
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r2.A2()
            androidx.lifecycle.LiveData r0 = r0.k0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r0
            if (r0 == 0) goto L_0x0029
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r0.getServerSetting()
            if (r0 == 0) goto L_0x0029
            java.lang.String r0 = r0.getId()
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 == 0) goto L_0x0033
            r4 = 1
            r2.W = r4
        L_0x0033:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r2 = r2.A2()
            r2.K0(r1)
            r3.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity.J2(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean, com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity, android.content.DialogInterface, int):void");
    }

    /* access modifiers changed from: private */
    public static final void K2(ServerManageActivity serverManageActivity, ServerSettingBean serverSettingBean, DialogInterface dialogInterface, int i10) {
        f0.p(serverManageActivity, "this$0");
        f0.p(serverSettingBean, "$server");
        serverManageActivity.A2().K0(serverSettingBean);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void L2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void M2(String str, String str2) {
        x2.b bVar = new x2.b(this);
        bVar.J(R.string.vpn_client_switch_title);
        bVar.n(str);
        bVar.B(R.string.delta_device_switch, new o(this, str2));
        bVar.s(getString(R.string.common_cancel), new p());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void N2(ServerManageActivity serverManageActivity, String str, DialogInterface dialogInterface, int i10) {
        f0.p(serverManageActivity, "this$0");
        f0.p(str, "$id");
        ServerListAdapter serverListAdapter = serverManageActivity.Q;
        if (serverListAdapter == null) {
            f0.S("serverAdapter");
            serverListAdapter = null;
        }
        serverListAdapter.t(str);
        dialogInterface.dismiss();
        serverManageActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void O2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0015, code lost:
        r1 = r1.getMaxCount();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P2() {
        /*
            r4 = this;
            x2.b r0 = new x2.b
            r0.<init>(r4)
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r1 = r4.A2()
            androidx.lifecycle.LiveData r1 = r1.i0()
            java.lang.Object r1 = r1.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r1
            if (r1 == 0) goto L_0x0020
            java.lang.Integer r1 = r1.getMaxCount()
            if (r1 == 0) goto L_0x0020
            int r1 = r1.intValue()
            goto L_0x0021
        L_0x0020:
            r1 = 6
        L_0x0021:
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2[r3] = r1
            r1 = 2131960750(0x7f1323ae, float:1.9558177E38)
            java.lang.String r1 = r4.getString(r1, r2)
            r0.n(r1)
            com.tplink.tpm5.component.more.vpn.view.client.detail.k r1 = new com.tplink.tpm5.component.more.vpn.view.client.detail.k
            r1.<init>()
            r2 = 2131953198(0x7f13062e, float:1.954286E38)
            r0.B(r2, r1)
            r0.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity.P2():void");
    }

    /* access modifiers changed from: private */
    public static final void Q2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void R2() {
        x2.b bVar = new x2.b(this);
        bVar.m(R.string.vpn_wire_guard_fap_not_supported);
        bVar.B(R.string.common_ok, new n());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void S2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void T2() {
        A2().i0().j(this, new q(new ServerManageActivity$subscribeToViewModel$1(this)));
        A2().d0().j(this, new r(new ServerManageActivity$subscribeToViewModel$2(this)));
        B2().d0().j(this, new s(new ServerManageActivity$subscribeToViewModel$3(this)));
        A2().f0().j(this, new t(new ServerManageActivity$subscribeToViewModel$4(this)));
        B2().f0().j(this, new j(new ServerManageActivity$subscribeToViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void U2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void Z2(ServerSettingBean serverSettingBean, String str, String str2) {
        if (!f0.g(serverSettingBean.getType(), "wireguardvpn") || A2().B0()) {
            String string = getString(R.string.vpn_client_switch_message, new Object[]{str, str2});
            f0.o(string, "getString(R.string.vpn_c…ge, oldServer, newServer)");
            String id2 = serverSettingBean.getId();
            if (id2 == null) {
                id2 = "";
            }
            M2(string, id2);
            return;
        }
        R2();
    }

    /* access modifiers changed from: private */
    public final void a3(ServerListBean serverListBean) {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setVisible(true);
        }
        if (this.Q != null) {
            ((a6) J1()).f80439c.setLoading(false);
            List<ServerSettingBean> serverList = serverListBean.getServerList();
            if (serverList != null) {
                ServerListAdapter serverListAdapter = null;
                if (serverList.isEmpty()) {
                    ServerListAdapter serverListAdapter2 = this.Q;
                    if (serverListAdapter2 == null) {
                        f0.S("serverAdapter");
                    } else {
                        serverListAdapter = serverListAdapter2;
                    }
                    serverListAdapter.t("");
                    finish();
                    return;
                }
                if (serverList.size() > 1) {
                    y.n0(serverList, new d());
                }
                ServerListAdapter serverListAdapter3 = this.Q;
                if (serverListAdapter3 == null) {
                    f0.S("serverAdapter");
                } else {
                    serverListAdapter = serverListAdapter3;
                }
                serverListAdapter.v(serverList);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        F2();
        T2();
        A2().g0();
    }

    public void finish() {
        ServerListAdapter serverListAdapter = this.Q;
        if (serverListAdapter != null) {
            ServerListAdapter serverListAdapter2 = null;
            if (serverListAdapter == null) {
                f0.S("serverAdapter");
                serverListAdapter = null;
            }
            if (serverListAdapter.q() != 0) {
                Intent intent = new Intent();
                ServerListAdapter serverListAdapter3 = this.Q;
                if (serverListAdapter3 == null) {
                    f0.S("serverAdapter");
                } else {
                    serverListAdapter2 = serverListAdapter3;
                }
                intent.putExtra(VPNClientActivity.f69494y1, serverListAdapter2.p());
                intent.putExtra(VPNClientActivity.V1, this.W);
                setResult(-1, intent);
            }
        }
        super.finish();
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(R.id.common_add);
        this.S = findItem;
        if (findItem != null) {
            findItem.setTitle((CharSequence) null);
            findItem.setVisible(A2().i0().f() != null);
            p0.p(findItem, getString(R.string.vpn_server_add_vpn_server));
        }
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001e, code lost:
        r0 = r0.getMaxCount();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onOptionsItemSelected(@org.jetbrains.annotations.NotNull android.view.MenuItem r3) {
        /*
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.f0.p(r3, r0)
            int r0 = r3.getItemId()
            r1 = 2131297770(0x7f0905ea, float:1.8213494E38)
            if (r0 != r1) goto L_0x0041
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r0 = r2.A2()
            androidx.lifecycle.LiveData r0 = r0.i0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r0
            if (r0 == 0) goto L_0x0029
            java.lang.Integer r0 = r0.getMaxCount()
            if (r0 == 0) goto L_0x0029
            int r0 = r0.intValue()
            goto L_0x002a
        L_0x0029:
            r0 = 6
        L_0x002a:
            com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter r1 = r2.Q
            if (r1 != 0) goto L_0x0034
            java.lang.String r1 = "serverAdapter"
            kotlin.jvm.internal.f0.S(r1)
            r1 = 0
        L_0x0034:
            int r1 = r1.q()
            if (r1 >= r0) goto L_0x003e
            r2.H2()
            goto L_0x0041
        L_0x003e:
            r2.P2()
        L_0x0041:
            boolean r3 = super.onOptionsItemSelected(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.detail.ServerManageActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z2 */
    public a6 t1(@Nullable Bundle bundle) {
        a6 c10 = a6.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
