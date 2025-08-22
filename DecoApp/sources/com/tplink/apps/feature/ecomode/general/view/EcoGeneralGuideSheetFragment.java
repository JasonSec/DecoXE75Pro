package com.tplink.apps.feature.ecomode.general.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import j7.k0;
import org.jetbrains.annotations.NotNull;

@AndroidEntryPoint
public class EcoGeneralGuideSheetFragment extends o1<k0> {
    /* access modifiers changed from: private */
    public final LedGuideFragment O2 = new LedGuideFragment();
    private int V2 = 0;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public final EcoModeGuideFragment f31099x2 = new EcoModeGuideFragment();
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public final WifiScheduleGuideFragment f31100y2 = new WifiScheduleGuideFragment();

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? i10 != 2 ? EcoGeneralGuideSheetFragment.this.f31099x2 : EcoGeneralGuideSheetFragment.this.O2 : EcoGeneralGuideSheetFragment.this.f31100y2;
        }

        public int getItemCount() {
            return 3;
        }
    }

    private void D3() {
        ((k0) this.Y).f33421b.setAdapter(new a(this));
        ((k0) this.Y).f33421b.setCurrentItem(this.V2, false);
        ((k0) this.Y).f33421b.setUserInputEnabled(false);
        ((k0) this.Y).f33421b.setSaveEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        int i10 = this.V2;
        if (i10 == 0) {
            this.f31099x2.g2();
        } else if (i10 == 1) {
            this.f31100y2.d2();
        } else if (i10 == 2) {
            this.O2.f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        int i10 = this.V2;
        if (i10 == 1) {
            this.f31100y2.J1();
        } else if (i10 == 2) {
            this.O2.K1();
        }
    }

    /* access modifiers changed from: private */
    public void M3(Integer num) {
        if (num.intValue() == -1) {
            dismiss();
            return;
        }
        this.V2 = num.intValue();
        ((k0) this.Y).f33421b.setCurrentItem(num.intValue(), false);
        ((k0) this.Y).f33421b.requestTransform();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public k0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return k0.a(view);
    }

    public void G3(boolean z10) {
        h2(Boolean.valueOf(z10));
    }

    public void H3(boolean z10) {
        i2(Boolean.valueOf(z10));
    }

    public void I3(int i10) {
        o2(Integer.valueOf(i10));
    }

    public void J3(String str) {
        n2(str);
    }

    public void K3(int i10) {
        q2(Integer.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(c.f.mp_ad_sheet_eco_mode_general_guide));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        b2(new a(this));
        V1(new b(this));
    }

    public void L3(int i10) {
        u2(Integer.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        D3();
        ((EcoModeGeneralViewModel) new w0(requireActivity()).a(EcoModeGeneralViewModel.class)).u().j(this, new c(this));
    }
}
