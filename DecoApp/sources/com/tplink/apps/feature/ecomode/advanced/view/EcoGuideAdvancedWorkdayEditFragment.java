package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import j7.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import uk.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedWorkdayEditFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/i;", "Lkotlin/d1;", "E3", "F3", "G3", "I3", "", "", "selectedDays", "A3", "C3", "Landroid/widget/CheckBox;", "checkBox", "D3", "B3", "Landroid/os/Bundle;", "savedInstanceState", "q3", "Landroid/view/View;", "container", "y3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "x2", "Lkotlin/p;", "z3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "syncViewModel", "<init>", "()V", "y2", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideAdvancedWorkdayEditFragment extends Hilt_EcoGuideAdvancedWorkdayEditFragment<i> {
    private static final int E3 = 2;
    private static final int E4 = 4;
    private static c G5 = null;
    private static final int M3 = 3;
    private static final int M4 = 5;
    @NotNull
    private static final String O2 = "configure_day";
    private static final int S4 = 6;
    private static final int V2 = 0;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f30330w3 = 1;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f30331y2 = new a((u) null);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30332x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoGuideAdvancedWorkdayEditFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideAdvancedWorkdayEditFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideAdvancedWorkdayEditFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedWorkdayEditFragment$a;", "", "", "workday", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedWorkdayEditFragment;", "a", "", "CONFIGURE_DAY", "Ljava/lang/String;", "", "INDEX_FRIDAY", "I", "INDEX_MONDAY", "INDEX_SATURDAY", "INDEX_SUNDAY", "INDEX_THURSDAY", "INDEX_TUESDAY", "INDEX_WEDNESDAY", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideAdvancedWorkdayEditFragment a(byte b10) {
            Bundle bundle = new Bundle();
            bundle.putByte(EcoGuideAdvancedWorkdayEditFragment.O2, b10);
            EcoGuideAdvancedWorkdayEditFragment ecoGuideAdvancedWorkdayEditFragment = new EcoGuideAdvancedWorkdayEditFragment();
            ecoGuideAdvancedWorkdayEditFragment.setArguments(bundle);
            return ecoGuideAdvancedWorkdayEditFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedWorkdayEditFragment$b", "Luk/d;", "", "", "selectedDays", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoGuideAdvancedWorkdayEditFragment f30333a;

        b(EcoGuideAdvancedWorkdayEditFragment ecoGuideAdvancedWorkdayEditFragment) {
            this.f30333a = ecoGuideAdvancedWorkdayEditFragment;
        }

        public void a(@NotNull List<Integer> list) {
            f0.p(list, "selectedDays");
            this.f30333a.A3(list);
        }
    }

    /* access modifiers changed from: private */
    public final void A3(List<Integer> list) {
        z3().z(list.contains(1), 1);
        z3().z(list.contains(2), 2);
        z3().z(list.contains(3), 3);
        z3().z(list.contains(4), 4);
        z3().z(list.contains(5), 5);
        z3().z(list.contains(6), 6);
        z3().z(list.contains(7), 0);
    }

    private final void B3() {
        z3().r();
        dismiss();
    }

    private final void C3() {
        CheckBox N = ((i) Y2()).f33372e.N(1);
        if (N != null) {
            D3(N);
        }
        CheckBox N2 = ((i) Y2()).f33372e.N(2);
        if (N2 != null) {
            D3(N2);
        }
        CheckBox N3 = ((i) Y2()).f33372e.N(3);
        if (N3 != null) {
            D3(N3);
        }
        CheckBox N4 = ((i) Y2()).f33372e.N(4);
        if (N4 != null) {
            D3(N4);
        }
        CheckBox N5 = ((i) Y2()).f33372e.N(5);
        if (N5 != null) {
            D3(N5);
        }
        CheckBox N6 = ((i) Y2()).f33372e.N(6);
        if (N6 != null) {
            D3(N6);
        }
        CheckBox N7 = ((i) Y2()).f33372e.N(7);
        if (N7 != null) {
            D3(N7);
        }
    }

    private final void D3(CheckBox checkBox) {
        g.g(checkBox).g().h(new EcoGuideAdvancedWorkdayEditFragment$initCheckBoxAccessibility$1(checkBox, this)).i(new EcoGuideAdvancedWorkdayEditFragment$initCheckBoxAccessibility$2(checkBox));
    }

    private final void E3() {
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null && arguments.containsKey(O2)) {
            z10 = true;
        }
        if (z10) {
            z3().w(requireArguments().getByte(O2));
        }
    }

    private final void F3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_date));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        r2(bool);
        g2(Integer.valueOf(c.k.common_close));
        TPTopBar W0 = W0();
        MaterialButton startOptionView = W0 != null ? W0.getStartOptionView() : null;
        if (startOptionView != null) {
            startOptionView.setImportantForAccessibility(2);
        }
        S1(Integer.valueOf(c.f.mp_ad_fragment_eco_guide_advanced_workday_edit));
    }

    private final void G3() {
        I3();
        if (z3().j() < 0) {
            z3().w(z3().n());
        }
        i iVar = (i) Y2();
        ArrayList arrayList = new ArrayList();
        if (z3().t(1)) {
            arrayList.add(1);
        }
        if (z3().t(2)) {
            arrayList.add(2);
        }
        if (z3().t(3)) {
            arrayList.add(3);
        }
        if (z3().t(4)) {
            arrayList.add(4);
        }
        if (z3().t(5)) {
            arrayList.add(5);
        }
        if (z3().t(6)) {
            arrayList.add(6);
        }
        if (z3().t(0)) {
            arrayList.add(7);
        }
        ((i) Y2()).f33372e.setSelectedDay(arrayList);
        ((i) Y2()).f33372e.setOnDaySelectedListener(new b(this));
        ((i) Y2()).f33370c.setOnClickListener(new c(this));
        C3();
    }

    /* access modifiers changed from: private */
    public static final void H3(EcoGuideAdvancedWorkdayEditFragment ecoGuideAdvancedWorkdayEditFragment, View view) {
        if (G5 == null) {
            G5 = new sb.c();
        }
        if (!G5.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedWorkdayEditFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(ecoGuideAdvancedWorkdayEditFragment, "this$0");
            ecoGuideAdvancedWorkdayEditFragment.B3();
        }
    }

    private final void I3() {
    }

    private final EcoTimeSyncViewModel z3() {
        return (EcoTimeSyncViewModel) this.f30332x2.getValue();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        F3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
        G3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y3 */
    public i G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        i a10 = i.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
