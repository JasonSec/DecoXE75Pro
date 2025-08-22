package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeSavingPowerPeriodSetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/g0;", "Lkotlin/d1;", "N3", "W3", "M3", "Q3", "U3", "V3", "Y3", "L3", "H3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "G3", "L2", "q3", "", "m", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "K3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/PowerPeriodViewModel;", "y2", "I3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/PowerPeriodViewModel;", "periodViewModel", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "O2", "J3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "syncViewModel", "<init>", "()V", "V2", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeSavingPowerPeriodSetFragment extends Hilt_EcoModeSavingPowerPeriodSetFragment<g0> {
    public static final int E3 = 6;
    private static c M3 = null;
    @NotNull
    public static final a V2 = new a((u) null);

    /* renamed from: w3  reason: collision with root package name */
    public static final int f30435w3 = 48;
    @NotNull
    private final p O2 = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$7(this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$8((gm.a) null, this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$9(this));
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30436x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f30437y2 = FragmentViewModelLazyKt.h(this, n0.d(PowerPeriodViewModel.class), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$4(this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new EcoModeSavingPowerPeriodSetFragment$special$$inlined$activityViewModels$default$6(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeSavingPowerPeriodSetFragment$a;", "", "", "MAX_SIZE", "I", "SYNC_TIME", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public final void H3() {
        h2(Boolean.valueOf(I3().w() || I3().s() != 0));
    }

    /* access modifiers changed from: private */
    public final PowerPeriodViewModel I3() {
        return (PowerPeriodViewModel) this.f30437y2.getValue();
    }

    /* access modifiers changed from: private */
    public final EcoTimeSyncViewModel J3() {
        return (EcoTimeSyncViewModel) this.O2.getValue();
    }

    private final EcoModeViewModel K3() {
        return (EcoModeViewModel) this.f30436x2.getValue();
    }

    private final void L3() {
        K3().s2(I3().k(I3().p()), I3().s());
        dismiss();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00c4, code lost:
        r0.g(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00c7, code lost:
        I3().B((byte) 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00ce, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x008e, code lost:
        r0.i(r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M3() {
        /*
            r4 = this;
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.K3()
            int r0 = r0.Z0()
            r1 = 0
            switch(r0) {
                case 32: goto L_0x00b4;
                case 33: goto L_0x00a3;
                case 34: goto L_0x0092;
                case 35: goto L_0x007d;
                case 36: goto L_0x006b;
                case 37: goto L_0x0059;
                case 38: goto L_0x0047;
                case 39: goto L_0x0035;
                case 40: goto L_0x0023;
                case 41: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x00c7
        L_0x000e:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r0.i(r1, r2)
            goto L_0x00c7
        L_0x0023:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 6
            goto L_0x008e
        L_0x0035:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 5
            goto L_0x008e
        L_0x0047:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 4
            goto L_0x008e
        L_0x0059:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 3
            goto L_0x008e
        L_0x006b:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 2
            goto L_0x008e
        L_0x007d:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getCustomTime()
            r3 = 1
        L_0x008e:
            r0.i(r3, r2)
            goto L_0x00c7
        L_0x0092:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getWeekendTime()
            goto L_0x00c4
        L_0x00a3:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getWorkdayTime()
            goto L_0x00c4
        L_0x00b4:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r4.K3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r2.m1()
            java.util.List r2 = r2.getDailyTime()
        L_0x00c4:
            r0.g(r2)
        L_0x00c7:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.I3()
            r0.B(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeSavingPowerPeriodSetFragment.M3():void");
    }

    private final void N3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_guide_power_period_set));
        o2(Integer.valueOf(c.k.common_done));
        V1(new m5(this));
        H3();
        b2(new n5(this));
    }

    /* access modifiers changed from: private */
    public static final void O3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        ecoModeSavingPowerPeriodSetFragment.L3();
    }

    /* access modifiers changed from: private */
    public static final void P3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        ecoModeSavingPowerPeriodSetFragment.m();
    }

    private final void Q3() {
        PowerPeriodViewModel I3 = I3();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        D2(I3.u(requireContext, K3().Z0()));
        TPTextView tPTextView = ((g0) Y2()).f33342c;
        PowerPeriodViewModel I32 = I3();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPTextView.setText(I32.q(requireContext2, K3().Z0()));
        ((g0) Y2()).f33341b.setOnClickListener(new j5(this));
        ((g0) Y2()).f33344e.setVisibility(K3().F2() ? 0 : 8);
        ((g0) Y2()).f33344e.setOnClickListener(new k5(this));
        ((g0) Y2()).f33343d.setSelectTime(I3().p());
        ((g0) Y2()).f33343d.setOnTimeSelectListener(new l5(this));
        V3();
        TPConstraintCardView tPConstraintCardView = ((g0) Y2()).f33344e;
        f0.o(tPConstraintCardView, "viewBinding.syncCv");
        g.g(tPConstraintCardView).r(new EcoModeSavingPowerPeriodSetFragment$initView$4(this)).g();
    }

    /* access modifiers changed from: private */
    public static final void R3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSavingPowerPeriodSetFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
            ecoModeSavingPowerPeriodSetFragment.U3();
        }
    }

    /* access modifiers changed from: private */
    public static final void S3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSavingPowerPeriodSetFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
            ecoModeSavingPowerPeriodSetFragment.Y3();
        }
    }

    /* access modifiers changed from: private */
    public static final void T3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, boolean[] zArr) {
        f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
        if (zArr != null) {
            System.arraycopy(zArr, 0, ecoModeSavingPowerPeriodSetFragment.I3().p(), 0, 48);
        }
        ecoModeSavingPowerPeriodSetFragment.V3();
        ecoModeSavingPowerPeriodSetFragment.H3();
    }

    private final void U3() {
        I3().A(K3().Y4(I3().p()));
        ((g0) Y2()).f33343d.setSelectTime(I3().p());
        V3();
        H3();
    }

    private final void V3() {
        int i10;
        Button button;
        if (K3().V2(I3().p())) {
            button = ((g0) Y2()).f33341b;
            i10 = c.k.m6_automation_add_new_task_trigger_deselect_all;
        } else {
            button = ((g0) Y2()).f33341b;
            i10 = c.k.m6_automation_add_new_task_trigger_select_all;
        }
        button.setText(i10);
    }

    private final void W3() {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).r(c.h.mp_ad_discard, new i5(this)).B(c.h.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).m(c.h.mp_ad_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void X3(EcoModeSavingPowerPeriodSetFragment ecoModeSavingPowerPeriodSetFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeSavingPowerPeriodSetFragment, "this$0");
        ecoModeSavingPowerPeriodSetFragment.dismiss();
    }

    private final void Y3() {
        EcoGuideAdvancedCustomSyncFragment a10 = EcoGuideAdvancedCustomSyncFragment.f30327y2.a(K3().Z0());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, EcoGuideAdvancedCustomSyncFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public static final void Z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G3 */
    public g0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        g0 a10 = g0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        N3();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (!I3().w()) {
            return super.m();
        }
        W3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        M3();
        Q3();
        J3().i().j(getViewLifecycleOwner(), new h5(new EcoModeSavingPowerPeriodSetFragment$subscribeViewModel$1(this)));
    }
}
