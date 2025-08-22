package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.b;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.util.accessibility.g;
import j7.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/h0;", "Lkotlin/d1;", "A3", "E3", "z3", "F3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x3", "q3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "V1", "Lkotlin/p;", "y3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "", "b2", "I", "viewPagerIndex", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeAdvancedHelpFragment extends BaseMvvmModalSheet<h0> {

    /* renamed from: i2  reason: collision with root package name */
    private static c f30412i2;
    @NotNull
    private final p V1 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeAdvancedHelpFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeAdvancedHelpFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoModeAdvancedHelpFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public int f30413b2;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpFragment$a", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/b;", "", "position", "Landroidx/fragment/app/Fragment;", "B", "getItemCount", "Lkotlin/d1;", "A", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b {

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ EcoModeAdvancedHelpFragment f30414n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(EcoModeAdvancedHelpFragment ecoModeAdvancedHelpFragment, ViewPager2 viewPager2) {
            super((Fragment) ecoModeAdvancedHelpFragment, viewPager2);
            this.f30414n = ecoModeAdvancedHelpFragment;
        }

        public void A(int i10) {
            this.f30414n.f30413b2 = i10;
            this.f30414n.F3();
        }

        @NotNull
        public Fragment B(int i10) {
            EcoGuidePowerModeIntroduceFragment.a aVar;
            String str = "normal_power";
            if (i10 != 0) {
                if (i10 == 1) {
                    aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
                    str = "low_power";
                } else if (i10 == 2) {
                    aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
                    str = "super_low_power";
                }
                return aVar.a(str);
            }
            aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
            return aVar.a(str);
        }

        public int getItemCount() {
            return 3;
        }
    }

    private final void A3() {
        ((h0) Y2()).f33361e.setText(getString(y3().L2() ? c.h.mp_ad_eco_mode_v2_what_is_manual_mode : c.h.mp_ad_eco_mode_v2_what_is_it));
        TextView textView = ((h0) Y2()).f33360d;
        f0.o(textView, "viewBinding.ecoIntroduceTv");
        int i10 = 8;
        textView.setVisibility(y3().L2() ^ true ? 0 : 8);
        TextView textView2 = ((h0) Y2()).f33359c;
        f0.o(textView2, "viewBinding.ecoDescribeTv");
        if (!y3().L2()) {
            i10 = 0;
        }
        textView2.setVisibility(i10);
        ((h0) Y2()).f33358b.setOnClickListener(new x2(this));
        ((h0) Y2()).f33363g.setOnClickListener(new y2(this));
        ((h0) Y2()).f33367k.setOnClickListener(new z2(this));
        LinearLayout linearLayout = ((h0) Y2()).f33364h;
        f0.o(linearLayout, "viewBinding.modeCl");
        com.tplink.apps.feature.ecomode.advanced.widget.a.b(linearLayout, g.G(getContext(), 0.0f, 1, (Object) null), 0, 2, (Object) null);
        if (g.G(getContext(), 0.0f, 1, (Object) null)) {
            ViewGroup.LayoutParams layoutParams = ((h0) Y2()).f33363g.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).setMarginStart(0);
            ViewGroup.LayoutParams layoutParams2 = ((h0) Y2()).f33367k.getLayoutParams();
            f0.n(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).setMarginStart(0);
            return;
        }
        int dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_16);
        ViewGroup.LayoutParams layoutParams3 = ((h0) Y2()).f33363g.getLayoutParams();
        f0.n(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).setMarginStart(dimensionPixelSize);
        ViewGroup.LayoutParams layoutParams4 = ((h0) Y2()).f33367k.getLayoutParams();
        f0.n(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).setMarginStart(dimensionPixelSize);
    }

    /* access modifiers changed from: private */
    public static final void B3(EcoModeAdvancedHelpFragment ecoModeAdvancedHelpFragment, View view) {
        if (f30412i2 == null) {
            f30412i2 = new sb.c();
        }
        if (!f30412i2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ecoModeAdvancedHelpFragment, "this$0");
            ecoModeAdvancedHelpFragment.f30413b2 = 0;
            ((h0) ecoModeAdvancedHelpFragment.Y2()).f33366j.setCurrentItem(ecoModeAdvancedHelpFragment.f30413b2, true);
            ecoModeAdvancedHelpFragment.F3();
        }
    }

    /* access modifiers changed from: private */
    public static final void C3(EcoModeAdvancedHelpFragment ecoModeAdvancedHelpFragment, View view) {
        if (f30412i2 == null) {
            f30412i2 = new sb.c();
        }
        if (!f30412i2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(ecoModeAdvancedHelpFragment, "this$0");
            ecoModeAdvancedHelpFragment.f30413b2 = 1;
            ((h0) ecoModeAdvancedHelpFragment.Y2()).f33366j.setCurrentItem(ecoModeAdvancedHelpFragment.f30413b2, true);
            ecoModeAdvancedHelpFragment.F3();
        }
    }

    /* access modifiers changed from: private */
    public static final void D3(EcoModeAdvancedHelpFragment ecoModeAdvancedHelpFragment, View view) {
        if (f30412i2 == null) {
            f30412i2 = new sb.c();
        }
        if (!f30412i2.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedHelpFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoModeAdvancedHelpFragment, "this$0");
            ecoModeAdvancedHelpFragment.f30413b2 = 2;
            ((h0) ecoModeAdvancedHelpFragment.Y2()).f33366j.setCurrentItem(ecoModeAdvancedHelpFragment.f30413b2, true);
            ecoModeAdvancedHelpFragment.F3();
        }
    }

    private final void E3() {
        ((h0) Y2()).f33366j.setAdapter(new a(this, ((h0) Y2()).f33366j));
        ((h0) Y2()).f33366j.setCurrentItem(this.f30413b2, false);
        ((h0) Y2()).f33366j.setSaveEnabled(false);
        ((h0) Y2()).f33366j.setOffscreenPageLimit(3);
        F3();
    }

    /* access modifiers changed from: private */
    public final void F3() {
        boolean z10 = false;
        ((h0) Y2()).f33358b.setChecked(this.f30413b2 == 0);
        ((h0) Y2()).f33358b.setCheckedIconVisible(this.f30413b2 == 0);
        ((h0) Y2()).f33358b.setChipIconVisible(this.f30413b2 != 0);
        ((h0) Y2()).f33363g.setChecked(this.f30413b2 == 1);
        ((h0) Y2()).f33363g.setCheckedIconVisible(this.f30413b2 == 1);
        ((h0) Y2()).f33363g.setChipIconVisible(this.f30413b2 != 1);
        ((h0) Y2()).f33367k.setChecked(this.f30413b2 == 2);
        ((h0) Y2()).f33367k.setCheckedIconVisible(this.f30413b2 == 2);
        Chip chip2 = ((h0) Y2()).f33367k;
        if (this.f30413b2 != 2) {
            z10 = true;
        }
        chip2.setChipIconVisible(z10);
    }

    private final EcoModeViewModel y3() {
        return (EcoModeViewModel) this.V1.getValue();
    }

    private final void z3() {
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        U1(Boolean.FALSE);
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_mode_advanced_help));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        z3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x3 */
    public h0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        h0 a10 = h0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
