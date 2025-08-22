package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import j7.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import uk.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u001a\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedCustomSyncFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/i;", "Lkotlin/d1;", "C3", "D3", "E3", "I3", "H3", "", "weekDayValue", "G3", "", "selectedDays", "A3", "B3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "y3", "q3", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "x2", "Lkotlin/p;", "z3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "viewModel", "<init>", "()V", "y2", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideAdvancedCustomSyncFragment extends Hilt_EcoGuideAdvancedCustomSyncFragment<i> {
    @NotNull
    public static final String O2 = "data_source";
    private static c V2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f30327y2 = new a((u) null);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30328x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoTimeSyncViewModel.class), new EcoGuideAdvancedCustomSyncFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideAdvancedCustomSyncFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideAdvancedCustomSyncFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedCustomSyncFragment$a;", "", "", "dataSource", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedCustomSyncFragment;", "a", "", "DATA_SOURCE", "Ljava/lang/String;", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideAdvancedCustomSyncFragment a(int i10) {
            Bundle bundle = new Bundle();
            bundle.putInt("data_source", i10);
            EcoGuideAdvancedCustomSyncFragment ecoGuideAdvancedCustomSyncFragment = new EcoGuideAdvancedCustomSyncFragment();
            ecoGuideAdvancedCustomSyncFragment.setArguments(bundle);
            return ecoGuideAdvancedCustomSyncFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedCustomSyncFragment$b", "Luk/d;", "", "", "selectedDays", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoGuideAdvancedCustomSyncFragment f30329a;

        b(EcoGuideAdvancedCustomSyncFragment ecoGuideAdvancedCustomSyncFragment) {
            this.f30329a = ecoGuideAdvancedCustomSyncFragment;
        }

        public void a(@NotNull List<Integer> list) {
            f0.p(list, "selectedDays");
            this.f30329a.A3(list);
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
        I3();
    }

    private final void B3() {
        z3().q();
        dismiss();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r0.containsKey("data_source") == true) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C3() {
        /*
            r4 = this;
            android.os.Bundle r0 = r4.getArguments()
            java.lang.String r1 = "data_source"
            r2 = 0
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.containsKey(r1)
            r3 = 1
            if (r0 != r3) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r3 = r2
        L_0x0012:
            if (r3 == 0) goto L_0x0027
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel r0 = r4.z3()
            android.os.Bundle r3 = r4.getArguments()
            if (r3 == 0) goto L_0x0023
            int r1 = r3.getInt(r1)
            goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            r0.u(r1)
        L_0x0027:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel r0 = r4.z3()
            r0.x(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoTimeSyncViewModel r0 = r4.z3()
            r0.v(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideAdvancedCustomSyncFragment.C3():void");
    }

    private final void D3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_date));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.f.mp_ad_fragment_eco_guide_advanced_workday_edit));
    }

    private final void E3() {
        z3().l().clear();
        ((i) Y2()).f33374g.setVisibility(8);
        ((i) Y2()).f33375h.setVisibility(8);
        ((i) Y2()).f33373f.setText(c.h.mp_ad_sync);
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
        ((i) Y2()).f33370c.setOnClickListener(new a(this));
        ((i) Y2()).f33370c.setText(c.h.mp_ad_eco_mode_sync);
        H3();
        I3();
    }

    /* access modifiers changed from: private */
    public static final void F3(EcoGuideAdvancedCustomSyncFragment ecoGuideAdvancedCustomSyncFragment, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideAdvancedCustomSyncFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(ecoGuideAdvancedCustomSyncFragment, "this$0");
            ecoGuideAdvancedCustomSyncFragment.B3();
        }
    }

    private final void G3(int i10) {
        CheckBox N = ((i) Y2()).f33372e.N(i10);
        if (N != null) {
            N.setEnabled(false);
        }
    }

    private final void H3() {
        int i10;
        switch (z3().g()) {
            case 35:
                i10 = 1;
                break;
            case 36:
                i10 = 2;
                break;
            case 37:
                i10 = 3;
                break;
            case 38:
                i10 = 4;
                break;
            case 39:
                i10 = 5;
                break;
            case 40:
                i10 = 6;
                break;
            case 41:
                i10 = 7;
                break;
            default:
                return;
        }
        G3(i10);
    }

    private final void I3() {
        if (z3().l().isEmpty()) {
            ((i) Y2()).f33371d.setVisibility(4);
            return;
        }
        ((i) Y2()).f33371d.setVisibility(0);
        TextView textView = ((i) Y2()).f33371d;
        s0 s0Var = s0.f92571a;
        String string = getString(c.h.mp_ad_sync_tip);
        f0.o(string, "getString(R.string.mp_ad_sync_tip)");
        EcoTimeSyncViewModel z32 = z3();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String format = String.format(string, Arrays.copyOf(new Object[]{z32.o(requireContext)}, 1));
        f0.o(format, "format(format, *args)");
        textView.setText(format);
    }

    private final EcoTimeSyncViewModel z3() {
        return (EcoTimeSyncViewModel) this.f30328x2.getValue();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        C3();
        E3();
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
