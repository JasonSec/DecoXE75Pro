package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.content.Intent;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.e;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.libtputility.serialize.a;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitRule;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Objects;

@AndroidEntryPoint
public class OnTheGoEditLimitsActivity extends b {

    /* renamed from: v2  reason: collision with root package name */
    private String f37703v2 = "";

    /* renamed from: w2  reason: collision with root package name */
    private ProfileSummaryBean f37704w2;

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (!(this.f36384v1.getCategoryList() == null || profileDpiAppLimitRule.getCategoryList() == null)) {
            this.f36384v1.getCategoryList().clear();
            this.f36384v1.getCategoryList().addAll(profileDpiAppLimitRule.getCategoryList());
        }
        if (!(this.f36384v1.getAppList() == null || profileDpiAppLimitRule.getAppList() == null)) {
            this.f36384v1.getAppList().clear();
            this.f36384v1.getAppList().addAll(profileDpiAppLimitRule.getAppList());
        }
        c3();
        D2();
    }

    private void f3(ProfileAppLimitBean profileAppLimitBean) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.P);
        profileUpdateParams.setTerminalId(this.f37703v2);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAppLimit(profileAppLimitBean);
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        ((OnTheGoProfileDetailViewModel) this.M).N5(profileUpdateParams);
    }

    /* access modifiers changed from: protected */
    public void H2() {
        OnTheGoLimitsSelectCategoryFragment q42 = OnTheGoLimitsSelectCategoryFragment.q4((ProfileDpiAppLimitRule) a.a(this.f36384v1), this.P, this.f37703v2);
        q42.show(B0(), OnTheGoLimitsSelectCategoryFragment.class.getName());
        q42.k4(new j(this));
    }

    /* access modifiers changed from: protected */
    public void I2() {
        Intent intent = new Intent(this, OnTheGoSetLimitsActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.P);
        intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37703v2);
        intent.putExtra("ProfileDpiAppLimitRule", this.f36384v1);
        this.f36386y1.b(intent);
    }

    /* access modifiers changed from: protected */
    public void L2() {
        ProfileAppLimitBean appLimit = this.f37704w2.getProfileDetailBean().getAppManagement().getAppLimit();
        ProfileAppLimitBean profileAppLimitBean = new ProfileAppLimitBean();
        profileAppLimitBean.setEnable(appLimit.isEnable());
        ArrayList arrayList = new ArrayList();
        for (ProfileAppLimitRule next : appLimit.getAppLimitRule()) {
            if (Objects.equals(this.f36384v1.getId(), next.getLimitRuleId())) {
                next = n0.q(this, this.f36384v1, this.f37704w2.getInstalledAppList());
            }
            arrayList.add(next);
        }
        profileAppLimitBean.setAppLimitRule(arrayList);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAppLimit(profileAppLimitBean);
        ((OnTheGoProfileDetailViewModel) this.M).K5(this.P, this.f37703v2, profileAppManagementBean);
    }

    /* access modifiers changed from: protected */
    public void M2() {
        this.f36382b1 = new e(this.f36384v1);
        c3();
    }

    /* access modifiers changed from: protected */
    public void a3(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ProfileAppLimitBean appLimit = this.f37704w2.getProfileDetailBean().getAppManagement().getAppLimit();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppLimitRule next : appLimit.getAppLimitRule()) {
            if (!next.getLimitRuleId().equals(profileDpiAppLimitRule.getId())) {
                arrayList.add(next);
            }
        }
        appLimit.setAppLimitRule(arrayList);
        f3(appLimit);
        b.l(this);
    }

    /* access modifiers changed from: protected */
    public void i2() {
        if (getIntent() != null) {
            this.P = getIntent().getStringExtra(AtHomeBaseActivity.S);
            String stringExtra = getIntent().getStringExtra(OnTheGoBaseFragment.f37725o);
            this.f37703v2 = stringExtra;
            ((OnTheGoProfileDetailViewModel) this.M).e5(stringExtra);
            this.f37704w2 = ((OnTheGoProfileDetailViewModel) this.M).P4(this.P);
            ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) getIntent().getSerializableExtra("ProfileDpiAppLimitRule");
            this.f36384v1 = profileDpiAppLimitRule;
            this.f36385x1 = new ProfileDpiAppLimitRule(profileDpiAppLimitRule);
        }
        ProfileSummaryBean profileSummaryBean = this.f37704w2;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            finish();
        } else {
            ((OnTheGoProfileDetailViewModel) this.M).b5(this.f37704w2.getInstalledAppList());
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
