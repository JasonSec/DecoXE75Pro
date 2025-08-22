package com.tplink.tpm5.component.quicksetup.view.common.tips;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.e1;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.rc;

public class MoreDecoIntroduceFragment extends BaseMvvmModalSheet<rc> {
    private static final int V1 = 4;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f78007b2 = 2;

    private void t3() {
        String string = getArguments() != null ? getArguments().getString("topology_limit_model") : null;
        int i10 = 2;
        if (string != null) {
            ((rc) this.Y).f85011l.setVisibility(0);
            ((rc) this.Y).f85011l.setText(getString(R.string.quick_setup_topology_limit, string, string));
            ((rc) this.Y).f85004e.setVisibility(8);
            ((rc) this.Y).f85005f.setVisibility(8);
            ((rc) this.Y).f85006g.setVisibility(8);
            return;
        }
        ((rc) this.Y).f85011l.setVisibility(8);
        ((rc) this.Y).f85004e.setVisibility(0);
        String deviceModelForPowerLine = OnboardingDeviceModel.getDeviceModelForPowerLine();
        if (deviceModelForPowerLine == null) {
            ((rc) this.Y).f85005f.setVisibility(8);
        } else {
            ((rc) this.Y).f85005f.setVisibility(0);
            ((rc) this.Y).f85005f.setText(getString(R.string.quicksetup_have_more_deco_backhaul, deviceModelForPowerLine));
        }
        String deviceModelForNoRecommend = OnboardingDeviceModel.getDeviceModelForNoRecommend();
        if (deviceModelForNoRecommend == null) {
            ((rc) this.Y).f85006g.setVisibility(8);
        } else {
            ((rc) this.Y).f85006g.setVisibility(0);
            ((rc) this.Y).f85006g.setText(getString(R.string.quicksetup_have_more_deco_no_recommend, deviceModelForNoRecommend));
        }
        if (g.E(requireContext())) {
            i10 = 4;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), i10);
        gridLayoutManager.setOrientation(1);
        ((rc) this.Y).f85002c.setLayoutManager(gridLayoutManager);
        ((rc) this.Y).f85002c.addItemDecoration(new com.tplink.tpm5.component.quicksetup.adapter.g(requireContext()));
        ((rc) this.Y).f85002c.setAdapter(new e1(OnboardingDeviceModel.getApDeviceCategoryList()));
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(getContext(), i10);
        gridLayoutManager2.setOrientation(1);
        ((rc) this.Y).f85009j.setLayoutManager(gridLayoutManager2);
        ((rc) this.Y).f85009j.addItemDecoration(new com.tplink.tpm5.component.quicksetup.adapter.g(requireContext()));
        ((rc) this.Y).f85009j.setAdapter(new e1(OnboardingDeviceModel.getReDeviceCategoryList()));
    }

    @NonNull
    public static MoreDecoIntroduceFragment u3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("topology_limit_model", str);
        MoreDecoIntroduceFragment moreDecoIntroduceFragment = new MoreDecoIntroduceFragment();
        moreDecoIntroduceFragment.setArguments(bundle);
        return moreDecoIntroduceFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.quicksetup_have_more_deco));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.fragment_more_deco));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (W0() != null) {
            W0().getTitleView().setSingleLine(false);
        }
        t3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public rc G2(@NonNull View view, @Nullable Bundle bundle) {
        return rc.a(view);
    }
}
