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

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/ULAPrefixTypeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/n;", "Lkotlin/d1;", "z1", "B1", "A1", "u1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x1", "l1", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "y1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class ULAPrefixTypeFragment extends Hilt_ULAPrefixTypeFragment<n> {

    /* renamed from: p  reason: collision with root package name */
    private static c f32185p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32186o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new ULAPrefixTypeFragment$special$$inlined$activityViewModels$default$1(this), new ULAPrefixTypeFragment$special$$inlined$activityViewModels$default$2((a) null, this), new ULAPrefixTypeFragment$special$$inlined$activityViewModels$default$3(this));

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (kotlin.jvm.internal.f0.g((r0 == null || (r0 = r0.o()) == null) ? null : r0.p(), "auto") != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0060, code lost:
        if (kotlin.jvm.internal.f0.g((r0 == null || (r0 = r0.r()) == null || (r0 = r0.j()) == null) ? null : r0.k(), "auto") != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0091, code lost:
        ((s7.n) N0()).f34935b.setEndIcon((android.graphics.drawable.Drawable) null);
        ((s7.n) N0()).f34935b.setSelected(false);
        ((s7.n) N0()).f34936c.setEndIcon(com.tplink.apps.design.c.f.mp_svg_hook);
        ((s7.n) N0()).f34936c.setSelected(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void A1() {
        /*
            r5 = this;
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.y1()
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            java.lang.String r2 = "auto"
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x003c
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.y1()
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0034
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0034
            java.lang.String r0 = r0.p()
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0091
            goto L_0x0062
        L_0x003c:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r5.y1()
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.N()
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x005b
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x005b
            com.tplink.apps.data.lan.ip.lanip.model.k r0 = r0.j()
            if (r0 == 0) goto L_0x005b
            java.lang.String r0 = r0.k()
            goto L_0x005c
        L_0x005b:
            r0 = r1
        L_0x005c:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0091
        L_0x0062:
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34935b
            int r2 = com.tplink.apps.design.c.f.mp_svg_hook
            r0.setEndIcon((int) r2)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34935b
            r0.setSelected(r3)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34936c
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34936c
            r0.setSelected(r4)
            goto L_0x00bf
        L_0x0091:
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34935b
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34935b
            r0.setSelected(r4)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34936c
            int r1 = com.tplink.apps.design.c.f.mp_svg_hook
            r0.setEndIcon((int) r1)
            t1.c r0 = r5.N0()
            s7.n r0 = (s7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34936c
            r0.setSelected(r3)
        L_0x00bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.ULAPrefixTypeFragment.A1():void");
    }

    private final void B1() {
        ((n) N0()).f34935b.setTitleText(c.e.mp_wl_lanip_auto_generated);
        ((n) N0()).f34936c.setTitleText(c.k.common_static);
        ((n) N0()).f34937d.setVisibility(8);
        A1();
    }

    private final void u1() {
        ((n) N0()).f34935b.setOnClickListener(new w1(this));
        ((n) N0()).f34936c.setOnClickListener(new x1(this));
    }

    /* access modifiers changed from: private */
    public static final void v1(ULAPrefixTypeFragment uLAPrefixTypeFragment, View view) {
        if (f32185p == null) {
            f32185p = new sb.c();
        }
        if (!f32185p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/ULAPrefixTypeFragment", "addUlaPrefixTypeChangeListener$lambda$0", new Object[]{view}))) {
            f0.p(uLAPrefixTypeFragment, "this$0");
            ((n) uLAPrefixTypeFragment.N0()).f34935b.setEndIcon(c.f.mp_svg_hook);
            ((n) uLAPrefixTypeFragment.N0()).f34935b.setSelected(true);
            ((n) uLAPrefixTypeFragment.N0()).f34936c.setEndIcon((Drawable) null);
            ((n) uLAPrefixTypeFragment.N0()).f34936c.setSelected(false);
            uLAPrefixTypeFragment.y1().K0("auto");
        }
    }

    /* access modifiers changed from: private */
    public static final void w1(ULAPrefixTypeFragment uLAPrefixTypeFragment, View view) {
        if (f32185p == null) {
            f32185p = new sb.c();
        }
        if (!f32185p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/ULAPrefixTypeFragment", "addUlaPrefixTypeChangeListener$lambda$1", new Object[]{view}))) {
            f0.p(uLAPrefixTypeFragment, "this$0");
            ((n) uLAPrefixTypeFragment.N0()).f34935b.setEndIcon((Drawable) null);
            ((n) uLAPrefixTypeFragment.N0()).f34935b.setSelected(false);
            ((n) uLAPrefixTypeFragment.N0()).f34936c.setEndIcon(c.f.mp_svg_hook);
            ((n) uLAPrefixTypeFragment.N0()).f34936c.setSelected(true);
            uLAPrefixTypeFragment.y1().K0("static");
        }
    }

    private final void z1() {
        ((MaterialToolbar) requireActivity().findViewById(c.b.toolbar)).setTitle((CharSequence) getString(c.e.mp_wl_lanip_ula_prefix_type));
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
        return (LanIpViewModel) this.f32186o.getValue();
    }
}
