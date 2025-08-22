package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.libtputility.serialize.a;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;

@AndroidEntryPoint
public class OnTheGoTimeLimitsFragment extends e {
    private String G6 = "";
    private ProfileSummaryBean P7;
    private ProfileDpiAppLimitRule S7;

    public static OnTheGoTimeLimitsFragment f4(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ProfileDpiAppLimitRule", profileDpiAppLimitRule);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoTimeLimitsFragment onTheGoTimeLimitsFragment = new OnTheGoTimeLimitsFragment();
        onTheGoTimeLimitsFragment.setArguments(bundle);
        return onTheGoTimeLimitsFragment;
    }

    /* access modifiers changed from: protected */
    public void N3() {
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        ProfileAppLimitBean profileAppLimitBean = new ProfileAppLimitBean();
        ProfileAppLimitBean appLimit = this.P7.getProfileDetailBean().getAppManagement().getAppLimit();
        if (appLimit == null) {
            appLimit = new ProfileAppLimitBean();
            appLimit.setEnable(true);
        }
        if (appLimit.getAppLimitRule() == null) {
            appLimit.setAppLimitRule(new ArrayList());
        }
        if (appLimit.getAppLimitRule().isEmpty()) {
            appLimit.setEnable(true);
        }
        ArrayList arrayList = new ArrayList(appLimit.getAppLimitRule());
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) a.a(this.O2));
        profileDpiAppLimitRule.setCategoryList(this.S7.getCategoryList());
        profileDpiAppLimitRule.setAppList(this.S7.getAppList());
        arrayList.add(n0.q(requireContext(), profileDpiAppLimitRule, this.P7.getInstalledAppList()));
        profileAppLimitBean.setEnable(appLimit.isEnable());
        profileAppLimitBean.setAppLimitRule(arrayList);
        profileAppManagementBean.setAppLimit(profileAppLimitBean);
        ((OnTheGoProfileDetailViewModel) this.V1).K5(this.f36482b2, this.G6, profileAppManagementBean);
        b.l(requireContext());
    }

    /* access modifiers changed from: protected */
    public void e4() {
        OnTheGoWorkdayEditFragment.d4(this.f36482b2, this.G6).show(getChildFragmentManager(), OnTheGoWorkdayEditFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void t3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36482b2 = arguments.getString(AtHomeBaseActivity.S);
            this.G6 = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.P7 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2);
            ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) arguments.getSerializable("ProfileDpiAppLimitRule");
            this.O2 = (ProfileDpiAppLimitRule) a.a((ProfileDpiAppLimitRule) arguments.getSerializable("ProfileDpiAppLimitRule"));
            T3();
            this.S7 = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) a.a(this.O2));
            if (profileDpiAppLimitRule != null) {
                if (profileDpiAppLimitRule.getCategoryList() != null) {
                    this.S7.setCategoryList(new ArrayList(profileDpiAppLimitRule.getCategoryList()));
                }
                if (profileDpiAppLimitRule.getAppList() != null) {
                    this.S7.setAppList(new ArrayList(profileDpiAppLimitRule.getAppList()));
                }
            }
        }
        ((OnTheGoProfileDetailViewModel) this.V1).e5(this.G6);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
