package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/f0;", "", "isIndividual", "Lkotlin/d1;", "H3", "J3", "N3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "F3", "q3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment$a;", "listener", "M3", "x2", "Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment$a;", "mDismissListener", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "y2", "Lkotlin/p;", "I3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "mViewModel", "<init>", "()V", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoControlSheetFragment extends Hilt_EcoControlSheetFragment<f0> {
    private static c O2;
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    private a f30697x2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f30698y2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoControlSheetFragment$special$$inlined$activityViewModels$default$1(this), new EcoControlSheetFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoControlSheetFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment$a;", "", "", "clickIndividual", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z10);
    }

    public static final /* synthetic */ f0 E3(EcoControlSheetFragment ecoControlSheetFragment) {
        return (f0) ecoControlSheetFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void G3(EcoControlSheetFragment ecoControlSheetFragment, TPModalBottomSheet tPModalBottomSheet) {
        kotlin.jvm.internal.f0.p(ecoControlSheetFragment, "this$0");
        kotlin.jvm.internal.f0.p(tPModalBottomSheet, "it");
        ecoControlSheetFragment.H3(false);
    }

    /* access modifiers changed from: private */
    public final void H3(boolean z10) {
        a aVar = this.f30697x2;
        if (aVar != null) {
            aVar.a(z10);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel I3() {
        return (EcoModeViewModel) this.f30698y2.getValue();
    }

    private final void J3() {
        Context requireContext = requireContext();
        kotlin.jvm.internal.f0.o(requireContext, "requireContext()");
        String b10 = e7.c.b(requireContext);
        f0 f0Var = (f0) Y2();
        TPTwoLineItemView tPTwoLineItemView = f0Var.f33325e;
        int i10 = c.h.mp_ad_eco_mode_set_for_all;
        tPTwoLineItemView.setTitleText(getString(i10, b10 + 's'));
        tPTwoLineItemView.getTitle().setSingleLine(false);
        tPTwoLineItemView.getContent().setSingleLine(false);
        TPTwoLineItemView tPTwoLineItemView2 = f0Var.f33323c;
        tPTwoLineItemView2.setTitleText(getString(c.h.mp_ad_eco_mode_individual_set, b10));
        tPTwoLineItemView2.setContentText(getString(c.h.mp_ad_eco_mode_individual_tip, b10));
        tPTwoLineItemView2.getTitle().setSingleLine(false);
        tPTwoLineItemView2.getContent().setSingleLine(false);
        f0Var.f33324d.setOnClickListener(new g(this));
        f0Var.f33322b.setOnClickListener(new h(f0Var, this));
    }

    /* access modifiers changed from: private */
    public static final void K3(EcoControlSheetFragment ecoControlSheetFragment, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment", "initView$lambda$7$lambda$5", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(ecoControlSheetFragment, "this$0");
            ecoControlSheetFragment.N3();
        }
    }

    /* access modifiers changed from: private */
    public static final void L3(f0 f0Var, EcoControlSheetFragment ecoControlSheetFragment, View view) {
        if (O2 == null) {
            O2 = new sb.c();
        }
        if (!O2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment", "initView$lambda$7$lambda$6", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(f0Var, "$this_apply");
            kotlin.jvm.internal.f0.p(ecoControlSheetFragment, "this$0");
            f0Var.f33323c.getEndIcon().setVisibility(8);
            f0Var.f33323c.getActionLoading().setVisibility(0);
            ecoControlSheetFragment.I3().N4();
        }
    }

    private final void N3() {
        if (isAdded()) {
            EcoGuideSheetFragment ecoGuideSheetFragment = new EcoGuideSheetFragment();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.f0.o(childFragmentManager, "childFragmentManager");
            ecoGuideSheetFragment.show(childFragmentManager, EcoGuideSheetFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void O3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: F3 */
    public f0 G2(@NotNull View view, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(view, "container");
        f0 a10 = f0.a(view);
        kotlin.jvm.internal.f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.h.mp_ad_eco_mode_control));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        R1(false);
        a2(false);
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_control));
        b2(new f(this));
    }

    public final void M3(@NotNull a aVar) {
        kotlin.jvm.internal.f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30697x2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        J3();
        SingleLiveEvent2<Boolean> l22 = I3().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new i(new EcoControlSheetFragment$subscribeViewModel$1(this)));
        I3().t1().j(getViewLifecycleOwner(), new j(new EcoControlSheetFragment$subscribeViewModel$2(this)));
    }
}
