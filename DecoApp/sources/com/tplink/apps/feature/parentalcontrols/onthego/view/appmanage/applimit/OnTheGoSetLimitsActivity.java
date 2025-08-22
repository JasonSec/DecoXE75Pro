package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class OnTheGoSetLimitsActivity extends d {

    /* renamed from: b2  reason: collision with root package name */
    private String f37707b2 = "";

    /* access modifiers changed from: protected */
    public void K2() {
        OnTheGoWorkdayEditFragment.d4(this.P, this.f37707b2).show(B0(), OnTheGoWorkdayEditFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void i2() {
        this.P = getIntent().getStringExtra(AtHomeBaseActivity.S);
        this.f37707b2 = getIntent().getStringExtra(OnTheGoBaseFragment.f37725o);
        ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) getIntent().getSerializableExtra("ProfileDpiAppLimitRule");
        this.Z = profileDpiAppLimitRule;
        if (profileDpiAppLimitRule != null && profileDpiAppLimitRule.getMode() == null) {
            this.Z.setMode("daily");
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
