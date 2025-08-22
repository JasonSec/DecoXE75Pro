package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.f;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.libtputility.serialize.a;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@AndroidEntryPoint
public class OnTheGoLimitsSelectCategoryFragment extends c {

    /* renamed from: cc  reason: collision with root package name */
    private String f37705cc = "";

    /* renamed from: dc  reason: collision with root package name */
    private ProfileSummaryBean f37706dc;

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (profileDpiAppLimitRule.getCategoryList() != null) {
            if (this.E4.getCategoryList() == null) {
                this.E4.setCategoryList(new ArrayList());
            }
            this.E4.getCategoryList().clear();
            this.E4.getCategoryList().addAll(profileDpiAppLimitRule.getCategoryList());
        }
        if (profileDpiAppLimitRule.getAppList() != null) {
            if (this.E4.getAppList() == null) {
                this.E4.setAppList(new ArrayList());
            }
            this.E4.getAppList().clear();
            this.E4.getAppList().addAll(profileDpiAppLimitRule.getAppList());
        }
        this.E3.s(this.E4);
        l4((String) null);
        this.M3.u(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
        ((r1) this.Y).f47562e.setVisibility(Z3() ? 0 : 8);
        Q3();
    }

    public static OnTheGoLimitsSelectCategoryFragment q4(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ProfileDpiAppLimitRule", profileDpiAppLimitRule);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        bundle.putBoolean("isEdited", true);
        OnTheGoLimitsSelectCategoryFragment onTheGoLimitsSelectCategoryFragment = new OnTheGoLimitsSelectCategoryFragment();
        onTheGoLimitsSelectCategoryFragment.setArguments(bundle);
        return onTheGoLimitsSelectCategoryFragment;
    }

    public static OnTheGoLimitsSelectCategoryFragment r4(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        bundle.putBoolean("isEdited", false);
        OnTheGoLimitsSelectCategoryFragment onTheGoLimitsSelectCategoryFragment = new OnTheGoLimitsSelectCategoryFragment();
        onTheGoLimitsSelectCategoryFragment.setArguments(bundle);
        return onTheGoLimitsSelectCategoryFragment;
    }

    private void s4() {
        ProfileSummaryBean profileSummaryBean = this.f37706dc;
        if (profileSummaryBean == null || !profileSummaryBean.getInstalledAppList().isEmpty()) {
            ((r1) this.Y).f47560c.setVisibility(8);
            ((r1) this.Y).f47561d.setVisibility(0);
            return;
        }
        ((r1) this.Y).f47560c.setVisibility(0);
        ((r1) this.Y).f47561d.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void P3(CategoryAndAppBean categoryAndAppBean) {
        if (!this.f37706dc.isShowAdvanced()) {
            super.P3(categoryAndAppBean);
        } else if (s3(getChildFragmentManager())) {
            U3(categoryAndAppBean);
        }
    }

    /* access modifiers changed from: protected */
    public void R3() {
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule();
        List<String> categoryList = this.E4.getCategoryList();
        List<String> appList = this.E4.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        profileDpiAppLimitRule.setEnable(this.E4.getEnable());
        profileDpiAppLimitRule.setCategoryList(categoryList);
        profileDpiAppLimitRule.setAppList(appList);
        OnTheGoTimeLimitsFragment f42 = OnTheGoTimeLimitsFragment.f4(this.E4, this.f36482b2, this.f37705cc);
        f42.d4(new l(this));
        f42.show(getChildFragmentManager(), OnTheGoTimeLimitsFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void U3(CategoryAndAppBean categoryAndAppBean) {
        OnTheGoLimitsSelectAppFragment c42 = OnTheGoLimitsSelectAppFragment.c4(((AtHomeProfileDetailViewModel) this.V1).s2(categoryAndAppBean.getCategoryId()), this.E4, this.f37706dc.isShowAdvanced());
        c42.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        c42.Y3(new m(this));
    }

    /* access modifiers changed from: protected */
    public void V3() {
        ((r1) this.Y).f47566i.setEmptyActionBtnText((CharSequence) null);
        ((r1) this.Y).f47566i.setVisibility(this.f37706dc.isShowAdvanced() ? 8 : 0);
        ArrayList arrayList = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values());
        Collections.sort(arrayList);
        this.E3 = new f(arrayList, this.E4);
        this.M3 = new g(this.O2, this.E4.getCategoryList(), this.E4.getAppList(), true);
        s4();
    }

    /* access modifiers changed from: protected */
    public void X3() {
        ProfileAppAccessBean appBlockList = this.f37706dc.getProfileDetailBean().getAppManagement().getAppBlockList();
        ProfileAppAccessBean alwaysAllowedList = this.f37706dc.getProfileDetailBean().getAppManagement().getAlwaysAllowedList();
        this.V2.clear();
        this.f36396w3.clear();
        if (appBlockList != null) {
            this.V2.addAll(appBlockList.getCategoryList());
            this.f36396w3.addAll(appBlockList.getAppId());
        }
        if (alwaysAllowedList != null) {
            this.V2.addAll(alwaysAllowedList.getCategoryList());
            this.f36396w3.addAll(alwaysAllowedList.getAppId());
        }
        Iterator it2 = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values()).iterator();
        while (it2.hasNext()) {
            CategoryAndAppBean categoryAndAppBean = (CategoryAndAppBean) it2.next();
            if (categoryAndAppBean != null) {
                if (this.V2.contains(categoryAndAppBean.getCategoryId())) {
                    this.f36396w3.addAll(categoryAndAppBean.getAppIdList());
                } else if (!Collections.disjoint(categoryAndAppBean.getAppIdList(), this.f36396w3)) {
                    this.V2.add(categoryAndAppBean.getCategoryId());
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Y3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36482b2 = arguments.getString(AtHomeBaseActivity.S);
            this.f37705cc = arguments.getString(OnTheGoBaseFragment.f37725o);
            if (this.S4) {
                ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) arguments.getSerializable("ProfileDpiAppLimitRule");
                this.E4 = profileDpiAppLimitRule;
                this.M4 = (ProfileDpiAppLimitRule) a.a(profileDpiAppLimitRule);
            } else {
                ProfileDpiAppLimitRule profileDpiAppLimitRule2 = new ProfileDpiAppLimitRule();
                this.E4 = profileDpiAppLimitRule2;
                profileDpiAppLimitRule2.setEnable(Boolean.TRUE);
                this.E4.setCategoryList(new ArrayList());
                this.E4.setAppList(new ArrayList());
            }
        }
        ((OnTheGoProfileDetailViewModel) this.V1).e5(this.f37705cc);
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2);
        this.f37706dc = P4;
        ((OnTheGoProfileDetailViewModel) this.V1).b5(P4.getInstalledAppList());
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
