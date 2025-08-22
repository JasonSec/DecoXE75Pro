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
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanProfileActivity;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetIPv4HomeViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.extentions.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import o7.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH\u0002J$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0014J\b\u0010\u001a\u001a\u00020\u0003H\u0014R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4HomeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/c;", "Lkotlin/d1;", "D1", "Lcom/tplink/apps/data/internet/wan/model/b;", "iPv4Detail", "J1", "K1", "", "isSuccess", "C1", "(Ljava/lang/Boolean;)V", "isReadOnly", "L1", "isOwner", "I1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "g1", "f1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv4HomeViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv4HomeViewModel;", "mViewModel", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetIPv4HomeFragment extends Hilt_InternetIPv4HomeFragment<c> {

    /* renamed from: p  reason: collision with root package name */
    private static sb.c f31418p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31419o;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4HomeFragment$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4HomeFragment f31420a;

        a(InternetIPv4HomeFragment internetIPv4HomeFragment) {
            this.f31420a = internetIPv4HomeFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f31420a.B1().z(z10);
                InternetIPv4HomeFragment.x1(this.f31420a).f33851h.getActionSwitch().setStateLoading(true);
            }
        }
    }

    public InternetIPv4HomeFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new InternetIPv4HomeFragment$special$$inlined$viewModels$default$2(new InternetIPv4HomeFragment$special$$inlined$viewModels$default$1(this)));
        this.f31419o = FragmentViewModelLazyKt.h(this, n0.d(InternetIPv4HomeViewModel.class), new InternetIPv4HomeFragment$special$$inlined$viewModels$default$3(c10), new InternetIPv4HomeFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new InternetIPv4HomeFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    /* access modifiers changed from: private */
    public final InternetIPv4HomeViewModel B1() {
        return (InternetIPv4HomeViewModel) this.f31419o.getValue();
    }

    /* access modifiers changed from: private */
    public final void C1(Boolean bool) {
        if (bool != null) {
            ((c) N0()).f33851h.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                NestedScrollView b10 = ((c) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, InternetIPv4HomeFragment$handleIpv4StatusEvent$1.f31421a);
            }
        }
    }

    private final void D1() {
        int i10;
        TextView textView;
        ((o7.c) N0()).f33851h.setActionCheckedChangeListener(new a(this));
        int i11 = 0;
        ((o7.c) N0()).f33853j.setEnabled(false);
        TPConstraintCardView tPConstraintCardView = ((o7.c) N0()).f33861r;
        if (!B1().i()) {
            i11 = 8;
        }
        tPConstraintCardView.setVisibility(i11);
        if (B1().n() || B1().o()) {
            textView = ((o7.c) N0()).f33864u;
            i10 = c.d.mp_wl_internet_backup_title;
        } else if (B1().l()) {
            textView = ((o7.c) N0()).f33864u;
            i10 = c.d.mp_wl_internet_backup_hybrid_backup_title;
        } else {
            if (B1().j()) {
                textView = ((o7.c) N0()).f33864u;
                i10 = c.d.mp_wl_working_mode_backup_5g;
            }
            ((o7.c) N0()).f33861r.setOnClickListener(new v(this));
            ((o7.c) N0()).f33866w.setOnClickListener(new w(this));
        }
        textView.setText(i10);
        ((o7.c) N0()).f33861r.setOnClickListener(new v(this));
        ((o7.c) N0()).f33866w.setOnClickListener(new w(this));
    }

    /* access modifiers changed from: private */
    public static final void E1(InternetIPv4HomeFragment internetIPv4HomeFragment, View view) {
        String str;
        if (f31418p == null) {
            f31418p = new sb.c();
        }
        if (!f31418p.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4HomeFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetIPv4HomeFragment, "this$0");
            if (internetIPv4HomeFragment.B1().o()) {
                str = "tplink://modular.platform/feature/more/internet_backup_mode";
            } else if (internetIPv4HomeFragment.B1().n()) {
                str = "tplink://modular.platform/feature/more/internet_backup";
            } else if (internetIPv4HomeFragment.B1().l()) {
                str = "tplink://modular.platform/feature/more/hybrid_mesh";
            } else if (internetIPv4HomeFragment.B1().j()) {
                str = "tplink://modular.platform/feature/more/backup";
            } else {
                return;
            }
            BaseMvvmFragment.W0(internetIPv4HomeFragment, str, (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(InternetIPv4HomeFragment internetIPv4HomeFragment, View view) {
        if (f31418p == null) {
            f31418p = new sb.c();
        }
        if (!f31418p.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4HomeFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(internetIPv4HomeFragment, "this$0");
            internetIPv4HomeFragment.O0(InternetMultiWanProfileActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void I1(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            textView = ((o7.c) N0()).f33847d;
            i10 = c.d.mp_wl_internet_connection_disable_hint;
        } else {
            textView = ((o7.c) N0()).f33847d;
            i10 = c.d.mp_wl_internet_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x012a, code lost:
        if (kotlin.jvm.internal.f0.g("pppoa", r0.getWanConnectType()) != false) goto L_0x0139;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0172  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J1(com.tplink.apps.data.internet.wan.model.b r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0007
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            goto L_0x0008
        L_0x0007:
            r0 = 0
        L_0x0008:
            r1 = 0
            if (r0 == 0) goto L_0x01a0
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33845b
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getWanConnectType()
            int r2 = r7.a.d(r2)
            r0.setContentText((int) r2)
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPInfo r0 = r0.getIpInfo()
            if (r0 == 0) goto L_0x00c3
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33849f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getIp()
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33854k
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getMask()
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33846c
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getGateway()
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33848e
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getGateway()
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33852i
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r5.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getSecondaryDNS()
            r0.setContentText((java.lang.String) r2)
        L_0x00c3:
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r0 = r0.isEnablePing()
            r2 = 8
            if (r0 != 0) goto L_0x00de
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33850g
            r0.setVisibility(r2)
            goto L_0x0106
        L_0x00de:
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33850g
            r0.setVisibility(r1)
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33851h
            com.tplink.apps.data.internet.wan.model.IPv4Wan r3 = r5.j()
            kotlin.jvm.internal.f0.m(r3)
            java.lang.Boolean r3 = r3.isEnablePing()
            kotlin.jvm.internal.f0.m(r3)
            boolean r3 = r3.booleanValue()
            r0.setActionChecked(r3)
        L_0x0106:
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getWanConnectType()
            java.lang.String r3 = "pppoe"
            boolean r0 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r0 != 0) goto L_0x0139
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getWanConnectType()
            java.lang.String r3 = "pppoa"
            boolean r0 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r0 == 0) goto L_0x012d
            goto L_0x0139
        L_0x012d:
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33854k
            r0.setVisibility(r1)
            goto L_0x015f
        L_0x0139:
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.internet.wan.model.IPInfo r0 = r0.getIpInfo()
            if (r0 == 0) goto L_0x014c
            java.lang.String r0 = r0.getMask()
            if (r0 != 0) goto L_0x014e
        L_0x014c:
            java.lang.String r0 = ""
        L_0x014e:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x012d
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33854k
            r0.setVisibility(r2)
        L_0x015f:
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getWanConnectType()
            java.lang.String r3 = "l2tp"
            boolean r0 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r0 != 0) goto L_0x0192
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.j()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getWanConnectType()
            java.lang.String r3 = "pptp"
            boolean r0 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r0 == 0) goto L_0x0186
            goto L_0x0192
        L_0x0186:
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33858o
            r0.setVisibility(r2)
            goto L_0x01a0
        L_0x0192:
            t1.c r0 = r4.N0()
            o7.c r0 = (o7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33858o
            r0.setVisibility(r1)
            r4.K1(r5)
        L_0x01a0:
            if (r5 == 0) goto L_0x01ad
            java.lang.Boolean r0 = r5.k()
            if (r0 == 0) goto L_0x01ad
            boolean r0 = r0.booleanValue()
            goto L_0x01ae
        L_0x01ad:
            r0 = 1
        L_0x01ae:
            r4.L1(r0)
            if (r5 == 0) goto L_0x01bd
            java.lang.Boolean r5 = r5.l()
            if (r5 == 0) goto L_0x01bd
            boolean r1 = r5.booleanValue()
        L_0x01bd:
            r4.I1(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4HomeFragment.J1(com.tplink.apps.data.internet.wan.model.b):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r4.j();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K1(com.tplink.apps.data.internet.wan.model.b r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x000e
            com.tplink.apps.data.internet.wan.model.IPv4Wan r1 = r4.j()
            if (r1 == 0) goto L_0x000e
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r1.getIpInfo1()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            if (r1 == 0) goto L_0x004b
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33856m
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo1()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getIp()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33855l
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo1()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getDns()
            r1.setContentText((java.lang.String) r2)
        L_0x004b:
            if (r4 == 0) goto L_0x0058
            com.tplink.apps.data.internet.wan.model.IPv4Wan r1 = r4.j()
            if (r1 == 0) goto L_0x0058
            com.tplink.apps.data.internet.wan.model.UserInfo r1 = r1.getUserInfo()
            goto L_0x0059
        L_0x0058:
            r1 = r0
        L_0x0059:
            if (r1 == 0) goto L_0x0078
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33859p
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.UserInfo r2 = r2.getUserInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getVpnServer()
            r1.setContentText((java.lang.String) r2)
        L_0x0078:
            if (r4 == 0) goto L_0x0085
            com.tplink.apps.data.internet.wan.model.IPv4Wan r1 = r4.j()
            if (r1 == 0) goto L_0x0085
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r1.getIpInfo2()
            goto L_0x0086
        L_0x0085:
            r1 = r0
        L_0x0086:
            if (r1 == 0) goto L_0x0119
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33849f
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getIp()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33854k
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getMask()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33846c
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getGateway()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33848e
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getPrimaryDNS()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33852i
            com.tplink.apps.data.internet.wan.model.IPv4Wan r2 = r4.j()
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r2.getIpInfo2()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getSecondaryDNS()
            r1.setContentText((java.lang.String) r2)
        L_0x0119:
            t1.c r1 = r3.N0()
            o7.c r1 = (o7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f33857n
            if (r4 == 0) goto L_0x012d
            com.tplink.apps.data.internet.wan.model.IPv4Wan r4 = r4.j()
            if (r4 == 0) goto L_0x012d
            java.lang.String r0 = r4.getSecondaryConnection()
        L_0x012d:
            int r4 = r7.a.d(r0)
            r1.setContentText((int) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4HomeFragment.K1(com.tplink.apps.data.internet.wan.model.b):void");
    }

    private final void L1(boolean z10) {
        if (z10) {
            ((o7.c) N0()).f33853j.setEnabled(false);
            ((o7.c) N0()).f33847d.setVisibility(0);
            TPConstraintCardView tPConstraintCardView = ((o7.c) N0()).f33865v;
            f0.o(tPConstraintCardView, "viewBinding.internetSettingCv");
            tPConstraintCardView.setVisibility(8);
            return;
        }
        ((o7.c) N0()).f33853j.setEnabled(true);
        ((o7.c) N0()).f33847d.setVisibility(8);
        TPConstraintCardView tPConstraintCardView2 = ((o7.c) N0()).f33865v;
        f0.o(tPConstraintCardView2, "viewBinding.internetSettingCv");
        tPConstraintCardView2.setVisibility(0);
    }

    public static final /* synthetic */ o7.c x1(InternetIPv4HomeFragment internetIPv4HomeFragment) {
        return (o7.c) internetIPv4HomeFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public o7.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        o7.c d10 = o7.c.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        B1().G();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        B1().F();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        D1();
        B1().h().j(getViewLifecycleOwner(), new x(new InternetIPv4HomeFragment$subscribeViewModel$1(this)));
        B1().y().j(getViewLifecycleOwner(), new y(new InternetIPv4HomeFragment$subscribeViewModel$2(this)));
    }
}
