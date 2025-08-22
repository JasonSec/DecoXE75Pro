package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.data.ecomode.advanced.model.FeatureInfo;
import com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.PopMenuHookAdapter;
import com.tplink.apps.feature.ecomode.advanced.adapter.e;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import j7.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J&\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\u001a\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0012\u0010\u001a\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/j0;", "Landroid/view/View;", "view", "", "type", "Lkotlin/d1;", "Z3", "", "W3", "a4", "g4", "", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/e;", "list", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment$b;", "listener", "b4", "w4", "f4", "container", "Landroid/os/Bundle;", "savedInstanceState", "V3", "q3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "Y3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "y2", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "featureInfo", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoModeFeatureSheet extends Hilt_EcoModeFeatureSheet<j0> {
    private static c O2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30430x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeFeatureSheet$special$$inlined$activityViewModels$default$1(this), new EcoModeFeatureSheet$special$$inlined$activityViewModels$default$2((a) null, this), new EcoModeFeatureSheet$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private FeatureInfo f30431y2;

    /* access modifiers changed from: private */
    public static final void A4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "on" : "off");
    }

    private final boolean W3() {
        return Y3().u0(this.f30431y2);
    }

    /* access modifiers changed from: private */
    public static final void X3(EcoModeFeatureSheet ecoModeFeatureSheet, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.p(tPModalBottomSheet, "it");
        ecoModeFeatureSheet.Y3().L3(ecoModeFeatureSheet.f30431y2);
        ecoModeFeatureSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel Y3() {
        return (EcoModeViewModel) this.f30430x2.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x019a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Z3(android.view.View r4, java.lang.String r5) {
        /*
            r3 = this;
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33401k
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            java.lang.String r1 = "auto"
            java.lang.String r2 = "requireContext()"
            if (r0 == 0) goto L_0x0060
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x0017
            goto L_0x001a
        L_0x0017:
            r4.setWifiPerformance(r5)
        L_0x001a:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.Y3()
            java.lang.String r4 = r4.S1()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x0044
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33401k
        L_0x0030:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.Y3()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.u1(r1, r5)
            goto L_0x0091
        L_0x0044:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33401k
        L_0x004c:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.Y3()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.A1(r1, r5)
            goto L_0x0091
        L_0x0060:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x0096
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x0073
            goto L_0x0076
        L_0x0073:
            r4.setWifi56gPerformance(r5)
        L_0x0076:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33395e
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.Y3()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.o1(r1, r5)
        L_0x0091:
            r4.setText(r5)
            goto L_0x0189
        L_0x0096:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00b5
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x00a9
            goto L_0x00ac
        L_0x00a9:
            r4.setWanPort(r5)
        L_0x00ac:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33400j
            goto L_0x004c
        L_0x00b5:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33396f
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00ed
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x00c8
            goto L_0x00cb
        L_0x00c8:
            r4.setLanPort(r5)
        L_0x00cb:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.Y3()
            java.lang.String r4 = r4.S1()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x00e3
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33396f
            goto L_0x0030
        L_0x00e3:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33396f
            goto L_0x004c
        L_0x00ed:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33397g
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x0137
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x0100
            goto L_0x0103
        L_0x0100:
            r4.setLed(r5)
        L_0x0103:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.Y3()
            java.lang.String r4 = r4.S1()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x012e
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33397g
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.Y3()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.x1(r1, r5)
            goto L_0x0091
        L_0x012e:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33397g
            goto L_0x0155
        L_0x0137:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33399i
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x016a
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x014a
            goto L_0x014d
        L_0x014a:
            r4.setVoip(r5)
        L_0x014d:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33399i
        L_0x0155:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.Y3()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.M1(r1, r5)
            goto L_0x0091
        L_0x016a:
            t1.c r0 = r3.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33398h
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 == 0) goto L_0x0189
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r4 = r3.f30431y2
            if (r4 != 0) goto L_0x017d
            goto L_0x0180
        L_0x017d:
            r4.setUsb(r5)
        L_0x0180:
            t1.c r4 = r3.Y2()
            j7.j0 r4 = (j7.j0) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33398h
            goto L_0x0155
        L_0x0189:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.Y3()
            java.lang.String r4 = r4.S1()
            java.lang.String r5 = "standby"
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x019a
            goto L_0x019d
        L_0x019a:
            r3.g4()
        L_0x019d:
            r3.w4()
            boolean r4 = r3.W3()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.h2(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeFeatureSheet.Z3(android.view.View, java.lang.String):void");
    }

    private final void a4() {
        EcoModeViewModel.W4(Y3(), (String) null, 1, (Object) null);
        if (!f0.g(Y3().S1(), "standby")) {
            g4();
        }
        w4();
        TextView textView = ((j0) Y2()).f33402l;
        f0.o(textView, "viewBinding.tvAdv");
        g.g(textView).t();
    }

    private final void b4(View view, List<e> list, EcoGuideFeatureFragment.b bVar) {
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        tPListPopupWindow.k(new PopMenuHookAdapter(context2, list)).o(new u4(bVar)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void c4(EcoGuideFeatureFragment.b bVar, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(bVar, "$listener");
        bVar.a(i10);
    }

    /* access modifiers changed from: private */
    public static final void d4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x03ff  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0419  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x041e  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0433  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0438  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x044d  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0452  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0467  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x046c  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0481  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0486  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x049b  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x04a0  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x04b2  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x04ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void f4() {
        /*
            r13 = this;
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            r1 = 0
            if (r0 == 0) goto L_0x0022
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getAuto()
            goto L_0x0023
        L_0x0022:
            r0 = r1
        L_0x0023:
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0038
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getStandby()
            goto L_0x0039
        L_0x0038:
            r0 = r1
        L_0x0039:
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x004e
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getCustom()
            goto L_0x004f
        L_0x004e:
            r0 = r1
        L_0x004f:
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0064
            java.lang.Boolean r0 = r0.isSupportLedDim()
            goto L_0x0065
        L_0x0064:
            r0 = r1
        L_0x0065:
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x007a
            java.lang.Boolean r0 = r0.isSupportVoip()
            goto L_0x007b
        L_0x007a:
            r0 = r1
        L_0x007b:
            if (r0 == 0) goto L_0x0529
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0090
            java.lang.Boolean r0 = r0.isSupportUsb()
            goto L_0x0091
        L_0x0090:
            r0 = r1
        L_0x0091:
            if (r0 != 0) goto L_0x0095
            goto L_0x0529
        L_0x0095:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            r2 = 0
            if (r0 == 0) goto L_0x00af
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x00b0
        L_0x00af:
            r0 = r2
        L_0x00b0:
            r3 = 1
            r4 = 8
            if (r0 == 0) goto L_0x011a
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33399i
            r0.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00d9
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            goto L_0x00da
        L_0x00d9:
            r0 = r2
        L_0x00da:
            if (r0 == 0) goto L_0x00fe
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_two_mode_tip
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r7 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_voip
            java.lang.String r7 = r13.getString(r7)
            r6[r2] = r7
            int r7 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_usb
            java.lang.String r7 = r13.getString(r7)
            r6[r3] = r7
            java.lang.String r5 = r13.getString(r5, r6)
            goto L_0x0116
        L_0x00fe:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_one_mode_tip
            java.lang.Object[] r6 = new java.lang.Object[r3]
            int r7 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_voip
            java.lang.String r7 = r13.getString(r7)
            r6[r2] = r7
            java.lang.String r5 = r13.getString(r5, r6)
        L_0x0116:
            r0.setText(r5)
            goto L_0x0125
        L_0x011a:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33399i
            r0.setVisibility(r4)
        L_0x0125:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x013e
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            goto L_0x013f
        L_0x013e:
            r0 = r2
        L_0x013f:
            if (r0 == 0) goto L_0x0184
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33398h
            r0.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0165
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            goto L_0x0166
        L_0x0165:
            r0 = r2
        L_0x0166:
            if (r0 != 0) goto L_0x019a
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_one_mode_tip
            java.lang.Object[] r3 = new java.lang.Object[r3]
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_usb
            java.lang.String r6 = r13.getString(r6)
            r3[r2] = r6
            java.lang.String r3 = r13.getString(r5, r3)
            r0.setText(r3)
            goto L_0x019a
        L_0x0184:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33399i
            r0.K(r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33398h
            r0.setVisibility(r4)
        L_0x019a:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x01b3
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x01b4
        L_0x01b3:
            r0 = r2
        L_0x01b4:
            if (r0 == 0) goto L_0x01dd
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x01cf
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x01d0
        L_0x01cf:
            r0 = r2
        L_0x01d0:
            if (r0 == 0) goto L_0x01dd
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33392b
            r0.setVisibility(r4)
        L_0x01dd:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            java.lang.String r0 = r0.S1()
            java.lang.String r3 = "standby"
            if (r0 == 0) goto L_0x039f
            int r5 = r0.hashCode()
            r6 = -1897319763(0xffffffff8ee932ad, float:-5.7487734E-30)
            if (r5 == r6) goto L_0x0309
            r6 = -1349088399(0xffffffffaf968b71, float:-2.738392E-10)
            if (r5 == r6) goto L_0x0298
            r6 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r5 == r6) goto L_0x01fe
            goto L_0x039f
        L_0x01fe:
            java.lang.String r5 = "auto"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L_0x0208
            goto L_0x039f
        L_0x0208:
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = new com.tplink.apps.data.ecomode.advanced.model.FeatureInfo
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r6 = r5.getWifiPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r7 = r5.getWifi56gPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r8 = r5.getWanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r9 = r5.getLanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r10 = r5.getLed()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r11 = r5.getVoip()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.S0()
            java.lang.String r12 = r5.getUsb()
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13.f30431y2 = r0
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.text.TPTextView r0 = r0.f33403m
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_smart_info
            java.lang.String r5 = r13.getString(r5)
            r0.setText(r5)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            r0.setVisibility(r4)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            r0.setVisibility(r4)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            r0.setVisibility(r4)
            goto L_0x039f
        L_0x0298:
            java.lang.String r5 = "custom"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L_0x02a2
            goto L_0x039f
        L_0x02a2:
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = new com.tplink.apps.data.ecomode.advanced.model.FeatureInfo
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r6 = r5.getWifiPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r7 = r5.getWifi56gPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r8 = r5.getWanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r9 = r5.getLanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r10 = r5.getLed()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r11 = r5.getVoip()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.Y0()
            java.lang.String r12 = r5.getUsb()
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13.f30431y2 = r0
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.text.TPTextView r0 = r0.f33403m
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_custom_info
            goto L_0x0377
        L_0x0309:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0311
            goto L_0x039f
        L_0x0311:
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = new com.tplink.apps.data.ecomode.advanced.model.FeatureInfo
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r6 = r5.getWifiPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r7 = r5.getWifi56gPerformance()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r8 = r5.getWanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r9 = r5.getLanPort()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r10 = r5.getLed()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r11 = r5.getVoip()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r5 = r5.e2()
            java.lang.String r12 = r5.getUsb()
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13.f30431y2 = r0
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.text.TPTextView r0 = r0.f33403m
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_info
        L_0x0377:
            java.lang.String r5 = r13.getString(r5)
            r0.setText(r5)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            r0.setVisibility(r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            r0.setVisibility(r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            r0.setVisibility(r2)
        L_0x039f:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x03b8
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            goto L_0x03b9
        L_0x03b8:
            r0 = r2
        L_0x03b9:
            if (r0 == 0) goto L_0x03e3
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x03d4
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r5)
            goto L_0x03d5
        L_0x03d4:
            r0 = r2
        L_0x03d5:
            if (r0 == 0) goto L_0x03e3
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            r0.setVisibility(r4)
            goto L_0x03ee
        L_0x03e3:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            android.widget.TextView r0 = r0.f33404n
            r0.setVisibility(r2)
        L_0x03ee:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33401k
            java.lang.String r2 = "viewBinding.itemWifiPerformance"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x0404
            java.lang.String r2 = r2.getWifiPerformance()
            goto L_0x0405
        L_0x0404:
            r2 = r1
        L_0x0405:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            java.lang.String r2 = "viewBinding.item56gNetwork"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x041e
            java.lang.String r2 = r2.getWifi56gPerformance()
            goto L_0x041f
        L_0x041e:
            r2 = r1
        L_0x041f:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            java.lang.String r2 = "viewBinding.itemWanPort"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x0438
            java.lang.String r2 = r2.getWanPort()
            goto L_0x0439
        L_0x0438:
            r2 = r1
        L_0x0439:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33396f
            java.lang.String r2 = "viewBinding.itemLanPort"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x0452
            java.lang.String r2 = r2.getLanPort()
            goto L_0x0453
        L_0x0452:
            r2 = r1
        L_0x0453:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33397g
            java.lang.String r2 = "viewBinding.itemLed"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x046c
            java.lang.String r2 = r2.getLed()
            goto L_0x046d
        L_0x046c:
            r2 = r1
        L_0x046d:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33399i
            java.lang.String r2 = "viewBinding.itemVoip"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x0486
            java.lang.String r2 = r2.getVoip()
            goto L_0x0487
        L_0x0486:
            r2 = r1
        L_0x0487:
            r13.Z3(r0, r2)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33398h
            java.lang.String r2 = "viewBinding.itemUsb"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r13.f30431y2
            if (r2 == 0) goto L_0x04a0
            java.lang.String r2 = r2.getUsb()
            goto L_0x04a1
        L_0x04a0:
            r2 = r1
        L_0x04a1:
            r13.Z3(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r13.Y3()
            java.lang.String r0 = r0.S1()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x04ea
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33401k
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33396f
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33397g
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            goto L_0x0526
        L_0x04ea:
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33401k
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_ic_pop_menu
            r0.setEndIcon((int) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33395e
            r0.setEndIcon((int) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33400j
            r0.setEndIcon((int) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33396f
            r0.setEndIcon((int) r1)
            t1.c r0 = r13.Y2()
            j7.j0 r0 = (j7.j0) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33397g
            r0.setEndIcon((int) r1)
            r13.g4()
        L_0x0526:
            r13.w4()
        L_0x0529:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeFeatureSheet.f4():void");
    }

    private final void g4() {
        ((j0) Y2()).f33401k.setOnClickListener(new y4(this));
        ((j0) Y2()).f33395e.setOnClickListener(new z4(this));
        ((j0) Y2()).f33400j.setOnClickListener(new e4(this));
        ((j0) Y2()).f33396f.setOnClickListener(new f4(this));
        ((j0) Y2()).f33397g.setOnClickListener(new g4(this));
    }

    /* access modifiers changed from: private */
    public static final void h4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        EcoGuideFeatureFragment.b bVar;
        List list;
        if (O2 == null) {
            O2 = new c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updatePopMenu$lambda$12", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            boolean g10 = f0.g(ecoModeFeatureSheet.Y3().S1(), "auto");
            String str = null;
            f0.o(view, "it");
            if (g10) {
                e[] eVarArr = new e[2];
                String string = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_idle_mode);
                FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
                eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getLanPort() : null, "eco"));
                String string2 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_mode);
                FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
                if (featureInfo2 != null) {
                    str = featureInfo2.getLanPort();
                }
                eVarArr[1] = new e(string2, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr);
                bVar = new q4(ecoModeFeatureSheet, view);
            } else {
                e[] eVarArr2 = new e[2];
                String string3 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_minimal_performance);
                FeatureInfo featureInfo3 = ecoModeFeatureSheet.f30431y2;
                eVarArr2[0] = new e(string3, f0.g(featureInfo3 != null ? featureInfo3.getLanPort() : null, "eco"));
                String string4 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_mode);
                FeatureInfo featureInfo4 = ecoModeFeatureSheet.f30431y2;
                if (featureInfo4 != null) {
                    str = featureInfo4.getLanPort();
                }
                eVarArr2[1] = new e(string4, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr2);
                bVar = new r4(ecoModeFeatureSheet, view);
            }
            ecoModeFeatureSheet.b4(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void i4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void j4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void k4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        EcoGuideFeatureFragment.b bVar;
        List list;
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updatePopMenu$lambda$17", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            String str = null;
            if (f0.g(ecoModeFeatureSheet.Y3().S1(), "auto")) {
                SubOptionsInfo subOptions = ecoModeFeatureSheet.Y3().P1().getSubOptions();
                boolean g10 = subOptions != null ? f0.g(subOptions.isSupportLedDim(), Boolean.TRUE) : false;
                f0.o(view, "it");
                if (g10) {
                    e[] eVarArr = new e[2];
                    String string = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_brightness);
                    FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
                    eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getLed() : null, "on"));
                    String string2 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_led_dim_mode);
                    FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
                    if (featureInfo2 != null) {
                        str = featureInfo2.getLed();
                    }
                    eVarArr[1] = new e(string2, f0.g(str, "dim"));
                    list = CollectionsKt__CollectionsKt.M(eVarArr);
                    bVar = new d4(ecoModeFeatureSheet, view);
                } else {
                    e[] eVarArr2 = new e[2];
                    String string3 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_brightness);
                    FeatureInfo featureInfo3 = ecoModeFeatureSheet.f30431y2;
                    eVarArr2[0] = new e(string3, f0.g(featureInfo3 != null ? featureInfo3.getLed() : null, "on"));
                    String string4 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_led_off_mode);
                    FeatureInfo featureInfo4 = ecoModeFeatureSheet.f30431y2;
                    if (featureInfo4 != null) {
                        str = featureInfo4.getLed();
                    }
                    eVarArr2[1] = new e(string4, f0.g(str, "off"));
                    list = CollectionsKt__CollectionsKt.M(eVarArr2);
                    bVar = new o4(ecoModeFeatureSheet, view);
                }
            } else {
                if (ecoModeFeatureSheet.Y3().P1().getSubOptions() != null) {
                    SubOptionsInfo subOptions2 = ecoModeFeatureSheet.Y3().P1().getSubOptions();
                    if (subOptions2 != null ? f0.g(subOptions2.isSupportLedDim(), Boolean.TRUE) : false) {
                        f0.o(view, "it");
                        e[] eVarArr3 = new e[3];
                        String string5 = ecoModeFeatureSheet.getString(c.k.common_on);
                        FeatureInfo featureInfo5 = ecoModeFeatureSheet.f30431y2;
                        eVarArr3[0] = new e(string5, f0.g(featureInfo5 != null ? featureInfo5.getLed() : null, "on"));
                        String string6 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_led_dim);
                        FeatureInfo featureInfo6 = ecoModeFeatureSheet.f30431y2;
                        eVarArr3[1] = new e(string6, f0.g(featureInfo6 != null ? featureInfo6.getLed() : null, "dim"));
                        String string7 = ecoModeFeatureSheet.getString(c.k.common_off);
                        FeatureInfo featureInfo7 = ecoModeFeatureSheet.f30431y2;
                        if (featureInfo7 != null) {
                            str = featureInfo7.getLed();
                        }
                        eVarArr3[2] = new e(string7, f0.g(str, "off"));
                        list = CollectionsKt__CollectionsKt.M(eVarArr3);
                        bVar = new s4(ecoModeFeatureSheet, view);
                    }
                }
                f0.o(view, "it");
                e[] eVarArr4 = new e[2];
                String string8 = ecoModeFeatureSheet.getString(c.k.common_on);
                FeatureInfo featureInfo8 = ecoModeFeatureSheet.f30431y2;
                eVarArr4[0] = new e(string8, f0.g(featureInfo8 != null ? featureInfo8.getLed() : null, "on"));
                String string9 = ecoModeFeatureSheet.getString(c.k.common_off);
                FeatureInfo featureInfo9 = ecoModeFeatureSheet.f30431y2;
                if (featureInfo9 != null) {
                    str = featureInfo9.getLed();
                }
                eVarArr4[1] = new e(string9, f0.g(str, "off"));
                list = CollectionsKt__CollectionsKt.M(eVarArr4);
                bVar = new t4(ecoModeFeatureSheet, view);
            }
            ecoModeFeatureSheet.b4(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void l4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "on" : "dim");
    }

    /* access modifiers changed from: private */
    public static final void m4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void n4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        String str;
        f0.p(ecoModeFeatureSheet, "this$0");
        if (i10 != 0) {
            f0.o(view, "it");
            str = i10 != 1 ? "off" : "dim";
        } else {
            f0.o(view, "it");
            str = "on";
        }
        ecoModeFeatureSheet.Z3(view, str);
    }

    /* access modifiers changed from: private */
    public static final void o4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void p4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        EcoGuideFeatureFragment.b bVar;
        List list;
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updatePopMenu$lambda$5", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            boolean g10 = f0.g(ecoModeFeatureSheet.Y3().S1(), "auto");
            String str = null;
            f0.o(view, "view");
            if (g10) {
                e[] eVarArr = new e[2];
                String string = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_idle_mode);
                FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
                eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getWifiPerformance() : null, "eco"));
                String string2 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_mode);
                FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
                if (featureInfo2 != null) {
                    str = featureInfo2.getWifiPerformance();
                }
                eVarArr[1] = new e(string2, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr);
                bVar = new w4(ecoModeFeatureSheet, view);
            } else {
                e[] eVarArr2 = new e[2];
                String string3 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_minimal_performance);
                FeatureInfo featureInfo3 = ecoModeFeatureSheet.f30431y2;
                eVarArr2[0] = new e(string3, f0.g(featureInfo3 != null ? featureInfo3.getWifiPerformance() : null, "eco"));
                String string4 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_mode);
                FeatureInfo featureInfo4 = ecoModeFeatureSheet.f30431y2;
                if (featureInfo4 != null) {
                    str = featureInfo4.getWifiPerformance();
                }
                eVarArr2[1] = new e(string4, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr2);
                bVar = new x4(ecoModeFeatureSheet, view);
            }
            ecoModeFeatureSheet.b4(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void q4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "view");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void r4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "view");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void s4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updatePopMenu$lambda$7", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoModeFeatureSheet.getString(c.k.common_enabled);
            FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
            String str = null;
            eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getWifi56gPerformance() : null, "normal"));
            String string2 = ecoModeFeatureSheet.getString(c.k.common_disabled);
            FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
            if (featureInfo2 != null) {
                str = featureInfo2.getWifi56gPerformance();
            }
            eVarArr[1] = new e(string2, f0.g(str, "eco"));
            ecoModeFeatureSheet.b4(view, CollectionsKt__CollectionsKt.M(eVarArr), new p4(ecoModeFeatureSheet, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void t4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "normal" : "eco");
    }

    /* access modifiers changed from: private */
    public static final void u4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updatePopMenu$lambda$9", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_minimal_performance);
            FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
            String str = null;
            eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getWanPort() : null, "eco"));
            String string2 = ecoModeFeatureSheet.getString(c.h.mp_ad_eco_normal_mode);
            FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
            if (featureInfo2 != null) {
                str = featureInfo2.getWanPort();
            }
            eVarArr[1] = new e(string2, f0.g(str, "normal"));
            ecoModeFeatureSheet.b4(view, CollectionsKt__CollectionsKt.M(eVarArr), new k4(ecoModeFeatureSheet, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void v4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "eco" : "normal");
    }

    private final void w4() {
        ((j0) Y2()).f33399i.setOnClickListener(new l4(this));
        ((j0) Y2()).f33398h.setOnClickListener(new m4(this));
    }

    /* access modifiers changed from: private */
    public static final void x4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updateVoipUsbMenu$lambda$20", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoModeFeatureSheet.getString(c.k.common_on);
            FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
            String str = null;
            eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getVoip() : null, "on"));
            String string2 = ecoModeFeatureSheet.getString(c.k.common_off);
            FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
            if (featureInfo2 != null) {
                str = featureInfo2.getVoip();
            }
            eVarArr[1] = new e(string2, f0.g(str, "off"));
            ecoModeFeatureSheet.b4(view, CollectionsKt__CollectionsKt.M(eVarArr), new h4(ecoModeFeatureSheet, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void y4(EcoModeFeatureSheet ecoModeFeatureSheet, View view, int i10) {
        f0.p(ecoModeFeatureSheet, "this$0");
        f0.o(view, "it");
        ecoModeFeatureSheet.Z3(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void z4(EcoModeFeatureSheet ecoModeFeatureSheet, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeFeatureSheet", "updateVoipUsbMenu$lambda$22", new Object[]{view}))) {
            f0.p(ecoModeFeatureSheet, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoModeFeatureSheet.getString(c.k.common_on);
            FeatureInfo featureInfo = ecoModeFeatureSheet.f30431y2;
            String str = null;
            eVarArr[0] = new e(string, f0.g(featureInfo != null ? featureInfo.getUsb() : null, "on"));
            String string2 = ecoModeFeatureSheet.getString(c.k.common_off);
            FeatureInfo featureInfo2 = ecoModeFeatureSheet.f30431y2;
            if (featureInfo2 != null) {
                str = featureInfo2.getUsb();
            }
            eVarArr[1] = new e(string2, f0.g(str, "off"));
            ecoModeFeatureSheet.b4(view, CollectionsKt__CollectionsKt.M(eVarArr), new v4(ecoModeFeatureSheet, view));
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_mode_feature));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        D2(getString(Y3().g2(Y3().S1())));
        o2(Integer.valueOf(c.k.common_done));
        h2(Boolean.FALSE);
        V1(new n4(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V3 */
    public j0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        j0 a10 = j0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        f4();
        a4();
        Y3().l1().j(getViewLifecycleOwner(), new i4(new EcoModeFeatureSheet$subscribeViewModel$1(this)));
        SingleLiveEvent2<Boolean> m22 = Y3().m2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        m22.j(viewLifecycleOwner, new j4(new EcoModeFeatureSheet$subscribeViewModel$2(this)));
    }
}
