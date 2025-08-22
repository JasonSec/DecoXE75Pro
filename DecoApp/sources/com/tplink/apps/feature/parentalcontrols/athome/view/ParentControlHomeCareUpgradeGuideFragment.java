package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlHomeCareUpgradeGuidePageFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import g8.m1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuideFragment;", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/base/AtHomeBaseModalSheet;", "Lg8/m1;", "Lcom/tplink/apps/feature/parentalcontrols/athome/viewmodel/AtHomeProfileViewModel;", "Lkotlin/d1;", "H3", "", "position", "L3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "G3", "L2", "Ljava/lang/Class;", "u3", "t3", "y3", "x3", "z3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "", "i2", "Z", "isNeedGuideCard", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "v2", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentStateAdapter", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ParentControlHomeCareUpgradeGuideFragment extends AtHomeBaseModalSheet<m1, AtHomeProfileViewModel> {

    /* renamed from: w2  reason: collision with root package name */
    private static c f36229w2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public boolean f36230i2 = true;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public FragmentStateAdapter f36231v2;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuideFragment$a", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "position", "Landroidx/fragment/app/Fragment;", "g", "getItemCount", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends FragmentStateAdapter {
        a(ParentControlHomeCareUpgradeGuideFragment parentControlHomeCareUpgradeGuideFragment) {
            super((Fragment) parentControlHomeCareUpgradeGuideFragment);
        }

        @NotNull
        public Fragment g(int i10) {
            ParentControlHomeCareUpgradeGuidePageFragment.a aVar;
            String str = ParentControlHomeCareUpgradeGuidePageFragment.f36234l;
            if (i10 != 0) {
                if (i10 == 1) {
                    aVar = ParentControlHomeCareUpgradeGuidePageFragment.f36233k;
                    str = ParentControlHomeCareUpgradeGuidePageFragment.f36235m;
                } else if (i10 == 2) {
                    aVar = ParentControlHomeCareUpgradeGuidePageFragment.f36233k;
                    str = ParentControlHomeCareUpgradeGuidePageFragment.f36236n;
                } else if (i10 == 3) {
                    aVar = ParentControlHomeCareUpgradeGuidePageFragment.f36233k;
                    str = ParentControlHomeCareUpgradeGuidePageFragment.f36237o;
                }
                return aVar.a(str);
            }
            aVar = ParentControlHomeCareUpgradeGuidePageFragment.f36233k;
            return aVar.a(str);
        }

        public int getItemCount() {
            return 4;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuideFragment$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ParentControlHomeCareUpgradeGuideFragment f36232a;

        b(ParentControlHomeCareUpgradeGuideFragment parentControlHomeCareUpgradeGuideFragment) {
            this.f36232a = parentControlHomeCareUpgradeGuideFragment;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            this.f36232a.L3(i10);
            FragmentStateAdapter D3 = this.f36232a.f36231v2;
            if (D3 == null) {
                f0.S("fragmentStateAdapter");
                D3 = null;
            }
            if (i10 >= D3.getItemCount() - 1) {
                this.f36232a.f36230i2 = false;
            }
        }
    }

    private final void H3() {
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        S1(Integer.valueOf(c.e.mp_hs_sheet_parent_control_subscribe_guide));
        u2(Integer.valueOf(c.C0330c.mp_hs_svg_upgrade));
        Boolean bool = Boolean.FALSE;
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.h.mp_hs_parent_control_upgrade_title));
        E2(TPTopBar.TitleViewType.TITLE_START);
        U1(bool);
        V1(new m0());
    }

    /* access modifiers changed from: private */
    public static final void I3(TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "it");
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void J3(ParentControlHomeCareUpgradeGuideFragment parentControlHomeCareUpgradeGuideFragment, View view) {
        if (f36229w2 == null) {
            f36229w2 = new sb.c();
        }
        if (!f36229w2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuideFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(parentControlHomeCareUpgradeGuideFragment, "this$0");
            int currentItem = ((m1) parentControlHomeCareUpgradeGuideFragment.Y2()).f47421d.getCurrentItem() + 1;
            FragmentStateAdapter fragmentStateAdapter = parentControlHomeCareUpgradeGuideFragment.f36231v2;
            if (fragmentStateAdapter == null) {
                f0.S("fragmentStateAdapter");
                fragmentStateAdapter = null;
            }
            if (currentItem < fragmentStateAdapter.getItemCount()) {
                ((m1) parentControlHomeCareUpgradeGuideFragment.Y2()).f47421d.setCurrentItem(currentItem);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void K3(ParentControlHomeCareUpgradeGuideFragment parentControlHomeCareUpgradeGuideFragment, View view) {
        if (f36229w2 == null) {
            f36229w2 = new sb.c();
        }
        if (!f36229w2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuideFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(parentControlHomeCareUpgradeGuideFragment, "this$0");
            parentControlHomeCareUpgradeGuideFragment.dismiss();
            parentControlHomeCareUpgradeGuideFragment.w3(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_HOMEPAGE);
        }
    }

    /* access modifiers changed from: private */
    public final void L3(int i10) {
        FragmentStateAdapter fragmentStateAdapter = this.f36231v2;
        if (fragmentStateAdapter == null) {
            f0.S("fragmentStateAdapter");
            fragmentStateAdapter = null;
        }
        if (i10 == fragmentStateAdapter.getItemCount() - 1) {
            ((m1) Y2()).f47419b.setVisibility(4);
            ((m1) Y2()).f47420c.setVisibility(0);
            return;
        }
        ((m1) Y2()).f47419b.setVisibility(0);
        ((m1) Y2()).f47420c.setVisibility(4);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G3 */
    public m1 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        m1 a10 = m1.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        H3();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        int i10;
        AtHomeProfileViewModel atHomeProfileViewModel;
        f0.p(dialogInterface, "dialog");
        if (this.f36230i2) {
            atHomeProfileViewModel = (AtHomeProfileViewModel) this.V1;
            i10 = 1;
        } else {
            atHomeProfileViewModel = (AtHomeProfileViewModel) this.V1;
            i10 = 2;
        }
        atHomeProfileViewModel.u1(i10);
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void t3() {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<? extends AtHomeProfileViewModel> u3() {
        return AtHomeProfileViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        this.f36231v2 = new a(this);
        ViewPager2 viewPager2 = ((m1) Y2()).f47421d;
        FragmentStateAdapter fragmentStateAdapter = this.f36231v2;
        if (fragmentStateAdapter == null) {
            f0.S("fragmentStateAdapter");
            fragmentStateAdapter = null;
        }
        viewPager2.setAdapter(fragmentStateAdapter);
        ((m1) Y2()).f47422e.setViewPager(((m1) Y2()).f47421d);
        ((m1) Y2()).f47419b.setOnClickListener(new k0(this));
        ((m1) Y2()).f47420c.setText(getString(((AtHomeProfileViewModel) this.V1).l() ? c.k.common_subscribe : c.h.mp_hs_parent_control_upgrade_free_trail));
        ((m1) Y2()).f47420c.setOnClickListener(new l0(this));
        ((m1) Y2()).f47421d.registerOnPageChangeCallback(new b(this));
    }

    /* access modifiers changed from: protected */
    public void y3() {
        Fragment requireParentFragment = requireParentFragment();
        f0.o(requireParentFragment, "requireParentFragment()");
        this.V1 = (u) new w0(requireParentFragment).a(AtHomeProfileViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void z3() {
    }
}
