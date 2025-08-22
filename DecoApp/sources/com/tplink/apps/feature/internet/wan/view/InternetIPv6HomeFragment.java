package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanProfileActivity;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv6HomeViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import o7.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0014R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6HomeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/d;", "Lkotlin/d1;", "D1", "Lcom/tplink/apps/data/internet/wan/model/c;", "iPv6Detail", "L1", "M1", "", "isReadOnly", "N1", "success", "C1", "isOwner", "K1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "g1", "f1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv6HomeViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv6HomeViewModel;", "mViewModel", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetIPv6HomeFragment extends Hilt_InternetIPv6HomeFragment<d> {

    /* renamed from: p  reason: collision with root package name */
    private static c f31461p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31462o;

    public InternetIPv6HomeFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new InternetIPv6HomeFragment$special$$inlined$viewModels$default$2(new InternetIPv6HomeFragment$special$$inlined$viewModels$default$1(this)));
        this.f31462o = FragmentViewModelLazyKt.h(this, n0.d(InternetIPv6HomeViewModel.class), new InternetIPv6HomeFragment$special$$inlined$viewModels$default$3(c10), new InternetIPv6HomeFragment$special$$inlined$viewModels$default$4((a) null, c10), new InternetIPv6HomeFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final InternetIPv6HomeViewModel B1() {
        return (InternetIPv6HomeViewModel) this.f31462o.getValue();
    }

    /* access modifiers changed from: private */
    public final void C1(boolean z10) {
        ((d) N0()).f33876j.getActionSwitch().setStateLoading(false);
        if (!z10) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            NestedScrollView b10 = ((d) N0()).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            companion.b(b10, string, InternetIPv6HomeFragment$handleIPv6StatusEvent$1.f31463a);
        }
    }

    private final void D1() {
        int i10;
        TextView textView;
        ((d) N0()).f33876j.setActionCheckedChangeListener(new s0(this));
        ((d) N0()).f33878l.setOnClickListener(new t0(this));
        ((d) N0()).f33889w.setVisibility(B1().i() ? 0 : 8);
        if (B1().n() || B1().o()) {
            textView = ((d) N0()).f33892z;
            i10 = c.d.mp_wl_internet_backup_title;
        } else if (B1().l()) {
            textView = ((d) N0()).f33892z;
            i10 = c.d.mp_wl_internet_backup_hybrid_backup_title;
        } else {
            if (B1().j()) {
                textView = ((d) N0()).f33892z;
                i10 = c.d.mp_wl_working_mode_backup_5g;
            }
            ((d) N0()).f33889w.setOnClickListener(new u0(this));
            ((d) N0()).B.setOnClickListener(new v0(this));
        }
        textView.setText(i10);
        ((d) N0()).f33889w.setOnClickListener(new u0(this));
        ((d) N0()).B.setOnClickListener(new v0(this));
    }

    /* access modifiers changed from: private */
    public static final void E1(InternetIPv6HomeFragment internetIPv6HomeFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(internetIPv6HomeFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            internetIPv6HomeFragment.B1().z(z10);
            ((d) internetIPv6HomeFragment.N0()).C.setVisibility(z10 ? 0 : 8);
            ((d) internetIPv6HomeFragment.N0()).f33876j.getActionSwitch().setStateLoading(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(InternetIPv6HomeFragment internetIPv6HomeFragment, View view) {
        if (f31461p == null) {
            f31461p = new sb.c();
        }
        if (!f31461p.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6HomeFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(internetIPv6HomeFragment, "this$0");
            BaseMvvmFragment.W0(internetIPv6HomeFragment, "tplink://modular.platform/feature/more/firewall_rules", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(InternetIPv6HomeFragment internetIPv6HomeFragment, View view) {
        String str;
        if (f31461p == null) {
            f31461p = new sb.c();
        }
        if (!f31461p.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6HomeFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(internetIPv6HomeFragment, "this$0");
            if (internetIPv6HomeFragment.B1().o()) {
                str = "tplink://modular.platform/feature/more/internet_backup_mode";
            } else if (internetIPv6HomeFragment.B1().n()) {
                str = "tplink://modular.platform/feature/more/internet_backup";
            } else if (internetIPv6HomeFragment.B1().l()) {
                str = "tplink://modular.platform/feature/more/hybrid_mesh";
            } else if (internetIPv6HomeFragment.B1().j()) {
                str = "tplink://modular.platform/feature/more/backup";
            } else {
                return;
            }
            BaseMvvmFragment.W0(internetIPv6HomeFragment, str, (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(InternetIPv6HomeFragment internetIPv6HomeFragment, View view) {
        if (f31461p == null) {
            f31461p = new sb.c();
        }
        if (!f31461p.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6HomeFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(internetIPv6HomeFragment, "this$0");
            internetIPv6HomeFragment.O0(InternetMultiWanProfileActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void K1(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            textView = ((d) N0()).f33874h;
            i10 = c.d.mp_wl_internet_connection_disable_hint;
        } else {
            textView = ((d) N0()).f33874h;
            i10 = c.d.mp_wl_internet_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    public final void L1(com.tplink.apps.data.internet.wan.model.c cVar) {
        Boolean n10;
        Boolean m10;
        int i10 = 8;
        boolean z10 = false;
        if (cVar != null) {
            TPSingleLineItemView tPSingleLineItemView = ((d) N0()).f33876j;
            Boolean j10 = cVar.j();
            tPSingleLineItemView.setActionChecked(j10 != null ? j10.booleanValue() : false);
            ((d) N0()).C.setVisibility(f0.g(cVar.j(), Boolean.TRUE) ? 0 : 8);
            ((d) N0()).f33876j.getActionSwitch().setStateLoading(false);
            if (cVar.l() != null) {
                M1(cVar);
            }
            if (cVar.k() != null) {
                TPTwoLineItemView tPTwoLineItemView = ((d) N0()).f33882p;
                IPv6Lan k10 = cVar.k();
                f0.m(k10);
                tPTwoLineItemView.setContentText(k10.getIp());
                TPTwoLineItemView tPTwoLineItemView2 = ((d) N0()).f33880n;
                IPv6Lan k11 = cVar.k();
                f0.m(k11);
                tPTwoLineItemView2.setContentText(k11.getPrefix());
            }
        }
        TPConstraintCardView tPConstraintCardView = ((d) N0()).f33877k;
        if (B1().k()) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        N1((cVar == null || (m10 = cVar.m()) == null) ? true : m10.booleanValue());
        if (!(cVar == null || (n10 = cVar.n()) == null)) {
            z10 = n10.booleanValue();
        }
        K1(z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x013f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M1(com.tplink.apps.data.internet.wan.model.c r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33868b
            com.tplink.apps.data.internet.wan.model.IPv6Wan r1 = r6.l()
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.String r1 = r1.getWanConnectType()
            goto L_0x0015
        L_0x0014:
            r1 = r2
        L_0x0015:
            int r1 = r7.a.d(r1)
            r0.setContentText((int) r1)
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.l()
            if (r0 == 0) goto L_0x0027
            java.lang.String r0 = r0.getWanConnectType()
            goto L_0x0028
        L_0x0027:
            r0 = r2
        L_0x0028:
            java.lang.String r1 = "bridge"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r1 = 0
            r3 = 8
            if (r0 == 0) goto L_0x0055
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33881o
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33879m
            r0.setVisibility(r3)
        L_0x0049:
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33870d
            r0.setVisibility(r3)
            goto L_0x0097
        L_0x0055:
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33881o
            r0.setVisibility(r1)
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.l()
            if (r0 == 0) goto L_0x006b
            java.lang.String r0 = r0.getWanConnectType()
            goto L_0x006c
        L_0x006b:
            r0 = r2
        L_0x006c:
            java.lang.String r4 = "6to4"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x008b
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33879m
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33870d
            r0.setVisibility(r1)
            goto L_0x0097
        L_0x008b:
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33879m
            r0.setVisibility(r1)
            goto L_0x0049
        L_0x0097:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv6HomeViewModel r0 = r5.B1()
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x00c1
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.l()
            if (r0 == 0) goto L_0x00ac
            java.lang.String r0 = r0.getAddressType()
            goto L_0x00ad
        L_0x00ac:
            r0 = r2
        L_0x00ad:
            java.lang.String r4 = "non_address"
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00c1
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33885s
            r0.setVisibility(r3)
            goto L_0x00cc
        L_0x00c1:
            t1.c r0 = r5.N0()
            o7.d r0 = (o7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33885s
            r0.setVisibility(r1)
        L_0x00cc:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r6 = r6.l()
            if (r6 == 0) goto L_0x00d6
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
        L_0x00d6:
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33885s
            if (r2 == 0) goto L_0x013f
            java.lang.String r0 = r2.getIp()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33884r
            java.lang.String r0 = r2.getPrimaryDNS()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33886t
            java.lang.String r0 = r2.getSecondaryDNS()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33871e
            java.lang.String r0 = r2.getIp()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33872f
            java.lang.String r0 = r2.getMask()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33869c
            java.lang.String r0 = r2.getGateway()
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33873g
            java.lang.String r0 = r2.getTunnelAddress()
            goto L_0x0183
        L_0x013f:
            java.lang.String r0 = ""
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33884r
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33886t
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33871e
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33872f
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33869c
            r6.setContentText((java.lang.String) r0)
            t1.c r6 = r5.N0()
            o7.d r6 = (o7.d) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f33873g
        L_0x0183:
            r6.setContentText((java.lang.String) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6HomeFragment.M1(com.tplink.apps.data.internet.wan.model.c):void");
    }

    private final void N1(boolean z10) {
        if (!z10) {
            ((d) N0()).f33874h.setVisibility(8);
            ((d) N0()).f33876j.getActionSwitch().setEnabled(true);
            ((d) N0()).f33883q.setEnabled(true);
            TPConstraintCardView tPConstraintCardView = ((d) N0()).A;
            f0.o(tPConstraintCardView, "viewBinding.internetSettingCv");
            tPConstraintCardView.setVisibility(0);
            return;
        }
        ((d) N0()).f33874h.setVisibility(0);
        ((d) N0()).f33876j.getActionSwitch().setEnabled(false);
        ((d) N0()).f33883q.setEnabled(false);
        TPConstraintCardView tPConstraintCardView2 = ((d) N0()).A;
        f0.o(tPConstraintCardView2, "viewBinding.internetSettingCv");
        tPConstraintCardView2.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public d q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        d d10 = d.d(getLayoutInflater(), viewGroup, false);
        f0.o(d10, "inflate(layoutInflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        B1().F();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        B1().E();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        D1();
        B1().h().j(getViewLifecycleOwner(), new q0(new InternetIPv6HomeFragment$subscribeViewModel$1(this)));
        B1().y().j(getViewLifecycleOwner(), new r0(new InternetIPv6HomeFragment$subscribeViewModel$2(this)));
    }
}
