package com.tplink.apps.feature.voip.view;

import aa.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/voip/view/VoIPConnectionIPv6Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Laa/d;", "Lkotlin/d1;", "w1", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "iPv6Detail", "y1", "z1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "u1", "l1", "Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "o", "Lkotlin/p;", "v1", "()Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "mViewModel", "<init>", "()V", "voip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class VoIPConnectionIPv6Fragment extends Hilt_VoIPConnectionIPv6Fragment<d> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f43558o = FragmentViewModelLazyKt.h(this, n0.d(VoIPProfileListViewModel.class), new VoIPConnectionIPv6Fragment$special$$inlined$activityViewModels$default$1(this), new VoIPConnectionIPv6Fragment$special$$inlined$activityViewModels$default$2((a) null, this), new VoIPConnectionIPv6Fragment$special$$inlined$activityViewModels$default$3(this));

    private final VoIPProfileListViewModel v1() {
        return (VoIPProfileListViewModel) this.f43558o.getValue();
    }

    private final void w1() {
        ((d) N0()).f35550i.getActionSwitch().setEnabled(false);
        ((d) N0()).f35555n.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public static final void x1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void y1(IPv6Info iPv6Info) {
        if (iPv6Info != null) {
            TPSingleLineItemView tPSingleLineItemView = ((d) N0()).f35550i;
            Boolean enable = iPv6Info.getEnable();
            tPSingleLineItemView.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((d) N0()).f35561t.setVisibility(f0.g(iPv6Info.getEnable(), Boolean.TRUE) ? 0 : 8);
            ((d) N0()).f35550i.getActionSwitch().setStateLoading(false);
            if (iPv6Info.getWanInfo() != null) {
                z1(iPv6Info);
            }
            IPv6Lan lanInfo = iPv6Info.getLanInfo();
            if (lanInfo != null) {
                ((d) N0()).f35554m.setContentText(lanInfo.getIp());
                ((d) N0()).f35552k.setContentText(lanInfo.getPrefix());
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x014a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z1(com.tplink.apps.data.internet.wan.model.IPv6Info r6) {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35543b
            com.tplink.apps.data.internet.wan.model.IPv6Wan r1 = r6.getWanInfo()
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.String r1 = r1.getWanConnectType()
            goto L_0x0015
        L_0x0014:
            r1 = r2
        L_0x0015:
            int r1 = r7.a.d(r1)
            r0.setContentText((int) r1)
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.getWanInfo()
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
            aa.d r0 = (aa.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f35553l
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35551j
            r0.setVisibility(r3)
        L_0x0049:
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35545d
            r0.setVisibility(r3)
            goto L_0x0097
        L_0x0055:
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f35553l
            r0.setVisibility(r1)
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.getWanInfo()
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
            aa.d r0 = (aa.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35551j
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35545d
            r0.setVisibility(r1)
            goto L_0x0097
        L_0x008b:
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35551j
            r0.setVisibility(r1)
            goto L_0x0049
        L_0x0097:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r0 = r6.getWanInfo()
            if (r0 == 0) goto L_0x00a2
            java.lang.String r0 = r0.getAddressType()
            goto L_0x00a3
        L_0x00a2:
            r0 = r2
        L_0x00a3:
            java.lang.String r4 = "non_address"
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00b7
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35557p
            r0.setVisibility(r3)
            goto L_0x00c2
        L_0x00b7:
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35557p
            r0.setVisibility(r1)
        L_0x00c2:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r6 = r6.getWanInfo()
            if (r6 == 0) goto L_0x00cd
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r6.getIpInfo()
            goto L_0x00ce
        L_0x00cd:
            r6 = r2
        L_0x00ce:
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35557p
            if (r6 == 0) goto L_0x00dd
            java.lang.String r1 = r6.getIp()
            goto L_0x00de
        L_0x00dd:
            r1 = r2
        L_0x00de:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35556o
            if (r6 == 0) goto L_0x00f0
            java.lang.String r1 = r6.getPrimaryDNS()
            goto L_0x00f1
        L_0x00f0:
            r1 = r2
        L_0x00f1:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35558q
            if (r6 == 0) goto L_0x0103
            java.lang.String r1 = r6.getSecondaryDNS()
            goto L_0x0104
        L_0x0103:
            r1 = r2
        L_0x0104:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35546e
            if (r6 == 0) goto L_0x0116
            java.lang.String r1 = r6.getIp()
            goto L_0x0117
        L_0x0116:
            r1 = r2
        L_0x0117:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35547f
            if (r6 == 0) goto L_0x0129
            java.lang.String r1 = r6.getMask()
            goto L_0x012a
        L_0x0129:
            r1 = r2
        L_0x012a:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35544c
            if (r6 == 0) goto L_0x013c
            java.lang.String r1 = r6.getGateway()
            goto L_0x013d
        L_0x013c:
            r1 = r2
        L_0x013d:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r5.N0()
            aa.d r0 = (aa.d) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35548g
            if (r6 == 0) goto L_0x014e
            java.lang.String r2 = r6.getTunnelAddress()
        L_0x014e:
            r0.setContentText((java.lang.String) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.voip.view.VoIPConnectionIPv6Fragment.z1(com.tplink.apps.data.internet.wan.model.IPv6Info):void");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        w1();
        v1().A().j(getViewLifecycleOwner(), new e(new VoIPConnectionIPv6Fragment$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u1 */
    public d q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        d d10 = d.d(getLayoutInflater(), viewGroup, false);
        f0.o(d10, "inflate(layoutInflater, container, false)");
        return d10;
    }
}
