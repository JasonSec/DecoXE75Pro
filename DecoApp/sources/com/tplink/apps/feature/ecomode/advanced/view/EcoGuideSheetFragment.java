package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.f0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideSheetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/l0;", "Lkotlin/d1;", "O3", "L3", "Q3", "J3", "M3", "", "pos", "T3", "(Ljava/lang/Integer;)V", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "K3", "q3", "L2", "", "m", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "N3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "y2", "I", "currentPosition", "", "O2", "Ljava/lang/String;", "selectMode", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoGuideSheetFragment extends Hilt_EcoGuideSheetFragment<l0> {
    private static c V2;
    /* access modifiers changed from: private */
    @NotNull
    public String O2 = "";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30397x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuideSheetFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideSheetFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideSheetFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public int f30398y2;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuideSheetFragment$a", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "position", "Landroidx/fragment/app/Fragment;", "g", "getItemCount", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ EcoGuideSheetFragment f30399l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(EcoGuideSheetFragment ecoGuideSheetFragment) {
            super((Fragment) ecoGuideSheetFragment);
            this.f30399l = ecoGuideSheetFragment;
        }

        @NotNull
        public Fragment g(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? this.f30399l.N3().N2() ? EcoGuidePowerModeChooseFragment.f30341u.a() : EcoGuideSelectFragment.f30390s.a() : EcoGuideScheduleTimeFragment.f30376u.a() : EcoGuideEffectiveTimeFragment.f30334p.a() : EcoGuideFeatureFragment.f30338p.a();
        }

        public int getItemCount() {
            return 4;
        }
    }

    public static final /* synthetic */ l0 C3(EcoGuideSheetFragment ecoGuideSheetFragment) {
        return (l0) ecoGuideSheetFragment.Y2();
    }

    /* access modifiers changed from: private */
    public final void J3() {
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        N3().U1().n(Boolean.TRUE);
        T3(1);
    }

    private final void L3() {
        int i10;
        f0 f0Var;
        int i11;
        int i12 = this.f30398y2;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
                    q2(Integer.valueOf(c.k.talkback_back));
                    if (!N3().N2()) {
                        N3().U1().n(Boolean.TRUE);
                        i11 = 1;
                    }
                } else if (i12 == 3) {
                    if (!kotlin.jvm.internal.f0.g(this.O2, EcoGuideEffectiveTimeFragment.f30335q)) {
                        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
                        q2(Integer.valueOf(c.h.mp_ad_eco_mode_accessibility_common_back));
                        i11 = 2;
                    }
                    dismiss();
                } else if (i12 == 6) {
                    f0Var = N3().t1();
                    i10 = 6;
                } else {
                    return;
                }
                T3(i11);
                return;
            }
            u2(Integer.valueOf(c.f.mp_svg_nav_cross));
            q2(Integer.valueOf(c.k.common_close));
            i11 = 0;
            T3(i11);
            return;
        }
        f0Var = N3().T0();
        i10 = Boolean.TRUE;
        f0Var.n(i10);
        dismiss();
    }

    /* access modifiers changed from: private */
    public final void M3() {
        this.f30398y2 = 6;
        ((l0) Y2()).f33435b.setVisibility(8);
        ((l0) Y2()).f33437d.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel N3() {
        return (EcoModeViewModel) this.f30397x2.getValue();
    }

    private final void O3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_mode_guide));
        U1(Boolean.FALSE);
        R1(false);
        b2(new h2(this));
        a2(false);
    }

    /* access modifiers changed from: private */
    public static final void P3(EcoGuideSheetFragment ecoGuideSheetFragment, TPModalBottomSheet tPModalBottomSheet) {
        kotlin.jvm.internal.f0.p(ecoGuideSheetFragment, "this$0");
        ecoGuideSheetFragment.L3();
    }

    private final void Q3() {
        i2(Boolean.TRUE);
        h2(Boolean.FALSE);
        ((l0) Y2()).f33435b.setAdapter(new a(this));
        ((l0) Y2()).f33435b.setCurrentItem(this.f30398y2, false);
        ((l0) Y2()).f33435b.setUserInputEnabled(false);
        ((l0) Y2()).f33435b.setSaveEnabled(false);
        ((l0) Y2()).f33436c.setOnClickListener(new j2(this));
    }

    /* access modifiers changed from: private */
    public static final void R3(EcoGuideSheetFragment ecoGuideSheetFragment, View view) {
        if (V2 == null) {
            V2 = new sb.c();
        }
        if (!V2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideSheetFragment", "initView$lambda$2", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(ecoGuideSheetFragment, "this$0");
            ecoGuideSheetFragment.N3().t1().n(6);
            ecoGuideSheetFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void S3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void T3(Integer num) {
        if (num != null) {
            if (num.intValue() == -1) {
                dismiss();
                return;
            }
            this.f30398y2 = num.intValue();
            ((l0) Y2()).f33435b.setCurrentItem(num.intValue(), false);
            ((l0) Y2()).f33435b.requestTransform();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K3 */
    public l0 G2(@NotNull View view, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(view, "container");
        l0 a10 = l0.a(view);
        kotlin.jvm.internal.f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        O3();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        L3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Q3();
        N3().t1().j(getViewLifecycleOwner(), new i2(new EcoGuideSheetFragment$subscribeViewModel$1(this)));
    }
}
