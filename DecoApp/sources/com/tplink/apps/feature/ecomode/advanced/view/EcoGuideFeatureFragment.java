package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b%\u0010&J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J&\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0007H\u0002J\b\u0010\u0016\u001a\u00020\u0007H\u0002J$\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006*"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/k;", "Landroid/view/View;", "view", "", "type", "Lkotlin/d1;", "Z1", "b2", "a2", "Y1", "j2", "", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/e;", "list", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment$b;", "listener", "e2", "k2", "V1", "W1", "A2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "U1", "l1", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "X1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "p", "a", "b", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideFeatureFragment extends Hilt_EcoGuideFeatureFragment<k> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f30338p = new a((u) null);

    /* renamed from: q  reason: collision with root package name */
    private static c f30339q;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30340o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuideFeatureFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideFeatureFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideFeatureFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment$a;", "", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment;", "a", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideFeatureFragment a() {
            return new EcoGuideFeatureFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment$b;", "", "", "position", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i10);
    }

    private final void A2() {
        SubOptionsInfo subOptions = X1().P1().getSubOptions();
        boolean z10 = false;
        if (subOptions != null ? f0.g(subOptions.isSupportVoip(), Boolean.TRUE) : false) {
            ((k) N0()).f33412h.setOnClickListener(new r(this));
        }
        SubOptionsInfo subOptions2 = X1().P1().getSubOptions();
        if (subOptions2 != null) {
            z10 = f0.g(subOptions2.isSupportUsb(), Boolean.TRUE);
        }
        if (z10) {
            ((k) N0()).f33411g.setOnClickListener(new s(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void B2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updateVoipUsbMenu$lambda$22", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoGuideFeatureFragment.getString(c.k.common_on);
            SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            String str = null;
            eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getVoip() : null, "on"));
            String string2 = ecoGuideFeatureFragment.getString(c.k.common_off);
            SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            if (subOptions2 != null) {
                str = subOptions2.getVoip();
            }
            eVarArr[1] = new e(string2, f0.g(str, "off"));
            ecoGuideFeatureFragment.e2(view, CollectionsKt__CollectionsKt.M(eVarArr), new q(ecoGuideFeatureFragment, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void C2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void D2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updateVoipUsbMenu$lambda$24", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoGuideFeatureFragment.getString(c.k.common_on);
            SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            String str = null;
            eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getUsb() : null, "on"));
            String string2 = ecoGuideFeatureFragment.getString(c.k.common_off);
            SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            if (subOptions2 != null) {
                str = subOptions2.getUsb();
            }
            eVarArr[1] = new e(string2, f0.g(str, "off"));
            ecoGuideFeatureFragment.e2(view, CollectionsKt__CollectionsKt.M(eVarArr), new k(ecoGuideFeatureFragment, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void E2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "on" : "off");
    }

    public static final /* synthetic */ k R1(EcoGuideFeatureFragment ecoGuideFeatureFragment) {
        return (k) ecoGuideFeatureFragment.N0();
    }

    private final void V1() {
        ((k) N0()).f33414j.setClickable(false);
        ((k) N0()).f33408d.setClickable(false);
        ((k) N0()).f33413i.setClickable(false);
        ((k) N0()).f33409e.setClickable(false);
        ((k) N0()).f33410f.setClickable(false);
    }

    private final void W1() {
        ((k) N0()).f33414j.setClickable(true);
        ((k) N0()).f33408d.setClickable(true);
        ((k) N0()).f33413i.setClickable(true);
        ((k) N0()).f33409e.setClickable(true);
        ((k) N0()).f33410f.setClickable(true);
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel X1() {
        return (EcoModeViewModel) this.f30340o.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Y1() {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33406b
            java.lang.String r1 = "viewBinding.cvFeature1"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.getVisibility()
            r2 = 1
            r3 = 0
            r4 = 8
            if (r0 != r4) goto L_0x0019
            r0 = r2
            goto L_0x001a
        L_0x0019:
            r0 = r3
        L_0x001a:
            if (r0 == 0) goto L_0x0060
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33416l
            int r1 = com.tplink.apps.design.c.f.mp_svg_arrow_down
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r3, r1, r3)
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33406b
            r0.setVisibility(r3)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r5.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "auto"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0054
        L_0x0048:
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            r0.setVisibility(r4)
            goto L_0x008e
        L_0x0054:
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            r0.setVisibility(r3)
            goto L_0x008e
        L_0x0060:
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33406b
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r2 = r3
        L_0x0073:
            if (r2 == 0) goto L_0x008e
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33416l
            int r1 = com.tplink.apps.design.c.f.mp_svg_arrow_end
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r3, r1, r3)
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33406b
            r0.setVisibility(r4)
            goto L_0x0048
        L_0x008e:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r5.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00a7
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            goto L_0x00a8
        L_0x00a7:
            r0 = r3
        L_0x00a8:
            if (r0 != 0) goto L_0x00cf
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r5.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00c2
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r0, r1)
        L_0x00c2:
            if (r3 != 0) goto L_0x00cf
            t1.c r0 = r5.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            r0.setVisibility(r4)
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment.Y1():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Z1(android.view.View r4, java.lang.String r5) {
        /*
            r3 = this;
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33414j
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            java.lang.String r1 = "auto"
            java.lang.String r2 = "requireContext()"
            if (r0 == 0) goto L_0x006e
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x0021
            goto L_0x0024
        L_0x0021:
            r4.setWifiPerformance(r5)
        L_0x0024:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x0052
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33414j
        L_0x003e:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.X1()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.u1(r1, r5)
            goto L_0x00a9
        L_0x0052:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33414j
        L_0x005a:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.X1()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.A1(r1, r5)
            goto L_0x00a9
        L_0x006e:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00ae
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x008b
            goto L_0x008e
        L_0x008b:
            r4.setWifi56gPerformance(r5)
        L_0x008e:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33408d
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.X1()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.o1(r1, r5)
        L_0x00a9:
            r4.setText(r5)
            goto L_0x01db
        L_0x00ae:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x00d7
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x00cb
            goto L_0x00ce
        L_0x00cb:
            r4.setWanPort(r5)
        L_0x00ce:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33413i
            goto L_0x005a
        L_0x00d7:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33409e
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x011d
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x00f4
            goto L_0x00f7
        L_0x00f4:
            r4.setLanPort(r5)
        L_0x00f7:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x0113
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33409e
            goto L_0x003e
        L_0x0113:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33409e
            goto L_0x005a
        L_0x011d:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33410f
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x0175
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x013a
            goto L_0x013d
        L_0x013a:
            r4.setLed(r5)
        L_0x013d:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r1)
            if (r4 == 0) goto L_0x016c
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33410f
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.X1()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.x1(r1, r5)
            goto L_0x00a9
        L_0x016c:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33410f
            goto L_0x019d
        L_0x0175:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33412h
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 == 0) goto L_0x01b2
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x0192
            goto L_0x0195
        L_0x0192:
            r4.setVoip(r5)
        L_0x0195:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33412h
        L_0x019d:
            android.widget.TextView r4 = r4.getContent()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r3.X1()
            android.content.Context r1 = r3.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            java.lang.String r5 = r0.M1(r1, r5)
            goto L_0x00a9
        L_0x01b2:
            t1.c r0 = r3.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33411g
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 == 0) goto L_0x01db
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r4 = r4.getSubOptions()
            if (r4 != 0) goto L_0x01cf
            goto L_0x01d2
        L_0x01cf:
            r4.setUsb(r5)
        L_0x01d2:
            t1.c r4 = r3.N0()
            j7.k r4 = (j7.k) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f33411g
            goto L_0x019d
        L_0x01db:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
            java.lang.String r4 = r4.getType()
            java.lang.String r5 = "standby"
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x01f3
            r3.V1()
            goto L_0x01f9
        L_0x01f3:
            r3.W1()
            r3.k2()
        L_0x01f9:
            r3.A2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment.Z1(android.view.View, java.lang.String):void");
    }

    private final void a2() {
        TextView textView = ((k) N0()).f33416l;
        f0.o(textView, "viewBinding.tvAdv");
        g.g(textView).r(new EcoGuideFeatureFragment$initAccessibility$1(this)).h(new EcoGuideFeatureFragment$initAccessibility$2(this)).g();
    }

    private final void b2() {
        ((k) N0()).f33416l.setOnClickListener(new z(this));
        ((k) N0()).f33415k.setOnClickListener(new a0(this));
        a2();
    }

    /* access modifiers changed from: private */
    public static final void c2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            ecoGuideFeatureFragment.Y1();
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            if (f0.g(ecoGuideFeatureFragment.X1().P1().getType(), "auto")) {
                ((k) ecoGuideFeatureFragment.N0()).f33415k.setInProgress(true);
                SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String wifiPerformance = subOptions != null ? subOptions.getWifiPerformance() : null;
                SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String wifi56gPerformance = subOptions2 != null ? subOptions2.getWifi56gPerformance() : null;
                SubOptionsInfo subOptions3 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String wanPort = subOptions3 != null ? subOptions3.getWanPort() : null;
                SubOptionsInfo subOptions4 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String lanPort = subOptions4 != null ? subOptions4.getLanPort() : null;
                SubOptionsInfo subOptions5 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String led = subOptions5 != null ? subOptions5.getLed() : null;
                SubOptionsInfo subOptions6 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                String voip = subOptions6 != null ? subOptions6.getVoip() : null;
                SubOptionsInfo subOptions7 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                ecoGuideFeatureFragment.X1().P3("auto", new FeatureInfo(wifiPerformance, wifi56gPerformance, wanPort, lanPort, led, voip, subOptions7 != null ? subOptions7.getUsb() : null));
                return;
            }
            ecoGuideFeatureFragment.X1().t1().n(2);
        }
    }

    private final void e2(View view, List<e> list, b bVar) {
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        tPListPopupWindow.k(new PopMenuHookAdapter(context2, list)).o(new e0(bVar)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void f2(b bVar, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(bVar, "$listener");
        bVar.a(i10);
    }

    /* access modifiers changed from: private */
    public static final void g2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x033e  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x035d  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0362  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0386  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x03ce  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x03ed  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x03f2  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0411  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j2() {
        /*
            r7 = this;
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33416l
            int r1 = com.tplink.apps.design.c.f.mp_svg_arrow_end
            r2 = 0
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r2, r2, r1, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33406b
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            r0.setVisibility(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33415k
            r0.setInProgress(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x004a
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x004b
        L_0x004a:
            r0 = r2
        L_0x004b:
            r3 = 1
            if (r0 == 0) goto L_0x00b3
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33412h
            r0.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0072
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x0073
        L_0x0072:
            r0 = r2
        L_0x0073:
            if (r0 == 0) goto L_0x0097
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_two_mode_tip
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_voip
            java.lang.String r6 = r7.getString(r6)
            r5[r2] = r6
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_usb
            java.lang.String r6 = r7.getString(r6)
            r5[r3] = r6
            java.lang.String r4 = r7.getString(r4, r5)
            goto L_0x00af
        L_0x0097:
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_one_mode_tip
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_voip
            java.lang.String r6 = r7.getString(r6)
            r5[r2] = r6
            java.lang.String r4 = r7.getString(r4, r5)
        L_0x00af:
            r0.setText(r4)
            goto L_0x00be
        L_0x00b3:
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33412h
            r0.setVisibility(r1)
        L_0x00be:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00d7
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x00d8
        L_0x00d7:
            r0 = r2
        L_0x00d8:
            if (r0 == 0) goto L_0x011d
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33411g
            r0.setVisibility(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00fe
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x00ff
        L_0x00fe:
            r0 = r2
        L_0x00ff:
            if (r0 != 0) goto L_0x0133
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33419o
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_custom_one_mode_tip
            java.lang.Object[] r3 = new java.lang.Object[r3]
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_feature_usb
            java.lang.String r5 = r7.getString(r5)
            r3[r2] = r5
            java.lang.String r3 = r7.getString(r4, r3)
            r0.setText(r3)
            goto L_0x0133
        L_0x011d:
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33412h
            r0.K(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33411g
            r0.setVisibility(r1)
        L_0x0133:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x014c
            java.lang.Boolean r0 = r0.isSupportVoip()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x014d
        L_0x014c:
            r0 = r2
        L_0x014d:
            if (r0 == 0) goto L_0x0177
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0168
            java.lang.Boolean r0 = r0.isSupportUsb()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            goto L_0x0169
        L_0x0168:
            r0 = r2
        L_0x0169:
            if (r0 == 0) goto L_0x0177
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33416l
            r0.setVisibility(r1)
            goto L_0x0182
        L_0x0177:
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33416l
            r0.setVisibility(r2)
        L_0x0182:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getType()
            java.lang.String r3 = "standby"
            if (r0 == 0) goto L_0x0294
            int r4 = r0.hashCode()
            r5 = -1897319763(0xffffffff8ee932ad, float:-5.7487734E-30)
            if (r4 == r5) goto L_0x0239
            r5 = -1349088399(0xffffffffaf968b71, float:-2.738392E-10)
            if (r4 == r5) goto L_0x0204
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r4 == r2) goto L_0x01a7
            goto L_0x0294
        L_0x01a7:
            java.lang.String r2 = "auto"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x01b1
            goto L_0x0294
        L_0x01b1:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.S0()
            r0.X4(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.text.TPTextView r0 = r0.f33417m
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_smart
            java.lang.String r2 = r7.getString(r2)
            r0.setText(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33418n
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_smart_info
            java.lang.String r2 = r7.getString(r2)
            r0.setText(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            r0.setVisibility(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            r0.setVisibility(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33415k
            int r1 = com.tplink.apps.design.c.k.common_confirm
            goto L_0x0291
        L_0x0204:
            java.lang.String r1 = "custom"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x020e
            goto L_0x0294
        L_0x020e:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r1 = r1.Y0()
            r0.X4(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.text.TPTextView r0 = r0.f33417m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_custom
            java.lang.String r1 = r7.getString(r1)
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33418n
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_custom_info
            goto L_0x026a
        L_0x0239:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0240
            goto L_0x0294
        L_0x0240:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r1 = r1.e2()
            r0.X4(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.text.TPTextView r0 = r0.f33417m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby
            java.lang.String r1 = r7.getString(r1)
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            android.widget.TextView r0 = r0.f33418n
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_standby_info
        L_0x026a:
            java.lang.String r1 = r7.getString(r1)
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            r0.setVisibility(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            r0.setVisibility(r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33415k
            int r1 = com.tplink.apps.design.c.k.common_next
        L_0x0291:
            r0.setDefaultText((int) r1)
        L_0x0294:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            r1 = 0
            if (r0 == 0) goto L_0x02df
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33414j
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33409e
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33410f
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            goto L_0x031b
        L_0x02df:
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33414j
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_ic_pop_menu
            r0.setEndIcon((int) r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            r0.setEndIcon((int) r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            r0.setEndIcon((int) r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33409e
            r0.setEndIcon((int) r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33410f
            r0.setEndIcon((int) r2)
            r7.k2()
        L_0x031b:
            r7.A2()
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33414j
            java.lang.String r2 = "viewBinding.itemWifiPerformance"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x033e
            java.lang.String r2 = r2.getWifiPerformance()
            goto L_0x033f
        L_0x033e:
            r2 = r1
        L_0x033f:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33408d
            java.lang.String r2 = "viewBinding.item56gNetwork"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0362
            java.lang.String r2 = r2.getWifi56gPerformance()
            goto L_0x0363
        L_0x0362:
            r2 = r1
        L_0x0363:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33413i
            java.lang.String r2 = "viewBinding.itemWanPort"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0386
            java.lang.String r2 = r2.getWanPort()
            goto L_0x0387
        L_0x0386:
            r2 = r1
        L_0x0387:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33409e
            java.lang.String r2 = "viewBinding.itemLanPort"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x03aa
            java.lang.String r2 = r2.getLanPort()
            goto L_0x03ab
        L_0x03aa:
            r2 = r1
        L_0x03ab:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33410f
            java.lang.String r2 = "viewBinding.itemLed"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x03ce
            java.lang.String r2 = r2.getLed()
            goto L_0x03cf
        L_0x03ce:
            r2 = r1
        L_0x03cf:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33412h
            java.lang.String r2 = "viewBinding.itemVoip"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x03f2
            java.lang.String r2 = r2.getVoip()
            goto L_0x03f3
        L_0x03f2:
            r2 = r1
        L_0x03f3:
            r7.Z1(r0, r2)
            t1.c r0 = r7.N0()
            j7.k r0 = (j7.k) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33411g
            java.lang.String r2 = "viewBinding.itemUsb"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r7.X1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.P1()
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0415
            java.lang.String r1 = r2.getUsb()
        L_0x0415:
            r7.Z1(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment.j2():void");
    }

    private final void k2() {
        ((k) N0()).f33414j.setOnClickListener(new t(this));
        ((k) N0()).f33408d.setOnClickListener(new u(this));
        ((k) N0()).f33413i.setOnClickListener(new w(this));
        ((k) N0()).f33409e.setOnClickListener(new x(this));
        ((k) N0()).f33410f.setOnClickListener(new y(this));
    }

    /* access modifiers changed from: private */
    public static final void l2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updatePopMenu$lambda$10", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoGuideFeatureFragment.getString(c.k.common_enabled);
            SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            String str = null;
            eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getWifi56gPerformance() : null, "normal"));
            String string2 = ecoGuideFeatureFragment.getString(c.k.common_disabled);
            SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            if (subOptions2 != null) {
                str = subOptions2.getWifi56gPerformance();
            }
            eVarArr[1] = new e(string2, f0.g(str, "eco"));
            ecoGuideFeatureFragment.e2(view, CollectionsKt__CollectionsKt.M(eVarArr), new p(ecoGuideFeatureFragment, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void m2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "normal" : "eco");
    }

    /* access modifiers changed from: private */
    public static final void n2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updatePopMenu$lambda$12", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            f0.o(view, "it");
            e[] eVarArr = new e[2];
            String string = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_minimal_performance);
            SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            String str = null;
            eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getWanPort() : null, "eco"));
            String string2 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_mode);
            SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
            if (subOptions2 != null) {
                str = subOptions2.getWanPort();
            }
            eVarArr[1] = new e(string2, f0.g(str, "normal"));
            ecoGuideFeatureFragment.e2(view, CollectionsKt__CollectionsKt.M(eVarArr), new m(ecoGuideFeatureFragment, view));
        }
    }

    /* access modifiers changed from: private */
    public static final void o2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void p2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        b bVar;
        List list;
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updatePopMenu$lambda$15", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            boolean g10 = f0.g(ecoGuideFeatureFragment.X1().P1().getType(), "auto");
            String str = null;
            f0.o(view, "it");
            if (g10) {
                e[] eVarArr = new e[2];
                String string = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_idle_mode);
                SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getLanPort() : null, "eco"));
                String string2 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_mode);
                SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                if (subOptions2 != null) {
                    str = subOptions2.getLanPort();
                }
                eVarArr[1] = new e(string2, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr);
                bVar = new f0(ecoGuideFeatureFragment, view);
            } else {
                e[] eVarArr2 = new e[2];
                String string3 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_minimal_performance);
                SubOptionsInfo subOptions3 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                eVarArr2[0] = new e(string3, f0.g(subOptions3 != null ? subOptions3.getLanPort() : null, "eco"));
                String string4 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_mode);
                SubOptionsInfo subOptions4 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                if (subOptions4 != null) {
                    str = subOptions4.getLanPort();
                }
                eVarArr2[1] = new e(string4, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr2);
                bVar = new g0(ecoGuideFeatureFragment, view);
            }
            ecoGuideFeatureFragment.e2(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void r2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void s2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        b bVar;
        List list;
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updatePopMenu$lambda$20", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            String str = null;
            if (f0.g(ecoGuideFeatureFragment.X1().P1().getType(), "auto")) {
                SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                boolean g10 = subOptions != null ? f0.g(subOptions.isSupportLedDim(), Boolean.TRUE) : false;
                f0.o(view, "it");
                if (g10) {
                    e[] eVarArr = new e[2];
                    String string = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_brightness);
                    SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                    eVarArr[0] = new e(string, f0.g(subOptions2 != null ? subOptions2.getLed() : null, "on"));
                    String string2 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_led_dim_mode);
                    SubOptionsInfo subOptions3 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                    if (subOptions3 != null) {
                        str = subOptions3.getLed();
                    }
                    eVarArr[1] = new e(string2, f0.g(str, "dim"));
                    list = CollectionsKt__CollectionsKt.M(eVarArr);
                    bVar = new v(ecoGuideFeatureFragment, view);
                } else {
                    e[] eVarArr2 = new e[2];
                    String string3 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_brightness);
                    SubOptionsInfo subOptions4 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                    eVarArr2[0] = new e(string3, f0.g(subOptions4 != null ? subOptions4.getLed() : null, "on"));
                    String string4 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_led_off_mode);
                    SubOptionsInfo subOptions5 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                    if (subOptions5 != null) {
                        str = subOptions5.getLed();
                    }
                    eVarArr2[1] = new e(string4, f0.g(str, "off"));
                    list = CollectionsKt__CollectionsKt.M(eVarArr2);
                    bVar = new b0(ecoGuideFeatureFragment, view);
                }
            } else {
                if (ecoGuideFeatureFragment.X1().P1().getSubOptions() != null) {
                    SubOptionsInfo subOptions6 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                    if (subOptions6 != null ? f0.g(subOptions6.isSupportLedDim(), Boolean.TRUE) : false) {
                        f0.o(view, "it");
                        e[] eVarArr3 = new e[3];
                        String string5 = ecoGuideFeatureFragment.getString(c.k.common_on);
                        SubOptionsInfo subOptions7 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                        eVarArr3[0] = new e(string5, f0.g(subOptions7 != null ? subOptions7.getLed() : null, "on"));
                        String string6 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_led_dim);
                        SubOptionsInfo subOptions8 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                        eVarArr3[1] = new e(string6, f0.g(subOptions8 != null ? subOptions8.getLed() : null, "dim"));
                        String string7 = ecoGuideFeatureFragment.getString(c.k.common_off);
                        SubOptionsInfo subOptions9 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                        if (subOptions9 != null) {
                            str = subOptions9.getLed();
                        }
                        eVarArr3[2] = new e(string7, f0.g(str, "off"));
                        list = CollectionsKt__CollectionsKt.M(eVarArr3);
                        bVar = new c0(ecoGuideFeatureFragment, view);
                    }
                }
                f0.o(view, "it");
                e[] eVarArr4 = new e[2];
                String string8 = ecoGuideFeatureFragment.getString(c.k.common_on);
                SubOptionsInfo subOptions10 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                eVarArr4[0] = new e(string8, f0.g(subOptions10 != null ? subOptions10.getLed() : null, "on"));
                String string9 = ecoGuideFeatureFragment.getString(c.k.common_off);
                SubOptionsInfo subOptions11 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                if (subOptions11 != null) {
                    str = subOptions11.getLed();
                }
                eVarArr4[1] = new e(string9, f0.g(str, "off"));
                list = CollectionsKt__CollectionsKt.M(eVarArr4);
                bVar = new d0(ecoGuideFeatureFragment, view);
            }
            ecoGuideFeatureFragment.e2(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "on" : "dim");
    }

    /* access modifiers changed from: private */
    public static final void u2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void v2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        String str;
        f0.p(ecoGuideFeatureFragment, "this$0");
        if (i10 != 0) {
            f0.o(view, "it");
            str = i10 != 1 ? "off" : "dim";
        } else {
            f0.o(view, "it");
            str = "on";
        }
        ecoGuideFeatureFragment.Z1(view, str);
    }

    /* access modifiers changed from: private */
    public static final void w2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "it");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "on" : "off");
    }

    /* access modifiers changed from: private */
    public static final void x2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view) {
        b bVar;
        List list;
        if (f30339q == null) {
            f30339q = new sb.c();
        }
        if (!f30339q.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideFeatureFragment", "updatePopMenu$lambda$8", new Object[]{view}))) {
            f0.p(ecoGuideFeatureFragment, "this$0");
            boolean g10 = f0.g(ecoGuideFeatureFragment.X1().P1().getType(), "auto");
            String str = null;
            f0.o(view, "view");
            if (g10) {
                e[] eVarArr = new e[2];
                String string = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_idle_mode);
                SubOptionsInfo subOptions = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                eVarArr[0] = new e(string, f0.g(subOptions != null ? subOptions.getWifiPerformance() : null, "eco"));
                String string2 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_mode);
                SubOptionsInfo subOptions2 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                if (subOptions2 != null) {
                    str = subOptions2.getWifiPerformance();
                }
                eVarArr[1] = new e(string2, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr);
                bVar = new n(ecoGuideFeatureFragment, view);
            } else {
                e[] eVarArr2 = new e[2];
                String string3 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_minimal_performance);
                SubOptionsInfo subOptions3 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                eVarArr2[0] = new e(string3, f0.g(subOptions3 != null ? subOptions3.getWifiPerformance() : null, "eco"));
                String string4 = ecoGuideFeatureFragment.getString(c.h.mp_ad_eco_normal_mode);
                SubOptionsInfo subOptions4 = ecoGuideFeatureFragment.X1().P1().getSubOptions();
                if (subOptions4 != null) {
                    str = subOptions4.getWifiPerformance();
                }
                eVarArr2[1] = new e(string4, f0.g(str, "normal"));
                list = CollectionsKt__CollectionsKt.M(eVarArr2);
                bVar = new o(ecoGuideFeatureFragment, view);
            }
            ecoGuideFeatureFragment.e2(view, list, bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void y2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "view");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: private */
    public static final void z2(EcoGuideFeatureFragment ecoGuideFeatureFragment, View view, int i10) {
        f0.p(ecoGuideFeatureFragment, "this$0");
        f0.o(view, "view");
        ecoGuideFeatureFragment.Z1(view, i10 == 0 ? "eco" : "normal");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U1 */
    public k q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k d10 = k.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        j2();
        b2();
        SingleLiveEvent2<Boolean> l22 = X1().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new h0(new EcoGuideFeatureFragment$subscribeViewModel$1(this)));
        SingleLiveEvent2<Boolean> U1 = X1().U1();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        U1.j(viewLifecycleOwner2, new i0(new EcoGuideFeatureFragment$subscribeViewModel$2(this)));
        X1().l1().j(getViewLifecycleOwner(), new l(new EcoGuideFeatureFragment$subscribeViewModel$3(this)));
    }
}
