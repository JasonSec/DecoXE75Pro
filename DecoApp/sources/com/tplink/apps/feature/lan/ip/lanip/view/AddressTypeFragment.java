package com.tplink.apps.feature.lan.ip.lanip.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.n;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/AddressTypeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/n;", "Lkotlin/d1;", "z1", "B1", "A1", "u1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x1", "l1", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "y1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class AddressTypeFragment extends Hilt_AddressTypeFragment<n> {

    /* renamed from: p  reason: collision with root package name */
    private static c f32033p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32034o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new AddressTypeFragment$special$$inlined$activityViewModels$default$1(this), new AddressTypeFragment$special$$inlined$activityViewModels$default$2((a) null, this), new AddressTypeFragment$special$$inlined$activityViewModels$default$3(this));

    private final void A1() {
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = y1().N().f();
        if (f0.g(f10 != null ? f10.l() : null, "radvd")) {
            ((n) N0()).f34935b.setEndIcon(c.f.mp_svg_hook);
            ((n) N0()).f34935b.setSelected(true);
        } else {
            ((n) N0()).f34935b.setEndIcon((Drawable) null);
            ((n) N0()).f34935b.setSelected(false);
        }
        com.tplink.apps.data.lan.ip.lanip.model.c f11 = y1().N().f();
        if (f0.g(f11 != null ? f11.l() : null, "dhcpv6")) {
            ((n) N0()).f34936c.setEndIcon(c.f.mp_svg_hook);
            ((n) N0()).f34936c.setSelected(true);
            return;
        }
        ((n) N0()).f34936c.setEndIcon((Drawable) null);
        ((n) N0()).f34936c.setSelected(false);
    }

    private final void B1() {
        ((n) N0()).f34935b.setTitleText(c.e.mp_wl_lanip_address_type_radvd);
        ((n) N0()).f34936c.setTitleText(c.e.mp_wl_lanip_internet_connection_ipv6_dns_stateful);
        ((n) N0()).f34937d.setVisibility(8);
        A1();
    }

    private final void u1() {
        ((n) N0()).f34935b.setOnClickListener(new a(this));
        ((n) N0()).f34936c.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void v1(AddressTypeFragment addressTypeFragment, View view) {
        if (f32033p == null) {
            f32033p = new sb.c();
        }
        if (!f32033p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/AddressTypeFragment", "addAddressTypeChangeListener$lambda$0", new Object[]{view}))) {
            f0.p(addressTypeFragment, "this$0");
            ((n) addressTypeFragment.N0()).f34935b.setEndIcon(c.f.mp_svg_hook);
            ((n) addressTypeFragment.N0()).f34935b.setSelected(true);
            ((n) addressTypeFragment.N0()).f34936c.setEndIcon((Drawable) null);
            ((n) addressTypeFragment.N0()).f34936c.setSelected(false);
            addressTypeFragment.y1().t0("radvd");
        }
    }

    /* access modifiers changed from: private */
    public static final void w1(AddressTypeFragment addressTypeFragment, View view) {
        if (f32033p == null) {
            f32033p = new sb.c();
        }
        if (!f32033p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/AddressTypeFragment", "addAddressTypeChangeListener$lambda$1", new Object[]{view}))) {
            f0.p(addressTypeFragment, "this$0");
            ((n) addressTypeFragment.N0()).f34935b.setEndIcon((Drawable) null);
            ((n) addressTypeFragment.N0()).f34935b.setSelected(false);
            ((n) addressTypeFragment.N0()).f34936c.setEndIcon(c.f.mp_svg_hook);
            ((n) addressTypeFragment.N0()).f34936c.setSelected(true);
            addressTypeFragment.y1().t0("dhcpv6");
        }
    }

    private final void z1() {
        ((MaterialToolbar) requireActivity().findViewById(c.b.toolbar)).setTitle((CharSequence) getString(c.e.mp_wl_lanip_address_type));
        B1();
        u1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        z1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final LanIpViewModel y1() {
        return (LanIpViewModel) this.f32034o.getValue();
    }
}
