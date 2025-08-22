package com.tplink.apps.feature.lan.ip.lanip.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.data.lan.ip.lanip.model.j;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.design.list.TPSingleLineItemView;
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

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/SitePrefixTypeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/n;", "Lkotlin/d1;", "B1", "D1", "C1", "v1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "l1", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "A1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class SitePrefixTypeFragment extends Hilt_SitePrefixTypeFragment<n> {

    /* renamed from: p  reason: collision with root package name */
    private static c f32170p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32171o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new SitePrefixTypeFragment$special$$inlined$activityViewModels$default$1(this), new SitePrefixTypeFragment$special$$inlined$activityViewModels$default$2((a) null, this), new SitePrefixTypeFragment$special$$inlined$activityViewModels$default$3(this));

    private final void B1() {
        ((MaterialToolbar) requireActivity().findViewById(c.b.toolbar)).setTitle((CharSequence) getString(c.e.mp_wl_lanip_site_prefix_type));
        D1();
        v1();
    }

    private final void C1() {
        TPSingleLineItemView tPSingleLineItemView;
        TPSingleLineItemView tPSingleLineItemView2;
        j r10;
        com.tplink.apps.data.lan.ip.lanip.model.c f10 = A1().N().f();
        if ((f10 != null ? f10.t() : null) != null) {
            ((n) N0()).f34937d.setVisibility(8);
            ((n) N0()).f34936c.K(false);
            com.tplink.apps.data.lan.ip.lanip.model.c f11 = A1().N().f();
            if (f0.g(f11 != null ? f11.t() : null, "delegated")) {
                ((n) N0()).f34935b.setEndIcon(c.f.mp_svg_hook);
                ((n) N0()).f34935b.setSelected(true);
                ((n) N0()).f34936c.setEndIcon((Drawable) null);
                tPSingleLineItemView = ((n) N0()).f34936c;
                tPSingleLineItemView.setSelected(false);
                return;
            }
            ((n) N0()).f34935b.setEndIcon((Drawable) null);
            ((n) N0()).f34935b.setSelected(false);
            ((n) N0()).f34936c.setEndIcon(c.f.mp_svg_hook);
            tPSingleLineItemView2 = ((n) N0()).f34936c;
        } else {
            ((n) N0()).f34937d.setVisibility(0);
            ((n) N0()).f34936c.K(true);
            com.tplink.apps.data.lan.ip.lanip.model.c f12 = A1().N().f();
            String i10 = (f12 == null || (r10 = f12.r()) == null) ? null : r10.i();
            if (f0.g(i10, "delegated")) {
                ((n) N0()).f34935b.setEndIcon(c.f.mp_svg_hook);
                ((n) N0()).f34935b.setSelected(true);
                ((n) N0()).f34936c.setEndIcon((Drawable) null);
                ((n) N0()).f34936c.setSelected(false);
            } else if (f0.g(i10, "static")) {
                ((n) N0()).f34935b.setEndIcon((Drawable) null);
                ((n) N0()).f34935b.setSelected(false);
                ((n) N0()).f34936c.setEndIcon(c.f.mp_svg_hook);
                ((n) N0()).f34936c.setSelected(true);
            } else {
                ((n) N0()).f34935b.setEndIcon((Drawable) null);
                ((n) N0()).f34935b.setSelected(false);
                ((n) N0()).f34936c.setEndIcon((Drawable) null);
                ((n) N0()).f34936c.setSelected(false);
                ((n) N0()).f34937d.setEndIcon(c.f.mp_svg_hook);
                tPSingleLineItemView2 = ((n) N0()).f34937d;
            }
            ((n) N0()).f34937d.setEndIcon((Drawable) null);
            tPSingleLineItemView = ((n) N0()).f34937d;
            tPSingleLineItemView.setSelected(false);
            return;
        }
        tPSingleLineItemView2.setSelected(true);
    }

    private final void D1() {
        ((n) N0()).f34935b.setTitleText(c.e.mp_wl_lanip_delegated);
        ((n) N0()).f34936c.setTitleText(c.k.common_static);
        C1();
    }

    private final void v1() {
        ((n) N0()).f34935b.setOnClickListener(new l1(this));
        ((n) N0()).f34936c.setOnClickListener(new m1(this));
        ((n) N0()).f34937d.setOnClickListener(new n1(this));
    }

    /* access modifiers changed from: private */
    public static final void w1(SitePrefixTypeFragment sitePrefixTypeFragment, View view) {
        if (f32170p == null) {
            f32170p = new sb.c();
        }
        if (!f32170p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SitePrefixTypeFragment", "addSitePrefixTypeChangeListener$lambda$0", new Object[]{view}))) {
            f0.p(sitePrefixTypeFragment, "this$0");
            sitePrefixTypeFragment.A1().F0("delegated");
            sitePrefixTypeFragment.C1();
        }
    }

    /* access modifiers changed from: private */
    public static final void x1(SitePrefixTypeFragment sitePrefixTypeFragment, View view) {
        if (f32170p == null) {
            f32170p = new sb.c();
        }
        if (!f32170p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SitePrefixTypeFragment", "addSitePrefixTypeChangeListener$lambda$1", new Object[]{view}))) {
            f0.p(sitePrefixTypeFragment, "this$0");
            sitePrefixTypeFragment.A1().F0("static");
            sitePrefixTypeFragment.C1();
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(SitePrefixTypeFragment sitePrefixTypeFragment, View view) {
        if (f32170p == null) {
            f32170p = new sb.c();
        }
        if (!f32170p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SitePrefixTypeFragment", "addSitePrefixTypeChangeListener$lambda$2", new Object[]{view}))) {
            f0.p(sitePrefixTypeFragment, "this$0");
            sitePrefixTypeFragment.A1().F0("ula");
            sitePrefixTypeFragment.C1();
        }
    }

    @NotNull
    public final LanIpViewModel A1() {
        return (LanIpViewModel) this.f32171o.getValue();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        B1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
