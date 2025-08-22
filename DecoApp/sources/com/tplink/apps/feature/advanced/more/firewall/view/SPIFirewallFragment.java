package com.tplink.apps.feature.advanced.more.firewall.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.firewall.viewmodel.FirewallViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import k7.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/firewall/view/SPIFirewallFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/h;", "Lkotlin/d1;", "E1", "K1", "Lh4/a;", "info", "N1", "", "enable", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "l1", "Lcom/tplink/apps/feature/advanced/more/firewall/viewmodel/FirewallViewModel;", "o", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/advanced/more/firewall/viewmodel/FirewallViewModel;", "viewModel", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class SPIFirewallFragment extends Hilt_SPIFirewallFragment<h> {

    /* renamed from: p  reason: collision with root package name */
    private static c f29987p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f29988o;

    public SPIFirewallFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new SPIFirewallFragment$special$$inlined$viewModels$default$2(new SPIFirewallFragment$special$$inlined$viewModels$default$1(this)));
        this.f29988o = FragmentViewModelLazyKt.h(this, n0.d(FirewallViewModel.class), new SPIFirewallFragment$special$$inlined$viewModels$default$3(c10), new SPIFirewallFragment$special$$inlined$viewModels$default$4((a) null, c10), new SPIFirewallFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final FirewallViewModel D1() {
        return (FirewallViewModel) this.f29988o.getValue();
    }

    private final void E1() {
        View.OnClickListener onClickListener;
        TPSingleLineItemView tPSingleLineItemView;
        ((h) N0()).f33717g.f22378b.setTitle(getString(c.g.mp_ad_firewall_spi_firewall));
        ((h) N0()).f33717g.f22378b.setNavigationIcon(F0(c.f.mp_svg_nav_arrow_start));
        j1(((h) N0()).f33717g.f22378b);
        if (D1().j().f()) {
            ((h) N0()).f33715e.setStartIcon(c.b.mp_ad_shape_green_dot);
            ((h) N0()).f33715e.setTitleText(c.g.mp_ad_firewall_activated);
            ((h) N0()).f33716f.setTitleText(c.g.mp_ad_firewall_disable_protection);
            tPSingleLineItemView = ((h) N0()).f33716f;
            onClickListener = new r(this);
        } else {
            ((h) N0()).f33715e.setStartIcon(c.b.mp_ad_shape_red_point);
            ((h) N0()).f33715e.setTitleText(c.g.mp_ad_firewall_deactivated);
            ((h) N0()).f33716f.setTitleText(c.g.mp_ad_firewall_enable_protection);
            tPSingleLineItemView = ((h) N0()).f33716f;
            onClickListener = new s(this);
        }
        tPSingleLineItemView.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public static final void F1(SPIFirewallFragment sPIFirewallFragment, View view) {
        if (f29987p == null) {
            f29987p = new sb.c();
        }
        if (!f29987p.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/SPIFirewallFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(sPIFirewallFragment, "this$0");
            new b(sPIFirewallFragment.requireContext()).s(sPIFirewallFragment.getString(c.g.mp_ad_discard), new m()).C(sPIFirewallFragment.getString(c.g.mp_ad_keep_editing), new n(sPIFirewallFragment)).n(sPIFirewallFragment.getString(c.g.mp_ad_discard_changes)).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.f46261a.d();
    }

    /* access modifiers changed from: private */
    public static final void H1(SPIFirewallFragment sPIFirewallFragment, DialogInterface dialogInterface, int i10) {
        f0.p(sPIFirewallFragment, "this$0");
        sPIFirewallFragment.J1(false);
    }

    /* access modifiers changed from: private */
    public static final void I1(SPIFirewallFragment sPIFirewallFragment, View view) {
        if (f29987p == null) {
            f29987p = new sb.c();
        }
        if (!f29987p.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/SPIFirewallFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(sPIFirewallFragment, "this$0");
            sPIFirewallFragment.J1(false);
        }
    }

    private final void J1(boolean z10) {
        D1().j().i(z10);
        D1().o(D1().j());
    }

    private final void K1() {
        D1().n().j(getViewLifecycleOwner(), new p(new SPIFirewallFragment$subscribeToViewModel$1(this)));
        D1().k().j(getViewLifecycleOwner(), new q(new SPIFirewallFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void N1(h4.a aVar) {
        TPSingleLineItemView tPSingleLineItemView;
        View.OnClickListener onClickListener;
        D1().j().i(aVar.f());
        D1().j().j(aVar.g());
        D1().j().k(aVar.h());
        if (D1().j().f()) {
            ((h) N0()).f33715e.setStartIcon(c.b.mp_ad_shape_green_dot);
            ((h) N0()).f33715e.setTitleText(c.g.mp_ad_firewall_activated);
            ((h) N0()).f33716f.setTitleText(c.g.mp_ad_firewall_disable_protection);
            ((h) N0()).f33716f.getTitle().setTextColor(ContextCompat.getColor(requireContext(), B0(b.c.colorError)));
            tPSingleLineItemView = ((h) N0()).f33716f;
            onClickListener = new k(this);
        } else {
            ((h) N0()).f33715e.setStartIcon(c.b.mp_ad_shape_red_point);
            ((h) N0()).f33715e.setTitleText(c.g.mp_ad_firewall_deactivated);
            ((h) N0()).f33716f.setTitleText(c.g.mp_ad_firewall_enable_protection);
            ((h) N0()).f33716f.getTitle().setTextColor(ContextCompat.getColor(requireContext(), B0(b.c.colorOnSuccessContainer)));
            tPSingleLineItemView = ((h) N0()).f33716f;
            onClickListener = new l(this);
        }
        tPSingleLineItemView.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public static final void O1(SPIFirewallFragment sPIFirewallFragment, View view) {
        if (f29987p == null) {
            f29987p = new sb.c();
        }
        if (!f29987p.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/SPIFirewallFragment", "updateFirewallSettingInfo$lambda$7", new Object[]{view}))) {
            f0.p(sPIFirewallFragment, "this$0");
            new x2.b(sPIFirewallFragment.requireContext()).s(sPIFirewallFragment.getString(c.k.common_cancel), (DialogInterface.OnClickListener) null).C(sPIFirewallFragment.getString(c.g.mp_ad_firewall_disable), new o(sPIFirewallFragment)).n(sPIFirewallFragment.getString(c.g.mp_ad_disable_firewall_protection)).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void P1(SPIFirewallFragment sPIFirewallFragment, DialogInterface dialogInterface, int i10) {
        f0.p(sPIFirewallFragment, "this$0");
        sPIFirewallFragment.J1(false);
    }

    /* access modifiers changed from: private */
    public static final void Q1(SPIFirewallFragment sPIFirewallFragment, View view) {
        if (f29987p == null) {
            f29987p = new sb.c();
        }
        if (!f29987p.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/SPIFirewallFragment", "updateFirewallSettingInfo$lambda$8", new Object[]{view}))) {
            f0.p(sPIFirewallFragment, "this$0");
            sPIFirewallFragment.J1(true);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C1 */
    public h q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        return h.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        E1();
        K1();
    }
}
