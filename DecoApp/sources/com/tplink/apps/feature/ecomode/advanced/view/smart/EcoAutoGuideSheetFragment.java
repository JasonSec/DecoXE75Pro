package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import j7.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoAutoGuideSheetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/f;", "Lkotlin/d1;", "F3", "", "clickable", "I3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C3", "q3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "E3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoAutoGuideSheetFragment extends Hilt_EcoAutoGuideSheetFragment<f> {

    /* renamed from: y2  reason: collision with root package name */
    private static c f30694y2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30695x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoAutoGuideSheetFragment$special$$inlined$activityViewModels$default$1(this), new EcoAutoGuideSheetFragment$special$$inlined$activityViewModels$default$2((a) null, this), new EcoAutoGuideSheetFragment$special$$inlined$activityViewModels$default$3(this));

    public static final /* synthetic */ f A3(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment) {
        return (f) ecoAutoGuideSheetFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void D3(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(ecoAutoGuideSheetFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        ecoAutoGuideSheetFragment.requireActivity().finish();
    }

    private final EcoModeViewModel E3() {
        return (EcoModeViewModel) this.f30695x2.getValue();
    }

    private final void F3() {
        ((f) Y2()).f33319e.setOnClickListener(new b(this));
        ((f) Y2()).f33320f.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void G3(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment, View view) {
        if (f30694y2 == null) {
            f30694y2 = new c();
        }
        if (!f30694y2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoAutoGuideSheetFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoAutoGuideSheetFragment, "this$0");
            ecoAutoGuideSheetFragment.E3().n4();
            ecoAutoGuideSheetFragment.I3(false);
            ((f) ecoAutoGuideSheetFragment.Y2()).f33319e.setInProgress(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void H3(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment, View view) {
        if (f30694y2 == null) {
            f30694y2 = new c();
        }
        if (!f30694y2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoAutoGuideSheetFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoAutoGuideSheetFragment, "this$0");
            ecoAutoGuideSheetFragment.E3().q4();
            ecoAutoGuideSheetFragment.I3(false);
            b.a aVar = b.f46261a;
            Context requireContext = ecoAutoGuideSheetFragment.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void I3(boolean z10) {
        f fVar = (f) Y2();
        fVar.f33319e.setClickable(z10);
        fVar.f33320f.setClickable(z10);
        r2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public static final void J3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C3 */
    public f G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        f a10 = f.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        a2(false);
        R1(false);
        S1(Integer.valueOf(c.f.mp_ad_fragment_eco_auto_guide_sheet));
        b2(new a(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        F3();
        SingleLiveEvent<Boolean> f22 = E3().f2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        f22.j(viewLifecycleOwner, new d(new EcoAutoGuideSheetFragment$subscribeViewModel$1(this)));
    }
}
