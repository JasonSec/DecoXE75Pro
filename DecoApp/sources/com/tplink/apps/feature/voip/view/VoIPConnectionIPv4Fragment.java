package com.tplink.apps.feature.voip.view;

import aa.c;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0019\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/voip/view/VoIPConnectionIPv4Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Laa/c;", "Lkotlin/d1;", "A1", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "E1", "Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "iPv4Detail", "F1", "", "isSuccess", "z1", "(Ljava/lang/Boolean;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x1", "l1", "Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "o", "Lkotlin/p;", "y1", "()Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "mViewModel", "<init>", "()V", "voip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class VoIPConnectionIPv4Fragment extends Hilt_VoIPConnectionIPv4Fragment<c> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f43556o = FragmentViewModelLazyKt.h(this, n0.d(VoIPProfileListViewModel.class), new VoIPConnectionIPv4Fragment$special$$inlined$activityViewModels$default$1(this), new VoIPConnectionIPv4Fragment$special$$inlined$activityViewModels$default$2((a) null, this), new VoIPConnectionIPv4Fragment$special$$inlined$activityViewModels$default$3(this));

    private final void A1() {
        ((c) N0()).f35534i.setEnabled(false);
        ((c) N0()).f35532g.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void B1(VoIPConnectionIPv4Fragment voIPConnectionIPv4Fragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(voIPConnectionIPv4Fragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            ((c) voIPConnectionIPv4Fragment.N0()).f35532g.getActionSwitch().setStateLoading(true);
            voIPConnectionIPv4Fragment.y1().L(z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0177  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E1(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L_0x0189
            com.tplink.apps.data.internet.wan.model.IPv4Info r0 = r8.getIpv4Info()
            if (r0 == 0) goto L_0x0189
            com.tplink.apps.data.internet.wan.model.IPv4Wan r0 = r0.getWanInfo()
            if (r0 == 0) goto L_0x0189
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35527b
            java.lang.String r2 = r0.getWanConnectType()
            int r2 = r7.a.d(r2)
            r1.setContentText((int) r2)
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r0.getIpInfo()
            if (r1 == 0) goto L_0x0095
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35530e
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getIp()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35535j
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getMask()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35528c
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getGateway()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35529d
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getGateway()
            r1.setContentText((java.lang.String) r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35533h
            com.tplink.apps.data.internet.wan.model.IPInfo r2 = r0.getIpInfo()
            kotlin.jvm.internal.f0.m(r2)
            java.lang.String r2 = r2.getSecondaryDNS()
            r1.setContentText((java.lang.String) r2)
        L_0x0095:
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f35532g
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            r2 = 0
            r1.setStateLoading(r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f35532g
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel r3 = r7.y1()
            boolean r3 = r3.G()
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x00d3
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r8.getProfileInfo()
            if (r3 == 0) goto L_0x00c8
            java.lang.String r3 = r3.getProfileType()
            goto L_0x00c9
        L_0x00c8:
            r3 = r5
        L_0x00c9:
            java.lang.String r6 = "voip"
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r6)
            if (r3 == 0) goto L_0x00d3
            r3 = r4
            goto L_0x00d4
        L_0x00d3:
            r3 = r2
        L_0x00d4:
            r1.setEnabled(r3)
            java.lang.Boolean r1 = r0.isEnablePing()
            r3 = 8
            if (r1 != 0) goto L_0x00eb
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35531f
            r1.setVisibility(r3)
            goto L_0x010c
        L_0x00eb:
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35531f
            r1.setVisibility(r2)
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f35532g
            java.lang.Boolean r6 = r0.isEnablePing()
            kotlin.jvm.internal.f0.m(r6)
            boolean r6 = r6.booleanValue()
            r1.setActionChecked(r6)
        L_0x010c:
            java.lang.String r1 = "pppoe"
            java.lang.String r6 = r0.getWanConnectType()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r6)
            if (r1 != 0) goto L_0x0131
            java.lang.String r1 = "pppoa"
            java.lang.String r6 = r0.getWanConnectType()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r6)
            if (r1 == 0) goto L_0x0125
            goto L_0x0131
        L_0x0125:
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35535j
            r1.setVisibility(r2)
            goto L_0x0152
        L_0x0131:
            com.tplink.apps.data.internet.wan.model.IPInfo r1 = r0.getIpInfo()
            if (r1 == 0) goto L_0x013b
            java.lang.String r5 = r1.getMask()
        L_0x013b:
            if (r5 == 0) goto L_0x0145
            int r1 = r5.length()
            if (r1 != 0) goto L_0x0144
            goto L_0x0145
        L_0x0144:
            r4 = r2
        L_0x0145:
            if (r4 == 0) goto L_0x0125
            t1.c r1 = r7.N0()
            aa.c r1 = (aa.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35535j
            r1.setVisibility(r3)
        L_0x0152:
            java.lang.String r1 = "l2tp"
            java.lang.String r4 = r0.getWanConnectType()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 != 0) goto L_0x0177
            java.lang.String r1 = "pptp"
            java.lang.String r0 = r0.getWanConnectType()
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 == 0) goto L_0x016b
            goto L_0x0177
        L_0x016b:
            t1.c r8 = r7.N0()
            aa.c r8 = (aa.c) r8
            androidx.constraintlayout.widget.Group r8 = r8.f35539n
            r8.setVisibility(r3)
            goto L_0x0189
        L_0x0177:
            t1.c r0 = r7.N0()
            aa.c r0 = (aa.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f35539n
            r0.setVisibility(r2)
            com.tplink.apps.data.internet.wan.model.IPv4Info r8 = r8.getIpv4Info()
            r7.F1(r8)
        L_0x0189:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.voip.view.VoIPConnectionIPv4Fragment.E1(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile):void");
    }

    private final void F1(IPv4Info iPv4Info) {
        IPv4Wan wanInfo;
        if (iPv4Info != null && (wanInfo = iPv4Info.getWanInfo()) != null) {
            IPInfo ipInfo1 = wanInfo.getIpInfo1();
            if (ipInfo1 != null) {
                ((c) N0()).f35537l.setContentText(ipInfo1.getIp());
                ((c) N0()).f35536k.setContentText(ipInfo1.getDns());
            }
            UserInfo userInfo = wanInfo.getUserInfo();
            if (userInfo != null) {
                ((c) N0()).f35540o.setContentText(userInfo.getVpnServer());
            }
            IPInfo ipInfo2 = wanInfo.getIpInfo2();
            if (ipInfo2 != null) {
                ((c) N0()).f35530e.setContentText(ipInfo2.getIp());
                ((c) N0()).f35535j.setContentText(ipInfo2.getMask());
                ((c) N0()).f35528c.setContentText(ipInfo2.getGateway());
                ((c) N0()).f35529d.setContentText(ipInfo2.getPrimaryDNS());
                ((c) N0()).f35533h.setContentText(ipInfo2.getSecondaryDNS());
            }
            ((c) N0()).f35538m.setContentText(r7.a.d(wanInfo.getSecondaryConnection()));
        }
    }

    private final VoIPProfileListViewModel y1() {
        return (VoIPProfileListViewModel) this.f43556o.getValue();
    }

    /* access modifiers changed from: private */
    public final void z1(Boolean bool) {
        if (bool != null) {
            ((c) N0()).f35532g.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                NestedScrollView b10 = ((c) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.k.common_save_failed);
                f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
                companion.b(b10, string, VoIPConnectionIPv4Fragment$handleIpv4StatusEvent$1.f43557a);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        A1();
        y1().A().j(getViewLifecycleOwner(), new b(new VoIPConnectionIPv4Fragment$subscribeViewModel$1(this)));
        y1().u().j(getViewLifecycleOwner(), new c(new VoIPConnectionIPv4Fragment$subscribeViewModel$2(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x1 */
    public aa.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        aa.c d10 = aa.c.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
