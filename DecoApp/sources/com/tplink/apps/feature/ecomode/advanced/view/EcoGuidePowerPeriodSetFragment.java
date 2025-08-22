package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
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
import kotlin.LazyThreadSafetyMode;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerPeriodSetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/g0;", "Lkotlin/d1;", "L3", "N3", "M3", "R3", "S3", "T3", "K3", "F3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E3", "L2", "q3", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "J3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/PowerPeriodViewModel;", "y2", "H3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/PowerPeriodViewModel;", "periodViewModel", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "O2", "I3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "syncViewModel", "", "V2", "Ljava/lang/String;", "deviceId", "<init>", "()V", "w3", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuidePowerPeriodSetFragment extends Hilt_EcoGuidePowerPeriodSetFragment<g0> {
    @NotNull
    public static final String E3 = "data_source";
    public static final int E4 = 33;
    public static final int G5 = 36;
    public static final int G6 = 38;
    public static final int M3 = 32;
    public static final int M4 = 34;
    public static final int M5 = 37;
    public static final int P7 = 39;
    public static final int P9 = 41;
    public static final int S4 = 35;
    public static final int S7 = 40;

    /* renamed from: ad  reason: collision with root package name */
    public static final int f30360ad = 4;

    /* renamed from: cc  reason: collision with root package name */
    public static final int f30361cc = 1;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f30362dc = 2;

    /* renamed from: ed  reason: collision with root package name */
    public static final int f30363ed = 5;

    /* renamed from: fd  reason: collision with root package name */
    public static final int f30364fd = 6;

    /* renamed from: gd  reason: collision with root package name */
    public static final int f30365gd = 48;

    /* renamed from: hd  reason: collision with root package name */
    public static final int f30366hd = 5;

    /* renamed from: id  reason: collision with root package name */
    public static final int f30367id = 6;

    /* renamed from: jd  reason: collision with root package name */
    public static final int f30368jd = 7;

    /* renamed from: kd  reason: collision with root package name */
    public static final int f30369kd = 8;

    /* renamed from: ld  reason: collision with root package name */
    private static c f30370ld = null;

    /* renamed from: pc  reason: collision with root package name */
    public static final int f30371pc = 3;

    /* renamed from: sa  reason: collision with root package name */
    public static final int f30372sa = 0;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f30373w3 = new a((u) null);
    @NotNull
    private final p O2;
    @NotNull
    private String V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30374x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f30375y2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\tR\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\tR\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0014\u0010\u001c\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\tR\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001d\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\tR\u0014\u0010\u001f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001f\u0010\tR\u0014\u0010 \u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b \u0010\t¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerPeriodSetFragment$a;", "", "", "dataSource", "", "deviceId", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerPeriodSetFragment;", "a", "ARRAY_MAX_SIZE", "I", "DATA_SOURCE", "Ljava/lang/String;", "INDEX_FRIDAY", "INDEX_MONDAY", "INDEX_SATURDAY", "INDEX_SUNDAY", "INDEX_THURSDAY", "INDEX_TUESDAY", "INDEX_WEDNESDAY", "LIST_COL_SIZE", "LIST_MAX_COL", "LIST_MAX_LINE", "STATE_DAILY", "STATE_FRIDAY", "STATE_MONDAY", "STATE_SATURDAY", "STATE_SUNDAY", "STATE_THURSDAY", "STATE_TUESDAY", "STATE_WEDNESDAY", "STATE_WEEKDAYS", "STATE_WEEKENDS", "SYNC_WEEK_NUM", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ EcoGuidePowerPeriodSetFragment b(a aVar, int i10, String str, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str = null;
            }
            return aVar.a(i10, str);
        }

        @NotNull
        public final EcoGuidePowerPeriodSetFragment a(int i10, @Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("data_source", i10);
            bundle.putString("device_id", str);
            EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment = new EcoGuidePowerPeriodSetFragment();
            ecoGuidePowerPeriodSetFragment.setArguments(bundle);
            return ecoGuidePowerPeriodSetFragment;
        }
    }

    public EcoGuidePowerPeriodSetFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new EcoGuidePowerPeriodSetFragment$special$$inlined$viewModels$default$2(new EcoGuidePowerPeriodSetFragment$special$$inlined$viewModels$default$1(this)));
        this.f30375y2 = FragmentViewModelLazyKt.h(this, n0.d(PowerPeriodViewModel.class), new EcoGuidePowerPeriodSetFragment$special$$inlined$viewModels$default$3(c10), new EcoGuidePowerPeriodSetFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new EcoGuidePowerPeriodSetFragment$special$$inlined$viewModels$default$5(this, c10));
        this.O2 = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$4(this), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new EcoGuidePowerPeriodSetFragment$special$$inlined$activityViewModels$default$6(this));
        this.V2 = "";
    }

    /* access modifiers changed from: private */
    public final void F3() {
        if (J3().L2()) {
            h2(Boolean.valueOf(H3().w() || H3().s() != 0));
        }
    }

    /* access modifiers changed from: private */
    public static final void G3(EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(ecoGuidePowerPeriodSetFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        ecoGuidePowerPeriodSetFragment.K3();
    }

    /* access modifiers changed from: private */
    public final PowerPeriodViewModel H3() {
        return (PowerPeriodViewModel) this.f30375y2.getValue();
    }

    /* access modifiers changed from: private */
    public final EcoTimeSyncViewModel I3() {
        return (EcoTimeSyncViewModel) this.O2.getValue();
    }

    private final EcoModeViewModel J3() {
        return (EcoModeViewModel) this.f30374x2.getValue();
    }

    private final void K3() {
        H3().v();
        J3().N1().n(Boolean.TRUE);
        dismiss();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006b, code lost:
        r0.h(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00aa, code lost:
        r0.g(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ad, code lost:
        H3().B((byte) 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b4, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L3() {
        /*
            r4 = this;
            java.lang.String r0 = r4.V2
            int r0 = r0.length()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x000c
            r0 = r1
            goto L_0x000d
        L_0x000c:
            r0 = r2
        L_0x000d:
            if (r0 == 0) goto L_0x001f
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r4.J3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r3 = r3.P1()
        L_0x001b:
            r0.z(r3)
            goto L_0x0034
        L_0x001f:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r4.J3()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r3 = r3.i1()
            if (r3 == 0) goto L_0x0032
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r3 = r3.getPowerMode()
            goto L_0x001b
        L_0x0032:
            r3 = 0
            goto L_0x001b
        L_0x0034:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            int r0 = r0.l()
            switch(r0) {
                case 32: goto L_0x0097;
                case 33: goto L_0x0083;
                case 34: goto L_0x006f;
                case 35: goto L_0x0067;
                case 36: goto L_0x0061;
                case 37: goto L_0x005b;
                case 38: goto L_0x0055;
                case 39: goto L_0x004f;
                case 40: goto L_0x0049;
                case 41: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            goto L_0x00ad
        L_0x0041:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r0.h(r2)
            goto L_0x00ad
        L_0x0049:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r1 = 6
            goto L_0x006b
        L_0x004f:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r1 = 5
            goto L_0x006b
        L_0x0055:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r1 = 4
            goto L_0x006b
        L_0x005b:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r1 = 3
            goto L_0x006b
        L_0x0061:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r1 = 2
            goto L_0x006b
        L_0x0067:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
        L_0x006b:
            r0.h(r1)
            goto L_0x00ad
        L_0x006f:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r1 = r4.H3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r1.o()
            kotlin.jvm.internal.f0.m(r1)
            java.util.List r1 = r1.getWeekendTime()
            goto L_0x00aa
        L_0x0083:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r1 = r4.H3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r1.o()
            kotlin.jvm.internal.f0.m(r1)
            java.util.List r1 = r1.getWorkdayTime()
            goto L_0x00aa
        L_0x0097:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r1 = r4.H3()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r1.o()
            kotlin.jvm.internal.f0.m(r1)
            java.util.List r1 = r1.getDailyTime()
        L_0x00aa:
            r0.g(r1)
        L_0x00ad:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.PowerPeriodViewModel r0 = r4.H3()
            r0.B(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerPeriodSetFragment.L3():void");
    }

    private final void M3() {
        TPConstraintCardView tPConstraintCardView = ((g0) Y2()).f33344e;
        f0.o(tPConstraintCardView, "viewBinding.syncCv");
        g.g(tPConstraintCardView).r(new EcoGuidePowerPeriodSetFragment$initTalkBack$1(this)).g();
    }

    private final void N3() {
        String str;
        o2(Integer.valueOf(J3().N2() ? c.k.common_done : c.k.common_save));
        PowerPeriodViewModel H3 = H3();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        D2(H3.u(requireContext, H3().l()));
        TPTextView tPTextView = ((g0) Y2()).f33342c;
        if (J3().N2()) {
            PowerPeriodViewModel H32 = H3();
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            str = H32.r(requireContext2);
        } else {
            PowerPeriodViewModel H33 = H3();
            Context requireContext3 = requireContext();
            f0.o(requireContext3, "requireContext()");
            str = H33.m(requireContext3);
        }
        tPTextView.setText(str);
        ((g0) Y2()).f33341b.setOnClickListener(new y0(this));
        ((g0) Y2()).f33344e.setVisibility(J3().G2(H3().l()) ? 0 : 8);
        ((g0) Y2()).f33344e.setOnClickListener(new z0(this));
        ((g0) Y2()).f33343d.setSelectTime(H3().p());
        F3();
        ((g0) Y2()).f33343d.setOnTimeSelectListener(new a1(this));
        S3();
        M3();
    }

    /* access modifiers changed from: private */
    public static final void O3(EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment, View view) {
        if (f30370ld == null) {
            f30370ld = new sb.c();
        }
        if (!f30370ld.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerPeriodSetFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoGuidePowerPeriodSetFragment, "this$0");
            ecoGuidePowerPeriodSetFragment.R3();
        }
    }

    /* access modifiers changed from: private */
    public static final void P3(EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment, View view) {
        if (f30370ld == null) {
            f30370ld = new sb.c();
        }
        if (!f30370ld.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerPeriodSetFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoGuidePowerPeriodSetFragment, "this$0");
            ecoGuidePowerPeriodSetFragment.T3();
        }
    }

    /* access modifiers changed from: private */
    public static final void Q3(EcoGuidePowerPeriodSetFragment ecoGuidePowerPeriodSetFragment, boolean[] zArr) {
        f0.p(ecoGuidePowerPeriodSetFragment, "this$0");
        if (zArr != null) {
            System.arraycopy(zArr, 0, ecoGuidePowerPeriodSetFragment.H3().p(), 0, 48);
        }
        ecoGuidePowerPeriodSetFragment.S3();
        ecoGuidePowerPeriodSetFragment.F3();
    }

    private final void R3() {
        H3().A(J3().Y4(H3().p()));
        ((g0) Y2()).f33343d.setSelectTime(H3().p());
        S3();
        F3();
    }

    private final void S3() {
        int i10;
        Button button;
        if (J3().V2(H3().p())) {
            button = ((g0) Y2()).f33341b;
            i10 = c.k.m6_automation_add_new_task_trigger_deselect_all;
        } else {
            button = ((g0) Y2()).f33341b;
            i10 = c.k.m6_automation_add_new_task_trigger_select_all;
        }
        button.setText(i10);
    }

    private final void T3() {
        EcoGuideAdvancedCustomSyncFragment a10 = EcoGuideAdvancedCustomSyncFragment.f30327y2.a(H3().l());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, EcoGuideAdvancedCustomSyncFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public static final void U3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E3 */
    public g0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        g0 a10 = g0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_guide_power_period_set));
        o2(Integer.valueOf(c.k.common_save));
        V1(new b1(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        String str;
        if (getArguments() != null) {
            H3().x(requireArguments().getInt("data_source"));
            if (J3().z1() != null) {
                str = J3().z1();
                f0.m(str);
            } else {
                str = requireArguments().getString("device_id", "");
                f0.o(str, "{\n                requir…ICE_ID, \"\")\n            }");
            }
            this.V2 = str;
        }
        L3();
        N3();
        I3().i().j(getViewLifecycleOwner(), new c1(new EcoGuidePowerPeriodSetFragment$subscribeViewModel$1(this)));
    }
}
