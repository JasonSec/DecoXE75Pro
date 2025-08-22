package com.tplink.tpm5.component.more.vpn.view.server;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.extentions.f;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.view.DDNSActivity;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.vpn.view.server.config.L2TPVPNServerFragment;
import com.tplink.tpm5.component.more.vpn.view.server.config.OpenVPNServerFragment;
import com.tplink.tpm5.component.more.vpn.view.server.config.PPTPVPNServerFragment;
import com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNServerFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import com.tplink.tpm5.util.spannable.d;
import ej.b;
import gk.i7;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J$\u0010\u0015\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J \u0010$\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\b\u0010&\u001a\u00020\u0003H\u0002J\b\u0010'\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020(H\u0002J\u0012\u0010,\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010-\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\u0010\u00100\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00103\u001a\u00020\u001b2\u0006\u00102\u001a\u000201H\u0016R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006E"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/i7;", "Lkotlin/d1;", "f3", "p3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "result", "v3", "", "errorCode", "d3", "e3", "errorTextResId", "m3", "O2", "i3", "", "", "list", "actions", "j3", "action", "X2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "V2", "", "isChecked", "Y2", "W2", "Landroid/view/View;", "v", "type", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientBean;", "client", "R2", "k3", "n3", "h3", "Landroid/text/SpannableString;", "L2", "Landroid/os/Bundle;", "savedInstanceState", "K2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "M", "Lkotlin/p;", "N2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter;", "P", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter;", "vpnServerAdapter", "Q", "Landroid/view/MenuItem;", "addMenuItem", "<init>", "()V", "S", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNServerActivity extends BaseMvvmActivity<i7> {
    @NotNull
    public static final a S = new a((u) null);
    private static final int W = -1;
    private static final int X = 0;
    private static final int Y = 1;
    private static final int Z = 2;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f69831b1 = 3;

    /* renamed from: i1  reason: collision with root package name */
    private static sb.c f69832i1;
    @NotNull
    private final p M = r.a(new VPNServerActivity$viewModel$2(this));
    @Nullable
    private VPNServerAdapter P;
    @Nullable
    private MenuItem Q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity$a;", "", "", "VPN_TYPE_L2TP", "I", "VPN_TYPE_NONE", "VPN_TYPE_OPEN", "VPN_TYPE_PPTP", "VPN_TYPE_WIREGUARD", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity$b", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$a;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "Lkotlin/d1;", "a", "", "isChecked", "d", "b", "Landroid/view/View$OnLongClickListener;", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements VPNServerAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNServerActivity f69833a;

        b(VPNServerActivity vPNServerActivity) {
            this.f69833a = vPNServerActivity;
        }

        /* access modifiers changed from: private */
        public static final boolean g(VPNServerActivity vPNServerActivity, View view) {
            f0.p(vPNServerActivity, "this$0");
            ConstraintLayout b10 = VPNServerActivity.y2(vPNServerActivity).getRoot();
            f0.o(b10, "viewBinding.root");
            vPNServerActivity.onPageReadOnly(b10);
            return true;
        }

        /* access modifiers changed from: private */
        public static final boolean h(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean, View view) {
            f0.p(vPNServerActivity, "this$0");
            f0.p(vPNServerBean, "$server");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean");
            ClientBean clientBean = (ClientBean) tag;
            f0.o(view, "it");
            String type = vPNServerBean.getType();
            if (type == null) {
                type = "";
            }
            vPNServerActivity.R2(view, type, clientBean);
            return true;
        }

        public void a(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, "server");
            if (this.f69833a.N2().G1()) {
                VPNServerActivity vPNServerActivity = this.f69833a;
                ConstraintLayout b10 = VPNServerActivity.y2(vPNServerActivity).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNServerActivity.onPageReadOnly(b10);
                return;
            }
            this.f69833a.V2(vPNServerBean);
        }

        public void b(@NotNull VPNServerBean vPNServerBean, boolean z10) {
            f0.p(vPNServerBean, "server");
            if (this.f69833a.N2().G1()) {
                VPNServerActivity vPNServerActivity = this.f69833a;
                ConstraintLayout b10 = VPNServerActivity.y2(vPNServerActivity).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNServerActivity.onPageReadOnly(b10);
                return;
            }
            this.f69833a.W2(vPNServerBean, z10);
        }

        @NotNull
        public View.OnLongClickListener c(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, "server");
            return this.f69833a.N2().G1() ? new s(this.f69833a) : new t(this.f69833a, vPNServerBean);
        }

        public void d(@NotNull VPNServerBean vPNServerBean, boolean z10) {
            f0.p(vPNServerBean, "server");
            if (this.f69833a.N2().G1()) {
                VPNServerActivity vPNServerActivity = this.f69833a;
                ConstraintLayout b10 = VPNServerActivity.y2(vPNServerActivity).getRoot();
                f0.o(b10, "viewBinding.root");
                vPNServerActivity.onPageReadOnly(b10);
                return;
            }
            this.f69833a.Y2(vPNServerBean, z10);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity$c", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List<String> f69834a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<Integer> f69835b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ VPNServerActivity f69836c;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity$c$a", "Lej/b$a;", "", "action", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements b.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ VPNServerActivity f69837a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.c f69838b;

            a(VPNServerActivity vPNServerActivity, androidx.appcompat.app.c cVar) {
                this.f69837a = vPNServerActivity;
                this.f69838b = cVar;
            }

            public void a(int i10) {
                this.f69837a.X2(i10);
                if (i10 != -1) {
                    this.f69838b.dismiss();
                }
            }
        }

        c(List<String> list, List<Integer> list2, VPNServerActivity vPNServerActivity) {
            this.f69834a = list;
            this.f69835b = list2;
            this.f69836c = vPNServerActivity;
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
            ej.b bVar = new ej.b(this.f69834a, this.f69835b);
            bVar.i(new a(this.f69836c, cVar));
            if (recyclerView != null) {
                recyclerView.setAdapter(bVar);
            }
        }
    }

    private final SpannableString L2() {
        String string = getString(R.string.vpn_server_ddns_message_v2);
        f0.o(string, "getString(R.string.vpn_server_ddns_message_v2)");
        String string2 = getString(R.string.ddns_title);
        f0.o(string2, "getString(R.string.ddns_title)");
        String str = string;
        String str2 = string2;
        SpannableString q10 = d.H().q(this, string, StringsKt__StringsKt.r3(str, str2, 0, false, 6, (Object) null), StringsKt__StringsKt.r3(str, str2, 0, false, 6, (Object) null) + string2.length(), true, nk.b.r(this), nk.b.u(this), new f(this));
        f0.o(q10, "getInstance().generateSp…ty::class.java)\n        }");
        return q10;
    }

    /* access modifiers changed from: private */
    public static final void M2(VPNServerActivity vPNServerActivity, View view) {
        f0.p(vPNServerActivity, "this$0");
        vPNServerActivity.K1(DDNSActivity.class);
    }

    /* access modifiers changed from: private */
    public final VPNServerViewModel N2() {
        return (VPNServerViewModel) this.M.getValue();
    }

    private final void O2() {
        if (N2().G1()) {
            ConstraintLayout b10 = ((i7) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            onPageReadOnly(b10);
        } else if (h3()) {
            i3();
        } else {
            new x2.b(this).K(getString(R.string.vpn_server_enable_ddns)).m(R.string.vpn_server_ddns_dialog_v2).C(getString(R.string.vpn_server_enable_ddns_positive), new n(this)).s(getString(R.string.usb_not_now), new o(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void P2(VPNServerActivity vPNServerActivity, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerActivity, "this$0");
        vPNServerActivity.K1(DDNSActivity.class);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void Q2(VPNServerActivity vPNServerActivity, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerActivity, "this$0");
        vPNServerActivity.i3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void R2(View view, String str, ClientBean clientBean) {
        new TPPopupMenu(this, view, R.menu.mp_menu_remove).l(new a(this, clientBean, str)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean S2(VPNServerActivity vPNServerActivity, ClientBean clientBean, String str, MenuItem menuItem) {
        f0.p(vPNServerActivity, "this$0");
        f0.p(clientBean, "$client");
        f0.p(str, "$type");
        if (menuItem.getItemId() != R.id.menu_remove) {
            return true;
        }
        x2.b bVar = new x2.b(vPNServerActivity, 2132017853);
        bVar.J(R.string.vpn_server_remove_this_device);
        bVar.n(clientBean.getIp());
        bVar.B(R.string.common_remove, new g(vPNServerActivity, str, clientBean));
        bVar.s(vPNServerActivity.getString(R.string.common_cancel), new h());
        bVar.O();
        return true;
    }

    /* access modifiers changed from: private */
    public static final void T2(VPNServerActivity vPNServerActivity, String str, ClientBean clientBean, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerActivity, "this$0");
        f0.p(str, "$type");
        f0.p(clientBean, "$client");
        vPNServerActivity.N2().u0(str, clientBean.getConnectedId());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void U2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void V2(VPNServerBean vPNServerBean) {
        TPModalBottomSheet a10;
        FragmentManager B0;
        Class cls;
        String type = vPNServerBean.getType();
        if (type != null) {
            switch (type.hashCode()) {
                case -1847375948:
                    if (type.equals("wireguardvpn")) {
                        if (N2().H1()) {
                            a10 = WireGuardVPNServerFragment.f69875ad.a(vPNServerBean);
                            B0 = B0();
                            f0.o(B0, "supportFragmentManager");
                            cls = WireGuardVPNServerFragment.class;
                            break;
                        } else {
                            n3();
                            return;
                        }
                    } else {
                        return;
                    }
                case -1391810702:
                    if (type.equals("l2tpvpn")) {
                        a10 = L2TPVPNServerFragment.f69844w3.a(vPNServerBean);
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = L2TPVPNServerFragment.class;
                        break;
                    } else {
                        return;
                    }
                case -1263171990:
                    if (type.equals("openvpn")) {
                        a10 = OpenVPNServerFragment.f69849w3.a(vPNServerBean);
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = OpenVPNServerFragment.class;
                        break;
                    } else {
                        return;
                    }
                case -361755912:
                    if (type.equals("pptpvpn")) {
                        a10 = PPTPVPNServerFragment.f69854w3.a(vPNServerBean);
                        B0 = B0();
                        f0.o(B0, "supportFragmentManager");
                        cls = PPTPVPNServerFragment.class;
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

    /* access modifiers changed from: private */
    public final void W2(VPNServerBean vPNServerBean, boolean z10) {
        VPNServerViewModel N2 = N2();
        String name = vPNServerBean.getName();
        String type = vPNServerBean.getType();
        String protocol = vPNServerBean.getProtocol();
        String clientAccessType = vPNServerBean.getClientAccessType();
        Integer port = vPNServerBean.getPort();
        String subnet = vPNServerBean.getSubnet();
        String mask = vPNServerBean.getMask();
        Boolean netBIOS = vPNServerBean.getNetBIOS();
        Boolean unencryptedAccess = vPNServerBean.getUnencryptedAccess();
        String clientIP = vPNServerBean.getClientIP();
        VPNServerBean vPNServerBean2 = r1;
        VPNServerBean vPNServerBean3 = new VPNServerBean(name, type, Boolean.valueOf(z10), (List) null, protocol, clientAccessType, port, subnet, mask, netBIOS, unencryptedAccess, vPNServerBean.getIpSec(), clientIP, (List) null, vPNServerBean.getTunnelIp(), vPNServerBean.getListenPort(), vPNServerBean.getDnsAllowed(), vPNServerBean.getKeepAlive(), (String) null, (String) null, 794632, (u) null);
        N2.L1(vPNServerBean2);
    }

    /* access modifiers changed from: private */
    public final void X2(int i10) {
        FragmentManager fragmentManager;
        Class cls;
        TPModalBottomSheet tPModalBottomSheet;
        int i11 = i10;
        if (i11 == 0) {
            OpenVPNServerFragment.a aVar = OpenVPNServerFragment.f69849w3;
            VPNServerBean vPNServerBean = r2;
            VPNServerBean vPNServerBean2 = new VPNServerBean((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
            tPModalBottomSheet = aVar.a(vPNServerBean);
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = OpenVPNServerFragment.class;
        } else if (i11 == 1) {
            PPTPVPNServerFragment.a aVar2 = PPTPVPNServerFragment.f69854w3;
            VPNServerBean vPNServerBean3 = r2;
            VPNServerBean vPNServerBean4 = new VPNServerBean((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
            tPModalBottomSheet = aVar2.a(vPNServerBean3);
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = PPTPVPNServerFragment.class;
        } else if (i11 == 2) {
            L2TPVPNServerFragment.a aVar3 = L2TPVPNServerFragment.f69844w3;
            VPNServerBean vPNServerBean5 = r2;
            VPNServerBean vPNServerBean6 = new VPNServerBean((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
            tPModalBottomSheet = aVar3.a(vPNServerBean5);
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = L2TPVPNServerFragment.class;
        } else if (i11 == 3) {
            WireGuardVPNServerFragment.a aVar4 = WireGuardVPNServerFragment.f69875ad;
            VPNServerBean vPNServerBean7 = r2;
            VPNServerBean vPNServerBean8 = new VPNServerBean((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
            tPModalBottomSheet = aVar4.a(vPNServerBean7);
            fragmentManager = B0();
            f0.o(fragmentManager, "supportFragmentManager");
            cls = WireGuardVPNServerFragment.class;
        } else {
            return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: private */
    public final void Y2(VPNServerBean vPNServerBean, boolean z10) {
        x2.b bVar;
        String str;
        DialogInterface.OnClickListener onClickListener;
        if (z10) {
            bVar = new x2.b(this, 2132017853);
            bVar.K(getString(R.string.vpn_server_delete_title, new Object[]{vPNServerBean.getName()}));
            bVar.n(getString(R.string.vpn_server_disconnect_delete_message, new Object[]{vPNServerBean.getName()}));
            bVar.B(R.string.vpn_server_disconnect_delete, new j(this, vPNServerBean));
            str = getString(R.string.common_cancel);
            new k
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0044: CONSTRUCTOR  (r0v3 ? I:com.tplink.tpm5.component.more.vpn.view.server.k) =  call: com.tplink.tpm5.component.more.vpn.view.server.k.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.more.vpn.view.server.VPNServerActivity.Y2(com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean, boolean):void, dex: classes6.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v3 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                this = this;
                r0 = 2131953038(0x7f13058e, float:1.9542536E38)
                r1 = 2131960890(0x7f13243a, float:1.9558461E38)
                r2 = 2132017853(0x7f1402bd, float:1.9673996E38)
                r3 = 0
                r4 = 1
                if (r8 == 0) goto L_0x0048
                x2.b r8 = new x2.b
                r8.<init>(r6, r2)
                java.lang.Object[] r2 = new java.lang.Object[r4]
                java.lang.String r5 = r7.getName()
                r2[r3] = r5
                java.lang.String r1 = r6.getString(r1, r2)
                r8.K(r1)
                java.lang.Object[] r1 = new java.lang.Object[r4]
                java.lang.String r2 = r7.getName()
                r1[r3] = r2
                r2 = 2131960894(0x7f13243e, float:1.955847E38)
                java.lang.String r1 = r6.getString(r2, r1)
                r8.n(r1)
                com.tplink.tpm5.component.more.vpn.view.server.j r1 = new com.tplink.tpm5.component.more.vpn.view.server.j
                r1.<init>(r6, r7)
                r7 = 2131960893(0x7f13243d, float:1.9558468E38)
                r8.B(r7, r1)
                java.lang.String r7 = r6.getString(r0)
                com.tplink.tpm5.component.more.vpn.view.server.k r0 = new com.tplink.tpm5.component.more.vpn.view.server.k
                r0.<init>()
                goto L_0x0070
            L_0x0048:
                x2.b r8 = new x2.b
                r8.<init>(r6, r2)
                java.lang.Object[] r2 = new java.lang.Object[r4]
                java.lang.String r4 = r7.getName()
                r2[r3] = r4
                java.lang.String r1 = r6.getString(r1, r2)
                r8.K(r1)
                com.tplink.tpm5.component.more.vpn.view.server.l r1 = new com.tplink.tpm5.component.more.vpn.view.server.l
                r1.<init>(r6, r7)
                r7 = 2131953073(0x7f1305b1, float:1.9542607E38)
                r8.B(r7, r1)
                java.lang.String r7 = r6.getString(r0)
                com.tplink.tpm5.component.more.vpn.view.server.m r0 = new com.tplink.tpm5.component.more.vpn.view.server.m
                r0.<init>()
            L_0x0070:
                r8.s(r7, r0)
                r8.O()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.VPNServerActivity.Y2(com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean, boolean):void");
        }

        /* access modifiers changed from: private */
        public static final void Z2(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void a3(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean, DialogInterface dialogInterface, int i10) {
            f0.p(vPNServerActivity, "this$0");
            f0.p(vPNServerBean, "$server");
            VPNServerViewModel N2 = vPNServerActivity.N2();
            String type = vPNServerBean.getType();
            if (type == null) {
                type = "";
            }
            N2.d2(type);
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void b3(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean, DialogInterface dialogInterface, int i10) {
            f0.p(vPNServerActivity, "this$0");
            f0.p(vPNServerBean, "$server");
            VPNServerViewModel N2 = vPNServerActivity.N2();
            String type = vPNServerBean.getType();
            if (type == null) {
                type = "";
            }
            N2.d2(type);
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void c3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public final void d3(int i10) {
            int i11;
            if (i10 != 0) {
                switch (i10) {
                    case s.a.f56604x1:
                        i11 = R.string.vpn_server_client_ip_conflict_l2tp;
                        break;
                    case s.a.f56601w1:
                        i11 = R.string.vpn_server_client_ip_conflict_pptp;
                        break;
                    case s.a.f56597v1:
                        i11 = R.string.vpn_server_client_ip_conflict_open;
                        break;
                    case s.a.f56593u1:
                        i11 = R.string.vpn_server_client_ip_conflict_wan;
                        break;
                    case s.a.f56581r1:
                        i11 = R.string.vpn_server_port_conflict;
                        break;
                    case s.a.f56577q1:
                        i11 = R.string.vpn_server_subnet_conflict;
                        break;
                    case s.a.f56573p1:
                        i11 = R.string.voip_common_already_exists;
                        break;
                    default:
                        e3(i10);
                        return;
                }
                m3(i11);
            }
        }

        private final void e3(int i10) {
            int i11;
            switch (i10) {
                case s.a.G1:
                    i11 = R.string.vpn_server_wire_guard_tunnel_ip_conflict_dns;
                    break;
                case s.a.F1:
                    i11 = R.string.vpn_server_wire_guard_conflict_lan_ip;
                    break;
                case s.a.E1:
                    i11 = R.string.vpn_server_wire_guard_conflict_wan_ip;
                    break;
                case s.a.D1:
                    i11 = R.string.vpn_server_wire_guard_conflict_server_ip;
                    break;
                case s.a.C1:
                    i11 = R.string.vpn_server_wire_guard_conflict_client_ip;
                    break;
                case s.a.B1:
                    i11 = R.string.vpn_server_wire_guard_conflict_l2tp_vpn;
                    break;
                case s.a.A1:
                    i11 = R.string.vpn_server_wire_guard_conflict_pptp_vpn;
                    break;
                case s.a.f56610z1:
                    i11 = R.string.vpn_server_wire_guard_conflict_open_vpn;
                    break;
                case s.a.f56607y1:
                    i11 = R.string.vpn_server_wire_guard_conflict_wire_guard;
                    break;
                default:
                    i11 = R.string.common_save_failed;
                    break;
            }
            m3(i11);
        }

        private final void f3() {
            setTitle(R.string.advanced_vpn_server);
            ((i7) J1()).f82599h.setText(L2());
            ((i7) J1()).f82599h.setMovementMethod(d.H().I());
            ((i7) J1()).f82598g.setLoading(true);
            ((i7) J1()).f82598g.setBlankActionClickListener(new i(this));
            VPNServerAdapter vPNServerAdapter = new VPNServerAdapter(new ArrayList(), N2().O0(), N2().Q0(), N2().N0(), N2().q1());
            this.P = vPNServerAdapter;
            vPNServerAdapter.y(new b(this));
            ((i7) J1()).f82602k.setAdapter(this.P);
            ((i7) J1()).f82593b.f81672b.setGravity(17);
            TextView textView = ((i7) J1()).f82601j;
            f0.o(textView, "viewBinding.vpnServerTextTv");
            g.g(textView).t();
        }

        /* access modifiers changed from: private */
        public static final void g3(VPNServerActivity vPNServerActivity, View view) {
            if (f69832i1 == null) {
                f69832i1 = new sb.c();
            }
            if (!f69832i1.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/VPNServerActivity", "initView$lambda$1", new Object[]{view}))) {
                f0.p(vPNServerActivity, "this$0");
                vPNServerActivity.O2();
            }
        }

        /* access modifiers changed from: private */
        public final boolean h3() {
            k f10 = N2().I0().f();
            if ((f10 != null ? (DDNSSettingBean) f10.c() : null) == null) {
                return false;
            }
            Object c10 = f10.c();
            f0.n(c10, "null cannot be cast to non-null type com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean");
            DDNSInfoBean dDNSInfo = ((DDNSSettingBean) c10).getDDNSInfo();
            return dDNSInfo != null && dDNSInfo.isDdnsStatus();
        }

        private final void i3() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (N2().H1()) {
                if (N2().C1("wireguardvpn")) {
                    String string = getString(R.string.vpn_server_server_selected, new Object[]{getString(R.string.vpn_wire_guard_vpn)});
                    f0.o(string, "getString(R.string.vpn_s…ring.vpn_wire_guard_vpn))");
                    arrayList.add(string);
                    arrayList2.add(-1);
                } else {
                    String string2 = getString(R.string.vpn_wire_guard_vpn);
                    f0.o(string2, "getString(R.string.vpn_wire_guard_vpn)");
                    arrayList.add(string2);
                    arrayList2.add(3);
                }
            }
            if (N2().E1()) {
                if (N2().C1("openvpn")) {
                    String string3 = getString(R.string.vpn_server_server_selected, new Object[]{getString(R.string.vpn_server_open_vpn)});
                    f0.o(string3, "getString(R.string.vpn_s…ing.vpn_server_open_vpn))");
                    arrayList.add(string3);
                    arrayList2.add(-1);
                } else {
                    String string4 = getString(R.string.vpn_server_open_vpn);
                    f0.o(string4, "getString(R.string.vpn_server_open_vpn)");
                    arrayList.add(string4);
                    arrayList2.add(0);
                }
            }
            if (N2().F1()) {
                if (N2().C1("pptpvpn")) {
                    String string5 = getString(R.string.vpn_server_server_selected, new Object[]{getString(R.string.port_service_type_pptp)});
                    f0.o(string5, "getString(R.string.vpn_s….port_service_type_pptp))");
                    arrayList.add(string5);
                    arrayList2.add(-1);
                } else {
                    String string6 = getString(R.string.port_service_type_pptp);
                    f0.o(string6, "getString(R.string.port_service_type_pptp)");
                    arrayList.add(string6);
                    arrayList2.add(1);
                }
            }
            if (N2().D1()) {
                if (N2().C1("l2tpvpn")) {
                    String string7 = getString(R.string.vpn_server_server_selected, new Object[]{getString(R.string.vpn_server_l2tp_ipsec)});
                    f0.o(string7, "getString(R.string.vpn_s…g.vpn_server_l2tp_ipsec))");
                    arrayList.add(string7);
                    arrayList2.add(-1);
                } else {
                    String string8 = getString(R.string.vpn_server_l2tp_ipsec);
                    f0.o(string8, "getString(R.string.vpn_server_l2tp_ipsec)");
                    arrayList.add(string8);
                    arrayList2.add(2);
                }
            }
            j3(arrayList, arrayList2);
        }

        private final void j3(List<String> list, List<Integer> list2) {
            x2.b F0 = new x2.b(this).L(R.layout.layout_vpn_type_select);
            f0.o(F0, "MaterialAlertDialogBuild…t.layout_vpn_type_select)");
            f.o(F0, new c(list, list2, this));
        }

        /* access modifiers changed from: private */
        public final void k3() {
            x2.b bVar = new x2.b(this);
            bVar.J(R.string.vpn_server_wire_guard_peer_share_title);
            bVar.m(R.string.vpn_server_wire_guard_peer_share_message);
            bVar.B(R.string.common_ok, new p());
            bVar.O();
        }

        /* access modifiers changed from: private */
        public static final void l3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        private final void m3(int i10) {
            nk.b.D(getString(i10), ((i7) J1()).getRoot());
        }

        private final void n3() {
            x2.b bVar = new x2.b(this);
            bVar.m(R.string.vpn_wire_guard_fap_not_supported);
            bVar.B(R.string.common_ok, new q());
            bVar.O();
        }

        /* access modifiers changed from: private */
        public static final void o3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        private final void p3() {
            N2().I0().j(this, new r(new VPNServerActivity$subscribeToViewModel$1(this)));
            N2().Y0().j(this, new b(new VPNServerActivity$subscribeToViewModel$2(this)));
            N2().T0().j(this, new c(new VPNServerActivity$subscribeToViewModel$3(this)));
            N2().U0().j(this, new d(new VPNServerActivity$subscribeToViewModel$4(this)));
            N2().V0().j(this, new e(new VPNServerActivity$subscribeToViewModel$5(this)));
        }

        /* access modifiers changed from: private */
        public static final void q3(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public static final void r3(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public static final void s3(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public static final void t3(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public static final void u3(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public final void v3(VPNServerInfoBean vPNServerInfoBean) {
            MenuItem menuItem = this.Q;
            boolean z10 = true;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            int i10 = 0;
            ((i7) J1()).f82598g.setLoading(false);
            Collection serverList = vPNServerInfoBean.getServerList();
            if (serverList != null && !serverList.isEmpty()) {
                z10 = false;
            }
            if (z10) {
                ((i7) J1()).f82600i.setVisibility(8);
                ((i7) J1()).f82598g.setVisibility(0);
                ((i7) J1()).f82594c.getRoot().setVisibility(8);
                TextView b10 = ((i7) J1()).f82593b.getRoot();
                if (!N2().G1()) {
                    i10 = 8;
                }
                b10.setVisibility(i10);
                return;
            }
            ((i7) J1()).f82600i.setVisibility(0);
            ((i7) J1()).f82598g.setVisibility(8);
            TextView b11 = ((i7) J1()).f82594c.getRoot();
            if (!N2().G1()) {
                i10 = 8;
            }
            b11.setVisibility(i10);
            ((i7) J1()).f82593b.getRoot().setVisibility(8);
            ((i7) J1()).f82597f.setContentText(vPNServerInfoBean.getVpnServer());
            VPNServerAdapter vPNServerAdapter = this.P;
            if (vPNServerAdapter != null) {
                vPNServerAdapter.z(vPNServerInfoBean.getServerList());
            }
        }

        public static final /* synthetic */ i7 y2(VPNServerActivity vPNServerActivity) {
            return (i7) vPNServerActivity.J1();
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: K2 */
        public i7 t1(@Nullable Bundle bundle) {
            i7 c10 = i7.c(getLayoutInflater());
            f0.o(c10, "inflate(layoutInflater)");
            return c10;
        }

        /* access modifiers changed from: protected */
        public void e2(@Nullable Bundle bundle) {
            f3();
            p3();
            N2().H0();
            N2().W0();
        }

        public boolean onCreateOptionsMenu(@NotNull Menu menu) {
            f0.p(menu, "menu");
            getMenuInflater().inflate(R.menu.mp_menu_add, menu);
            MenuItem findItem = menu.findItem(R.id.common_add);
            this.Q = findItem;
            if (findItem != null) {
                findItem.setTitle((CharSequence) null);
                findItem.setVisible(N2().Y0().f() != null);
                p0.p(findItem, getString(R.string.vpn_server_add_vpn_server));
            }
            return super.onCreateOptionsMenu(menu);
        }

        public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
            f0.p(menuItem, "item");
            if (menuItem.getItemId() == R.id.common_add) {
                O2();
            }
            return super.onOptionsItemSelected(menuItem);
        }
    }
