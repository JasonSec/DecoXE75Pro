package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.apps.feature.ip.c;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import s7.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/c;", "Lkotlin/d1;", "u1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t1", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "l1", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment$b;", "saveModeListener", "w1", "", "o", "Ljava/lang/String;", "selectMode", "Lcom/tplink/apps/feature/lan/ip/dhcp/adapter/b;", "p", "Lcom/tplink/apps/feature/lan/ip/dhcp/adapter/b;", "adapter", "q", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment$b;", "saveListener", "<init>", "()V", "r", "a", "b", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class DHCPModeFragment extends Hilt_DHCPModeFragment<c> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f31940r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f31941s = "dhcp_server";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f31942t = "dhcp_relay";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f31943u = "dhcp_mode";

    /* renamed from: v  reason: collision with root package name */
    private static sb.c f31944v;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f31945o = f31941s;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private com.tplink.apps.feature.lan.ip.dhcp.adapter.b f31946p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private b f31947q;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment;", "a", "", "DHCP_MODE", "Ljava/lang/String;", "DHCP_RELAY_MODE", "DHCP_SERVER_MODE", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final DHCPModeFragment a(@NotNull Bundle bundle) {
            f0.p(bundle, "bundle");
            DHCPModeFragment dHCPModeFragment = new DHCPModeFragment();
            dHCPModeFragment.setArguments(bundle);
            return dHCPModeFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment$b;", "", "", "mode", "Lkotlin/d1;", "J", "ip_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void J(@NotNull String str);
    }

    private final void u1() {
        ((c) N0()).f34818d.f22378b.setTitle(getString(c.e.mp_wl_dhcp_dhcp_mode));
        j1(((s7.c) N0()).f34818d.f22378b);
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        this.f31945o = String.valueOf(arguments != null ? arguments.getString(f31943u, f31941s) : null);
        ArrayList s10 = CollectionsKt__CollectionsKt.s(f31941s, f31942t);
        String str = this.f31945o;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        com.tplink.apps.feature.lan.ip.dhcp.adapter.b bVar = new com.tplink.apps.feature.lan.ip.dhcp.adapter.b(s10, str, requireContext);
        this.f31946p = bVar;
        bVar.l(new a(this));
        ((s7.c) N0()).f34817c.setAdapter(this.f31946p);
    }

    /* access modifiers changed from: private */
    public static final void v1(DHCPModeFragment dHCPModeFragment, View view) {
        String f10;
        b bVar;
        if (f31944v == null) {
            f31944v = new sb.c();
        }
        if (!f31944v.b(d.b("com/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dHCPModeFragment, "this$0");
            com.tplink.apps.feature.lan.ip.dhcp.adapter.b bVar2 = dHCPModeFragment.f31946p;
            if (!(bVar2 == null || (f10 = bVar2.f()) == null || (bVar = dHCPModeFragment.f31947q) == null)) {
                bVar.J(f10);
            }
            dHCPModeFragment.z0();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        u1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        String f10;
        b bVar;
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != b.h.home) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.apps.feature.lan.ip.dhcp.adapter.b bVar2 = this.f31946p;
        if (bVar2 == null || (f10 = bVar2.f()) == null || (bVar = this.f31947q) == null) {
            return true;
        }
        bVar.J(f10);
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t1 */
    public s7.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s7.c c10 = s7.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public final void w1(@NotNull b bVar) {
        f0.p(bVar, "saveModeListener");
        this.f31947q = bVar;
    }
}
