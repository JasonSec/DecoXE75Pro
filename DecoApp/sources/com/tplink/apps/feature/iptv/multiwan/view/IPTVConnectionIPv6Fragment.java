package com.tplink.apps.feature.iptv.multiwan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import t7.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J$\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVConnectionIPv6Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/d;", "Lkotlin/d1;", "x1", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "iPv6Detail", "B1", "Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "iPv6Wan", "C1", "", "isReadOnly", "D1", "isOwner", "A1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "v1", "l1", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "o", "Lkotlin/p;", "w1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IPTVConnectionIPv6Fragment extends Hilt_IPTVConnectionIPv6Fragment<d> {

    /* renamed from: p  reason: collision with root package name */
    private static c f31720p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31721o;

    public IPTVConnectionIPv6Fragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new IPTVConnectionIPv6Fragment$special$$inlined$viewModels$default$2(new IPTVConnectionIPv6Fragment$special$$inlined$viewModels$default$1(this)));
        this.f31721o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVConnectionIPv6Fragment$special$$inlined$viewModels$default$3(c10), new IPTVConnectionIPv6Fragment$special$$inlined$viewModels$default$4((a) null, c10), new IPTVConnectionIPv6Fragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final void A1(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            textView = ((d) N0()).f35000h;
            i10 = c.C0298c.mp_wl_iptv_read_only_hint;
        } else {
            textView = ((d) N0()).f35000h;
            i10 = c.d.mp_wl_internet_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    public final void B1(IPv6Info iPv6Info) {
        if (iPv6Info != null) {
            TPSingleLineItemView tPSingleLineItemView = ((d) N0()).f35002j;
            Boolean enable = iPv6Info.getEnable();
            tPSingleLineItemView.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((d) N0()).f35015w.setVisibility(f0.g(iPv6Info.getEnable(), Boolean.TRUE) ? 0 : 8);
            ((d) N0()).f35002j.getActionSwitch().setStateLoading(false);
            C1(iPv6Info.getWanInfo());
            IPv6Lan lanInfo = iPv6Info.getLanInfo();
            if (lanInfo != null) {
                ((d) N0()).f35006n.setContentText(lanInfo.getIp());
                ((d) N0()).f35004l.setContentText(lanInfo.getPrefix());
            }
        }
        D1(w1().U());
        A1(w1().S());
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0144  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C1(com.tplink.apps.data.internet.wan.model.IPv6Wan r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34994b
            r1 = 0
            if (r6 == 0) goto L_0x0010
            java.lang.String r2 = r6.getWanConnectType()
            goto L_0x0011
        L_0x0010:
            r2 = r1
        L_0x0011:
            int r2 = r7.a.d(r2)
            r0.setContentText((int) r2)
            if (r6 == 0) goto L_0x001f
            java.lang.String r0 = r6.getWanConnectType()
            goto L_0x0020
        L_0x001f:
            r0 = r1
        L_0x0020:
            java.lang.String r2 = "bridge"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 0
            r3 = 8
            if (r0 == 0) goto L_0x004d
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f35005m
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35003k
            r0.setVisibility(r3)
        L_0x0041:
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34996d
            r0.setVisibility(r3)
            goto L_0x008b
        L_0x004d:
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f35005m
            r0.setVisibility(r2)
            if (r6 == 0) goto L_0x005f
            java.lang.String r0 = r6.getWanConnectType()
            goto L_0x0060
        L_0x005f:
            r0 = r1
        L_0x0060:
            java.lang.String r4 = "6to4"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x007f
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35003k
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f34996d
            r0.setVisibility(r2)
            goto L_0x008b
        L_0x007f:
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35003k
            r0.setVisibility(r2)
            goto L_0x0041
        L_0x008b:
            if (r6 == 0) goto L_0x0092
            java.lang.String r0 = r6.getAddressType()
            goto L_0x0093
        L_0x0092:
            r0 = r1
        L_0x0093:
            java.lang.String r4 = "non_address"
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00a7
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35009q
            r0.setVisibility(r3)
            goto L_0x00b2
        L_0x00a7:
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35009q
            r0.setVisibility(r2)
        L_0x00b2:
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35009q
            if (r6 == 0) goto L_0x00c7
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x00c7
            java.lang.String r2 = r2.getIp()
            goto L_0x00c8
        L_0x00c7:
            r2 = r1
        L_0x00c8:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35008p
            if (r6 == 0) goto L_0x00e0
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x00e0
            java.lang.String r2 = r2.getPrimaryDNS()
            goto L_0x00e1
        L_0x00e0:
            r2 = r1
        L_0x00e1:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35010r
            if (r6 == 0) goto L_0x00f9
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x00f9
            java.lang.String r2 = r2.getSecondaryDNS()
            goto L_0x00fa
        L_0x00f9:
            r2 = r1
        L_0x00fa:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34997e
            if (r6 == 0) goto L_0x0112
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x0112
            java.lang.String r2 = r2.getIp()
            goto L_0x0113
        L_0x0112:
            r2 = r1
        L_0x0113:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34998f
            if (r6 == 0) goto L_0x012b
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x012b
            java.lang.String r2 = r2.getMask()
            goto L_0x012c
        L_0x012b:
            r2 = r1
        L_0x012c:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34995c
            if (r6 == 0) goto L_0x0144
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r6.getIpInfo()
            if (r2 == 0) goto L_0x0144
            java.lang.String r2 = r2.getGateway()
            goto L_0x0145
        L_0x0144:
            r2 = r1
        L_0x0145:
            r0.setContentText((java.lang.String) r2)
            t1.c r0 = r5.N0()
            t7.d r0 = (t7.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34999g
            if (r6 == 0) goto L_0x015c
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r6.getIpInfo()
            if (r6 == 0) goto L_0x015c
            java.lang.String r1 = r6.getTunnelAddress()
        L_0x015c:
            r0.setContentText((java.lang.String) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv6Fragment.C1(com.tplink.apps.data.internet.wan.model.IPv6Wan):void");
    }

    private final void D1(boolean z10) {
        if (z10) {
            ((d) N0()).f35000h.setVisibility(0);
            TPConstraintCardView tPConstraintCardView = ((d) N0()).f35013u;
            f0.o(tPConstraintCardView, "viewBinding.internetSettingCv");
            tPConstraintCardView.setVisibility(8);
            return;
        }
        ((d) N0()).f35000h.setVisibility(8);
        TPConstraintCardView tPConstraintCardView2 = ((d) N0()).f35013u;
        f0.o(tPConstraintCardView2, "viewBinding.internetSettingCv");
        tPConstraintCardView2.setVisibility(0);
    }

    private final IPTVMultiWanViewModel w1() {
        return (IPTVMultiWanViewModel) this.f31721o.getValue();
    }

    private final void x1() {
        ((d) N0()).f35002j.getActionSwitch().setEnabled(false);
        ((d) N0()).f35007o.setEnabled(false);
        ((d) N0()).f35014v.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void y1(IPTVConnectionIPv6Fragment iPTVConnectionIPv6Fragment, View view) {
        if (f31720p == null) {
            f31720p = new sb.c();
        }
        if (!f31720p.b(sb.d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVConnectionIPv6Fragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(iPTVConnectionIPv6Fragment, "this$0");
            iPTVConnectionIPv6Fragment.O0(IPTVMultiWanActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        x1();
        w1().J();
        w1().A().j(getViewLifecycleOwner(), new g(new IPTVConnectionIPv6Fragment$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v1 */
    public d q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        d d10 = d.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
