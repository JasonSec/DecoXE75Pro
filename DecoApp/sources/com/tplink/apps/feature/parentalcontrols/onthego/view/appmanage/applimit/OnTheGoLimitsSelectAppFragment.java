package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiLimitsSelectAppFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.h;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import g8.q1;

public class OnTheGoLimitsSelectAppFragment extends DpiLimitsSelectAppFragment {
    private static final String E4 = "IS_SHOW_ADVANCED";
    private boolean M3 = false;

    public static OnTheGoLimitsSelectAppFragment c4(CategoryAndAppBean categoryAndAppBean, ProfileDpiAppLimitRule profileDpiAppLimitRule, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("DpiBlockListByCategoryBean", categoryAndAppBean);
        bundle.putSerializable("ProfileDpiAppLimitRule", profileDpiAppLimitRule);
        bundle.putBoolean(E4, z10);
        OnTheGoLimitsSelectAppFragment onTheGoLimitsSelectAppFragment = new OnTheGoLimitsSelectAppFragment();
        onTheGoLimitsSelectAppFragment.setArguments(bundle);
        return onTheGoLimitsSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    public void H3(ProfileAppMetadata profileAppMetadata) {
        if (this.M3) {
            n0.g(requireActivity());
        } else {
            super.H3(profileAppMetadata);
        }
    }

    /* access modifiers changed from: protected */
    public void K3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.M3 = arguments.getBoolean(E4);
        }
        super.K3();
    }

    /* access modifiers changed from: protected */
    public void M3() {
        ((q1) this.Y).f47528l.setEmptyActionBtnText((CharSequence) null);
        ((q1) this.Y).f47518b.setVisibility(this.M3 ? 8 : 0);
        this.f36389i2 = new h(this.V1, this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
        this.f36390v2 = new g(this.f36388b2, this.f36392x2.getCategoryList(), this.f36392x2.getAppList(), false);
    }
}
