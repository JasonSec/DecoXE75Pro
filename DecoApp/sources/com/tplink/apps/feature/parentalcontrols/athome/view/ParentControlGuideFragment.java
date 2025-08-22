package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import g8.v1;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class ParentControlGuideFragment extends BaseMvvmModalSheet<v1> {
    private int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private c f36221b2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? ParentControlGuidePageFragment.r1(0) : ParentControlGuidePageFragment.r1(3) : ParentControlGuidePageFragment.r1(2) : ParentControlGuidePageFragment.r1(1);
        }

        public int getItemCount() {
            return 4;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet) {
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f36221b2 == null) {
            this.f36221b2 = new c();
        }
        if (!this.f36221b2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            s2(Boolean.FALSE);
            int i10 = this.V1;
            if (i10 == 0) {
                this.V1 = 1;
                ((v1) this.Y).f47680d.setCurrentItem(1);
            } else if (i10 == 1) {
                this.V1 = 2;
                ((v1) this.Y).f47680d.setCurrentItem(2);
            } else if (i10 == 2) {
                this.V1 = 3;
                ((v1) this.Y).f47680d.setCurrentItem(3);
                ((v1) this.Y).f47679c.setVisibility(0);
                ((v1) this.Y).f47678b.setText(c.h.family_care_add_members);
            } else if (i10 == 3) {
                g3("CategoryParentalControl", "ActionGuideDone", ParentalControlsAnalysis.LABEL_CREATE_PROFILE);
                AtHomeProfileSettingFragment.A4((String) null).show(getParentFragmentManager(), AtHomeProfileSettingFragment.class.getName());
                dismiss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f36221b2 == null) {
            this.f36221b2 = new sb.c();
        }
        if (!this.f36221b2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            g3("CategoryParentalControl", "ActionGuideDone", ParentalControlsAnalysis.LABEL_SKIP);
            dismiss();
        }
    }

    private void w3() {
        ViewPager2 viewPager2;
        int i10 = this.V1;
        int i11 = 1;
        if (i10 != 1) {
            if (i10 == 2) {
                this.V1 = 1;
                viewPager2 = ((v1) this.Y).f47680d;
            } else if (i10 != 3) {
                dismiss();
                return;
            } else {
                this.V1 = 2;
                ((v1) this.Y).f47678b.setText(c.k.common_next);
                ((v1) this.Y).f47679c.setVisibility(4);
                viewPager2 = ((v1) this.Y).f47680d;
                i11 = this.V1;
            }
            viewPager2.setCurrentItem(i11);
            return;
        }
        s2(Boolean.TRUE);
        this.V1 = 0;
        ((v1) this.Y).f47680d.setCurrentItem(0);
    }

    private void x3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        S1(Integer.valueOf(c.e.sheet_parent_control_guide));
        s2(Boolean.TRUE);
        U1(Boolean.FALSE);
        b2(new h0(this));
    }

    private void y3() {
        ((v1) this.Y).f47680d.setAdapter(new a(this));
        ((v1) this.Y).f47680d.setCurrentItem(this.V1);
        int i10 = 0;
        ((v1) this.Y).f47680d.setUserInputEnabled(false);
        ((v1) this.Y).f47680d.setSaveEnabled(false);
        s2(Boolean.valueOf(this.V1 == 0));
        ((v1) this.Y).f47678b.setText(this.V1 == 3 ? c.h.family_care_add_members : c.k.common_next);
        TPUnderlineButton tPUnderlineButton = ((v1) this.Y).f47679c;
        if (this.V1 != 3) {
            i10 = 4;
        }
        tPUnderlineButton.setVisibility(i10);
    }

    private void z3() {
        y3();
        ((v1) this.Y).f47678b.setOnClickListener(new i0(this));
        ((v1) this.Y).f47679c.setOnClickListener(new j0(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        x3();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        w3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@org.jetbrains.annotations.Nullable Bundle bundle) {
        z3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public v1 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        return v1.a(view);
    }
}
