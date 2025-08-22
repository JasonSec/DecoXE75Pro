package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.data.iptv.model.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;
import t7.c;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0019\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000eH\u0002J$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014R\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVConnectionIPv4Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/c;", "Lkotlin/d1;", "D1", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "L1", "Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "iPv4Detail", "M1", "Lcom/tplink/apps/data/iptv/model/b;", "iptvPortInfo", "K1", "", "isReadOnly", "N1", "isSuccess", "C1", "(Ljava/lang/Boolean;)V", "isOwner", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IPTVConnectionIPv4Fragment extends Hilt_IPTVConnectionIPv4Fragment<c> {

    /* renamed from: p  reason: collision with root package name */
    private static sb.c f31717p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31718o;

    public IPTVConnectionIPv4Fragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new IPTVConnectionIPv4Fragment$special$$inlined$viewModels$default$2(new IPTVConnectionIPv4Fragment$special$$inlined$viewModels$default$1(this)));
        this.f31718o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVConnectionIPv4Fragment$special$$inlined$viewModels$default$3(c10), new IPTVConnectionIPv4Fragment$special$$inlined$viewModels$default$4((a) null, c10), new IPTVConnectionIPv4Fragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final IPTVMultiWanViewModel B1() {
        return (IPTVMultiWanViewModel) this.f31718o.getValue();
    }

    /* access modifiers changed from: private */
    public final void C1(Boolean bool) {
        if (bool != null) {
            ((c) N0()).f34976j.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                NestedScrollView b10 = ((c) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, IPTVConnectionIPv4Fragment$handleIpv4StatusEvent$1.f31719a);
            }
        }
    }

    private final void D1() {
        ((t7.c) N0()).f34978l.setEnabled(false);
        ((t7.c) N0()).f34992z.setOnClickListener(new a(this));
        ((t7.c) N0()).f34976j.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void E1(IPTVConnectionIPv4Fragment iPTVConnectionIPv4Fragment, View view) {
        if (f31717p == null) {
            f31717p = new sb.c();
        }
        if (!f31717p.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVConnectionIPv4Fragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(iPTVConnectionIPv4Fragment, "this$0");
            iPTVConnectionIPv4Fragment.O0(IPTVMultiWanActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(IPTVConnectionIPv4Fragment iPTVConnectionIPv4Fragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(iPTVConnectionIPv4Fragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            ((t7.c) iPTVConnectionIPv4Fragment.N0()).f34976j.getActionSwitch().setStateLoading(true);
            iPTVConnectionIPv4Fragment.B1().d0(z10);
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

    /* access modifiers changed from: private */
    public static final void I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void J1(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            textView = ((t7.c) N0()).f34972f;
            i10 = c.C0298c.mp_wl_iptv_read_only_hint;
        } else {
            textView = ((t7.c) N0()).f34972f;
            i10 = c.d.mp_wl_internet_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    public final void K1(b bVar) {
        String str;
        List<PortItem> H = B1().H(bVar);
        StringBuilder sb2 = new StringBuilder();
        Iterator<PortItem> it2 = H.iterator();
        while (it2.hasNext()) {
            PortItem next = it2.next();
            if (B1().R()) {
                Context requireContext = requireContext();
                int i10 = c.C0298c.mp_wl_iptv_port_item_title;
                Object[] objArr = new Object[1];
                Integer port = next.getPort();
                objArr[0] = Integer.valueOf((port != null ? port.intValue() : 0) + 1);
                str = requireContext.getString(i10, objArr);
            } else {
                Context requireContext2 = requireContext();
                int i11 = c.C0298c.mp_wl_iptv_device_port_name;
                Object[] objArr2 = new Object[2];
                Context requireContext3 = requireContext();
                int i12 = c.C0298c.mp_wl_iptv_port_item_title;
                Object[] objArr3 = new Object[1];
                Integer port2 = next.getPort();
                objArr3[0] = Integer.valueOf((port2 != null ? port2.intValue() : 0) + 1);
                objArr2[0] = requireContext3.getString(i12, objArr3);
                objArr2[1] = next.getDeviceName();
                str = requireContext2.getString(i11, objArr2);
            }
            sb2.append(str);
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        ((t7.c) N0()).f34985s.setContentText((CharSequence) sb2);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x025f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L1(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r11) {
        /*
            r10 = this;
            if (r11 == 0) goto L_0x02d5
            com.tplink.apps.data.internet.wan.model.IPTVInfo r0 = r11.getIptvInfo()
            r1 = 0
            if (r0 == 0) goto L_0x000e
            java.lang.String r0 = r0.getType()
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            java.lang.String r2 = "bridge"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            java.lang.String r3 = "viewBinding.advancedIpv4VpnServerGroup"
            java.lang.String r4 = "viewBinding.advancedIpv4PingCard"
            java.lang.String r5 = "viewBinding.advancedVlanGroup"
            java.lang.String r6 = "viewBinding.advancedInternetGroup"
            r7 = 0
            r8 = 8
            if (r0 == 0) goto L_0x006a
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34975i
            kotlin.jvm.internal.f0.o(r0, r4)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34971e
            kotlin.jvm.internal.f0.o(r0, r6)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34987u
            kotlin.jvm.internal.f0.o(r0, r5)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34983q
            kotlin.jvm.internal.f0.o(r0, r3)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34986t
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_bridge
            r0.setContentText((int) r1)
            goto L_0x0271
        L_0x006a:
            com.tplink.apps.data.internet.wan.model.IPTVInfo r0 = r11.getIptvInfo()
            if (r0 == 0) goto L_0x0075
            java.lang.String r0 = r0.getType()
            goto L_0x0076
        L_0x0075:
            r0 = r1
        L_0x0076:
            java.lang.String r9 = "normal"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r9)
            if (r0 == 0) goto L_0x0107
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34975i
            kotlin.jvm.internal.f0.o(r0, r4)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34971e
            kotlin.jvm.internal.f0.o(r0, r6)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34987u
            kotlin.jvm.internal.f0.o(r0, r5)
            r0.setVisibility(r7)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34983q
            kotlin.jvm.internal.f0.o(r0, r3)
            r0.setVisibility(r8)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34986t
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r11.getProfileInfo()
            if (r3 == 0) goto L_0x00c9
            java.lang.String r3 = r3.getProfileName()
            goto L_0x00ca
        L_0x00c9:
            r3 = r1
        L_0x00ca:
            r0.setContentText((java.lang.String) r3)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34988v
            com.tplink.apps.data.internet.wan.model.IPTVInfo r3 = r11.getIptvInfo()
            if (r3 == 0) goto L_0x00e6
            java.lang.Integer r3 = r3.getId()
            if (r3 == 0) goto L_0x00e6
            java.lang.String r3 = r3.toString()
            goto L_0x00e7
        L_0x00e6:
            r3 = r1
        L_0x00e7:
            r0.setContentText((java.lang.String) r3)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34989w
            com.tplink.apps.data.internet.wan.model.IPTVInfo r3 = r11.getIptvInfo()
            if (r3 == 0) goto L_0x0102
            java.lang.Integer r3 = r3.getPriority()
            if (r3 == 0) goto L_0x0102
            java.lang.String r1 = r3.toString()
        L_0x0102:
            r0.setContentText((java.lang.String) r1)
            goto L_0x0271
        L_0x0107:
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r11.getIpv4Info()
            if (r0 == 0) goto L_0x0271
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            if (r0 == 0) goto L_0x0271
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            androidx.constraintlayout.widget.Group r3 = r3.f34971e
            kotlin.jvm.internal.f0.o(r3, r6)
            r3.setVisibility(r7)
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            androidx.constraintlayout.widget.Group r3 = r3.f34987u
            kotlin.jvm.internal.f0.o(r3, r5)
            r3.setVisibility(r8)
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f34986t
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r11.getProfileInfo()
            if (r4 == 0) goto L_0x0142
            java.lang.String r4 = r4.getProfileName()
            goto L_0x0143
        L_0x0142:
            r4 = r1
        L_0x0143:
            r3.setContentText((java.lang.String) r4)
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f34968b
            java.lang.String r4 = r0.getWanConnectType()
            int r4 = r7.a.d(r4)
            r3.setContentText((int) r4)
            com.tplink.apps.data.internet.wan.model.IPInfo r3 = r0.getIpInfo()
            if (r3 == 0) goto L_0x01b0
            com.tplink.apps.data.internet.wan.model.IPInfo r4 = r0.getIpInfo()
            if (r4 == 0) goto L_0x01b0
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f34974h
            java.lang.String r5 = r3.getIp()
            r4.setContentText((java.lang.String) r5)
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f34979m
            java.lang.String r5 = r3.getMask()
            r4.setContentText((java.lang.String) r5)
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f34969c
            java.lang.String r5 = r3.getGateway()
            r4.setContentText((java.lang.String) r5)
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f34973g
            java.lang.String r5 = r3.getGateway()
            r4.setContentText((java.lang.String) r5)
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f34977k
            java.lang.String r3 = r3.getSecondaryDNS()
            r4.setContentText((java.lang.String) r3)
        L_0x01b0:
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f34976j
            com.tplink.design.switchmaterial.TPSwitch r3 = r3.getActionSwitch()
            r3.setStateLoading(r7)
            java.lang.Boolean r3 = r0.isEnablePing()
            if (r3 != 0) goto L_0x01d2
            t1.c r3 = r10.N0()
            t7.c r3 = (t7.c) r3
            com.tplink.design.card.TPConstraintCardView r3 = r3.f34975i
            r3.setVisibility(r8)
            kotlin.d1 r3 = kotlin.d1.f92397a
        L_0x01d2:
            java.lang.Boolean r3 = r0.isEnablePing()
            if (r3 == 0) goto L_0x01f2
            boolean r3 = r3.booleanValue()
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.card.TPConstraintCardView r4 = r4.f34975i
            r4.setVisibility(r7)
            t1.c r4 = r10.N0()
            t7.c r4 = (t7.c) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f34976j
            r4.setActionChecked(r3)
        L_0x01f2:
            java.lang.String r3 = "pppoe"
            java.lang.String r4 = r0.getWanConnectType()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 != 0) goto L_0x0217
            java.lang.String r3 = "pppoa"
            java.lang.String r4 = r0.getWanConnectType()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x020b
            goto L_0x0217
        L_0x020b:
            t1.c r1 = r10.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34979m
            r1.setVisibility(r7)
            goto L_0x023a
        L_0x0217:
            com.tplink.apps.data.internet.wan.model.IPInfo r3 = r0.getIpInfo()
            if (r3 == 0) goto L_0x0221
            java.lang.String r1 = r3.getMask()
        L_0x0221:
            if (r1 == 0) goto L_0x022c
            int r1 = r1.length()
            if (r1 != 0) goto L_0x022a
            goto L_0x022c
        L_0x022a:
            r1 = r7
            goto L_0x022d
        L_0x022c:
            r1 = r2
        L_0x022d:
            if (r1 == 0) goto L_0x020b
            t1.c r1 = r10.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34979m
            r1.setVisibility(r8)
        L_0x023a:
            java.lang.String r1 = "l2tp"
            java.lang.String r3 = r0.getWanConnectType()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 != 0) goto L_0x025f
            java.lang.String r1 = "pptp"
            java.lang.String r0 = r0.getWanConnectType()
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 == 0) goto L_0x0253
            goto L_0x025f
        L_0x0253:
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34983q
            r0.setVisibility(r8)
            goto L_0x0271
        L_0x025f:
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34983q
            r0.setVisibility(r7)
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r11.getIpv4Info()
            r10.M1(r0)
        L_0x0271:
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34985s
            java.lang.String r1 = "viewBinding.advancedLanPortItem"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.apps.data.internet.wan.model.IPTVInfo r1 = r11.getIptvInfo()
            if (r1 == 0) goto L_0x028f
            java.lang.Boolean r1 = r1.getEnableDhcpOption()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            goto L_0x0290
        L_0x028f:
            r1 = r7
        L_0x0290:
            r1 = r1 ^ r2
            if (r1 == 0) goto L_0x0295
            r1 = r7
            goto L_0x0296
        L_0x0295:
            r1 = r8
        L_0x0296:
            r0.setVisibility(r1)
            t1.c r0 = r10.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34970d
            java.lang.String r1 = "viewBinding.advancedDhcpOpt60Item"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.apps.data.internet.wan.model.IPTVInfo r11 = r11.getIptvInfo()
            if (r11 == 0) goto L_0x02b7
            java.lang.Boolean r11 = r11.getEnableDhcpOption()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.f0.g(r11, r1)
            goto L_0x02b8
        L_0x02b7:
            r11 = r7
        L_0x02b8:
            if (r11 == 0) goto L_0x02bb
            goto L_0x02bc
        L_0x02bb:
            r7 = r8
        L_0x02bc:
            r0.setVisibility(r7)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r11 = r10.B1()
            boolean r11 = r11.U()
            r10.N1(r11)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r11 = r10.B1()
            boolean r11 = r11.S()
            r10.J1(r11)
        L_0x02d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv4Fragment.L1(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x009c, code lost:
        r5 = r5.getWanInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M1(com.tplink.apps.data.internet.wan.model.IPv4Info r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0092
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r5.getWanInfo()
            if (r0 == 0) goto L_0x0092
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r0.getIpInfo1()
            if (r1 == 0) goto L_0x002c
            t1.c r2 = r4.N0()
            t7.c r2 = (t7.c) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f34981o
            java.lang.String r3 = r1.getIp()
            r2.setContentText((java.lang.String) r3)
            t1.c r2 = r4.N0()
            t7.c r2 = (t7.c) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f34980n
            java.lang.String r1 = r1.getDns()
            r2.setContentText((java.lang.String) r1)
        L_0x002c:
            com.tplink.apps.data.internet.wan.model.UserInfo r1 = r0.getUserInfo()
            if (r1 == 0) goto L_0x0041
            t1.c r2 = r4.N0()
            t7.c r2 = (t7.c) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f34984r
            java.lang.String r1 = r1.getVpnServer()
            r2.setContentText((java.lang.String) r1)
        L_0x0041:
            com.tplink.apps.data.internet.wan.model.IPInfo r0 = r0.getIpInfo2()
            if (r0 == 0) goto L_0x0092
            t1.c r1 = r4.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34974h
            java.lang.String r2 = r0.getIp()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r4.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34979m
            java.lang.String r2 = r0.getMask()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r4.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34969c
            java.lang.String r2 = r0.getGateway()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r4.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34973g
            java.lang.String r2 = r0.getPrimaryDNS()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r4.N0()
            t7.c r1 = (t7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34977k
            java.lang.String r0 = r0.getSecondaryDNS()
            r1.setContentText((java.lang.String) r0)
        L_0x0092:
            t1.c r0 = r4.N0()
            t7.c r0 = (t7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34982p
            if (r5 == 0) goto L_0x00a7
            com.tplink.apps.data.internet.wan.model.IPv4Wan r5 = r5.getWanInfo()
            if (r5 == 0) goto L_0x00a7
            java.lang.String r5 = r5.getSecondaryConnection()
            goto L_0x00a8
        L_0x00a7:
            r5 = 0
        L_0x00a8:
            int r5 = r7.a.d(r5)
            r0.setContentText((int) r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv4Fragment.M1(com.tplink.apps.data.internet.wan.model.IPv4Info):void");
    }

    private final void N1(boolean z10) {
        if (z10) {
            ((t7.c) N0()).f34972f.setVisibility(0);
            TPConstraintCardView tPConstraintCardView = ((t7.c) N0()).f34991y;
            f0.o(tPConstraintCardView, "viewBinding.internetSettingCv");
            tPConstraintCardView.setVisibility(8);
            ((t7.c) N0()).f34976j.getActionSwitch().setEnabled(false);
            return;
        }
        ((t7.c) N0()).f34972f.setVisibility(8);
        TPConstraintCardView tPConstraintCardView2 = ((t7.c) N0()).f34991y;
        f0.o(tPConstraintCardView2, "viewBinding.internetSettingCv");
        tPConstraintCardView2.setVisibility(0);
        ((t7.c) N0()).f34976j.getActionSwitch().setEnabled(true);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public t7.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        t7.c d10 = t7.c.d(getLayoutInflater(), viewGroup, false);
        f0.o(d10, "inflate(layoutInflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        D1();
        B1().J();
        B1().A().j(getViewLifecycleOwner(), new c(new IPTVConnectionIPv4Fragment$subscribeViewModel$1(this)));
        B1().D().j(getViewLifecycleOwner(), new d(new IPTVConnectionIPv4Fragment$subscribeViewModel$2(this)));
        B1().F().j(getViewLifecycleOwner(), new e(new IPTVConnectionIPv4Fragment$subscribeViewModel$3(this)));
    }
}
