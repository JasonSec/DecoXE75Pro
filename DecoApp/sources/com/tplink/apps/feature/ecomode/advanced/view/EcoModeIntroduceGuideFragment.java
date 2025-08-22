package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import j7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0006\u0010\u0011\u001a\u00020\u0003J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeIntroduceGuideFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/r;", "Lkotlin/d1;", "E1", "J1", "D1", "B1", "I1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "F1", "", "m", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "C1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoModeIntroduceGuideFragment extends Hilt_EcoModeIntroduceGuideFragment<r> {

    /* renamed from: p  reason: collision with root package name */
    private static c f30432p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30433o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeIntroduceGuideFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeIntroduceGuideFragment$special$$inlined$activityViewModels$default$2((a) null, this), new EcoModeIntroduceGuideFragment$special$$inlined$activityViewModels$default$3(this));

    private final void B1() {
        J1();
        C1().J0();
        if (C1().N2()) {
            BaseMvvmFragment.Z0(this, "CategoryEcoMode", "ActionClickStart", (String) null, 4, (Object) null);
        }
    }

    private final EcoModeViewModel C1() {
        return (EcoModeViewModel) this.f30433o.getValue();
    }

    private final void D1() {
        C1().t1().n(0);
        EcoGuideSheetFragment ecoGuideSheetFragment = new EcoGuideSheetFragment();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        ecoGuideSheetFragment.show(childFragmentManager, EcoGuideSheetFragment.class.getName());
        if (C1().N2()) {
            BaseMvvmFragment.Z0(this, "CategoryEcoMode", "ActionClickGuidance", (String) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void E1() {
        int i10;
        Button button;
        ((r) N0()).f33512j.setClickable(true);
        ((r) N0()).f33512j.setInProgress(false);
        ((r) N0()).f33514l.setClickable(true);
        ((r) N0()).f33514l.setTextColor(ContextCompat.getColor(requireContext(), B0(b.c.colorPrimary)));
        com.tplink.design.dialog.b.f46261a.d();
        if (C1().L2()) {
            ((r) N0()).f33512j.setDefaultText(c.h.mp_ad_eco_start_smart);
            button = ((r) N0()).f33514l;
            i10 = c.h.mp_ad_eco_set_manually;
        } else {
            ((r) N0()).f33512j.setDefaultText(c.h.mp_ad_eco_mode_start_guidance);
            button = ((r) N0()).f33514l;
            i10 = c.h.mp_ad_eco_mode_start_now;
        }
        button.setText(i10);
    }

    /* access modifiers changed from: private */
    public static final void G1(EcoModeIntroduceGuideFragment ecoModeIntroduceGuideFragment, View view) {
        if (f30432p == null) {
            f30432p = new sb.c();
        }
        if (!f30432p.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeIntroduceGuideFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoModeIntroduceGuideFragment, "this$0");
            if (ecoModeIntroduceGuideFragment.C1().O2()) {
                ConstraintLayout b10 = ((r) ecoModeIntroduceGuideFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeIntroduceGuideFragment.e1(b10);
            } else if (ecoModeIntroduceGuideFragment.C1().L2()) {
                ((r) ecoModeIntroduceGuideFragment.N0()).f33512j.setInProgress(true);
                ecoModeIntroduceGuideFragment.J1();
                ecoModeIntroduceGuideFragment.C1().n4();
            } else {
                ecoModeIntroduceGuideFragment.D1();
                ((r) ecoModeIntroduceGuideFragment.N0()).f33512j.setInProgress(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(EcoModeIntroduceGuideFragment ecoModeIntroduceGuideFragment, View view) {
        if (f30432p == null) {
            f30432p = new sb.c();
        }
        if (!f30432p.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeIntroduceGuideFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoModeIntroduceGuideFragment, "this$0");
            if (ecoModeIntroduceGuideFragment.C1().O2()) {
                ConstraintLayout b10 = ((r) ecoModeIntroduceGuideFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeIntroduceGuideFragment.e1(b10);
            } else if (ecoModeIntroduceGuideFragment.C1().L2()) {
                ecoModeIntroduceGuideFragment.D1();
            } else {
                ecoModeIntroduceGuideFragment.B1();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void I1() {
        if (C1().N2()) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = ((r) N0()).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = getString(c.k.advanced_setting_failed);
            f0.o(string, "getString(com.tplink.app….advanced_setting_failed)");
            companion.b(b10, string, EcoModeIntroduceGuideFragment$showSettingFailedInfo$1.f30434a);
            return;
        }
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.v(aVar, requireContext, Integer.valueOf(c.k.common_failed), (CharSequence) null, 4, (Object) null);
    }

    private final void J1() {
        ((r) N0()).f33512j.setClickable(false);
        ((r) N0()).f33514l.setClickable(false);
        if (!C1().L2()) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void K1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ r x1(EcoModeIntroduceGuideFragment ecoModeIntroduceGuideFragment) {
        return (r) ecoModeIntroduceGuideFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public r q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        r c10 = r.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public final void F1() {
        j1(((r) N0()).f33510h.f22378b);
        if (C1().L2()) {
            ((r) N0()).f33505c.setVisibility(8);
            ((r) N0()).f33511i.setVisibility(0);
        } else {
            ((r) N0()).f33505c.setVisibility(0);
            ((r) N0()).f33505c.setText(C1().N2() ? c.h.mp_ad_eco_mode_v2_guide_introduce : c.h.mp_ad_eco_mode_guide_note);
            ((r) N0()).f33511i.setVisibility(8);
        }
        if (C1().O2()) {
            ((r) N0()).f33509g.setVisibility(0);
        }
        E1();
        ((r) N0()).f33512j.setOnClickListener(new e5(this));
        ((r) N0()).f33514l.setOnClickListener(new f5(this));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
        SingleLiveEvent<Boolean> f22 = C1().f2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        f22.j(viewLifecycleOwner, new b5(new EcoModeIntroduceGuideFragment$subscribeViewModel$1(this)));
        C1().t1().j(getViewLifecycleOwner(), new c5(new EcoModeIntroduceGuideFragment$subscribeViewModel$2(this)));
        C1().T0().j(getViewLifecycleOwner(), new d5(new EcoModeIntroduceGuideFragment$subscribeViewModel$3(this)));
    }

    public boolean m() {
        requireActivity().finish();
        return true;
    }
}
