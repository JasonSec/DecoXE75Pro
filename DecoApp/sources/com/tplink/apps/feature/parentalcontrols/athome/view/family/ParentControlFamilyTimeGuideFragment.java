package com.tplink.apps.feature.parentalcontrols.athome.view.family;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.u1;
import java.util.Objects;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ParentControlFamilyTimeGuideFragment extends c<u1, AtHomeProfileDetailViewModel> {
    private ParentControlFamilyTimeViewModel O2;
    private c V2;

    private FamilyTime I3() {
        return this.O2.x().f();
    }

    private void J3() {
        ParentControlFamilySettingFragment.l4(I3()).show(getChildFragmentManager(), ParentControlFamilySettingFragment.class.getName());
        j2((Drawable) null);
        ((u1) this.Y).getRoot().setVisibility(4);
    }

    private void K3() {
        new ParentControlFamilyDeviceFragment().show(getChildFragmentManager(), ParentControlFamilyDeviceFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.V2 == null) {
            this.V2 = new c();
        }
        if (!this.V2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilyTimeGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            K3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.V2 == null) {
            this.V2 = new c();
        }
        if (!this.V2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilyTimeGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            w3(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_FAMILY_TIME);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            dismiss();
            this.O2.w();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: H3 */
    public u1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return u1.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        s2(Boolean.TRUE);
        k2(Integer.valueOf(c.f.mp_svg_nav_cross));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_family_guide));
    }

    /* access modifiers changed from: protected */
    public void t3() {
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        View.OnClickListener onClickListener;
        Button button;
        if (((AtHomeProfileDetailViewModel) this.V1).m()) {
            FamilyTime I3 = I3();
            boolean z10 = (I3 == null || I3.getClientList() == null || I3.getClientList().isEmpty()) ? false : true;
            if (I3 == null || (Objects.equals(I3.getTime(), 0) && !z10)) {
                ((u1) this.Y).f47655f.setVisibility(8);
                ((u1) this.Y).f47652c.setText(c.h.parent_control_family_guide_set_up_now);
                button = ((u1) this.Y).f47652c;
                onClickListener = new z(this);
            } else {
                J3();
                g.x(W0(), ((u1) this.Y).f47656g);
            }
        } else {
            ((u1) this.Y).f47652c.setText(S2(((AtHomeProfileDetailViewModel) this.V1).p0()));
            button = ((u1) this.Y).f47652c;
            onClickListener = new a0(this);
        }
        button.setOnClickListener(onClickListener);
        g.x(W0(), ((u1) this.Y).f47656g);
    }

    /* access modifiers changed from: protected */
    public void y3() {
        super.y3();
        this.O2 = (ParentControlFamilyTimeViewModel) new w0(requireParentFragment()).a(ParentControlFamilyTimeViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        this.O2.y().j(getViewLifecycleOwner(), new y(this));
    }
}
