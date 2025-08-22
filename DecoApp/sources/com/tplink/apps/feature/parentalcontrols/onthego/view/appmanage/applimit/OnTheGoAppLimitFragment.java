package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CompoundButton;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitRule;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import g8.o;
import java.util.ArrayList;
import java.util.Objects;

@AndroidEntryPoint
public class OnTheGoAppLimitFragment extends a {
    private String B = "";
    private ProfileSummaryBean C;

    private void A2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        profileDpiAppLimitRule.setCategoryList(profileDpiAppLimitRule.getCategoryList() == null ? new ArrayList() : new ArrayList(profileDpiAppLimitRule.getCategoryList()));
        profileDpiAppLimitRule.setAppList(profileDpiAppLimitRule.getAppList() == null ? new ArrayList() : new ArrayList(profileDpiAppLimitRule.getAppList()));
    }

    private void n2() {
        int i10 = 0;
        if (this.f36377t.f47464h.getActionSwitch().r()) {
            this.f36377t.f47464h.getActionSwitch().setStateLoading(false);
            this.f36377t.f47464h.getActionSwitch().setChecked(this.f36379v.g());
        }
        this.f36377t.f47458b.setVisibility((this.f36379v.g() || this.f36379v.f() == null || this.f36379v.f().isEmpty()) ? 0 : 8);
        MaterialCardView materialCardView = this.f36377t.f47462f;
        if (!this.f36379v.g()) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f36377t.f47464h.getActionSwitch().setStateLoading(true);
            x2(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            b.d();
            d.w(getString(c.k.common_failed_to_save_changes, getString(c.f.parent_control_app_limits)), ((o) this.f28066b).getRoot());
            n2();
            return;
        }
        b.t(requireContext(), Integer.valueOf(c.k.common_succeeded));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(ProfileDetailBean profileDetailBean) {
        String str;
        if (!(profileDetailBean == null || (str = this.f36478j) == null || !str.equals(profileDetailBean.getProfileInfo().getProfileId()))) {
            this.C = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
            z2(profileDetailBean.getAppManagement().getAppLimit());
            this.f36377t.f47465i.setVisibility((this.f36379v.f() == null || this.f36379v.f().isEmpty()) ? 8 : 0);
            this.f36377t.f47464h.getActionSwitch().setStateLoading(false);
            this.f36377t.f47464h.getActionSwitch().setChecked(this.f36379v.g());
            this.f36378u.p(this.f36379v);
        }
        n2();
    }

    private void x2(boolean z10) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f36478j);
        profileUpdateParams.setTerminalId(this.B);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        ProfileAppLimitBean profileAppLimitBean = new ProfileAppLimitBean();
        profileAppLimitBean.setEnable(z10);
        profileAppManagementBean.setAppLimit(profileAppLimitBean);
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        ((OnTheGoProfileDetailViewModel) this.f36480l).N5(profileUpdateParams);
    }

    public static OnTheGoAppLimitFragment y2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoAppLimitFragment onTheGoAppLimitFragment = new OnTheGoAppLimitFragment();
        onTheGoAppLimitFragment.setArguments(bundle);
        return onTheGoAppLimitFragment;
    }

    private void z2(ProfileAppLimitBean profileAppLimitBean) {
        if (profileAppLimitBean != null) {
            if (profileAppLimitBean.getAppLimitRule() == null) {
                profileAppLimitBean.setAppLimitRule(new ArrayList());
            }
            ArrayList arrayList = new ArrayList();
            for (ProfileAppLimitRule p10 : profileAppLimitBean.getAppLimitRule()) {
                arrayList.add(n0.p(p10));
            }
            this.f36379v = new e(Boolean.valueOf(profileAppLimitBean.isEnable()), arrayList);
            return;
        }
        this.f36379v = new e(Boolean.FALSE, new ArrayList());
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new g(this));
        ((OnTheGoProfileDetailViewModel) this.f36480l).N4().j(this, new h(this));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_APP_TIME_LIMITS;
    }

    /* access modifiers changed from: protected */
    public void X1(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (this.f36379v.f() != null) {
            for (ProfileDpiAppLimitRule next : this.f36379v.f()) {
                if (!(next.getId() == null || profileDpiAppLimitRule.getId() == null || !next.getId().equals(profileDpiAppLimitRule.getId()))) {
                    A2(next);
                    Intent intent = new Intent(requireContext(), OnTheGoEditLimitsActivity.class);
                    intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
                    intent.putExtra(OnTheGoBaseFragment.f37725o, this.B);
                    intent.putExtra("ProfileDpiAppLimitRule", next);
                    startActivity(intent);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Y1(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (this.f36379v.f() != null) {
            for (ProfileDpiAppLimitRule id2 : this.f36379v.f()) {
                if (Objects.equals(id2.getId(), profileDpiAppLimitRule.getId())) {
                    X1(profileDpiAppLimitRule);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        OnTheGoLimitsSelectCategoryFragment.r4(this.f36478j, this.B).show(getParentFragmentManager(), OnTheGoLimitsSelectCategoryFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void a2() {
        if (this.f36379v == null) {
            this.f36379v = new e(Boolean.FALSE, new ArrayList());
        }
        this.f36377t.f47465i.setVisibility((this.f36379v.f() == null || this.f36379v.f().isEmpty()) ? 8 : 0);
        this.f36377t.f47461e.setText(getString(c.f.parent_control_dpi_app_limits_tip, this.C.getProfileName()));
        this.f36378u = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.c(this.f36379v, this.C.getInstalledAppList());
        q2(((AtHomeProfileDetailViewModel) this.f36480l).r2());
        this.f36377t.f47464h.setActionCheckedChangeListener(new f(this));
        n2();
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_EXIT);
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_ENTRY);
        }
    }

    /* access modifiers changed from: protected */
    public void m2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ProfileAppLimitBean appLimit = this.C.getProfileDetailBean().getAppManagement().getAppLimit();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppLimitRule next : appLimit.getAppLimitRule()) {
            if (next.getLimitRuleId() == null || !next.getLimitRuleId().equals(profileDpiAppLimitRule.getId())) {
                arrayList.add(next);
            }
        }
        appLimit.setAppLimitRule(arrayList);
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f36478j);
        profileUpdateParams.setTerminalId(this.B);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAppLimit(appLimit);
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        ((OnTheGoProfileDetailViewModel) this.f36480l).N5(profileUpdateParams);
        b.l(requireContext());
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36478j = arguments.getString(OnTheGoProfileCreateFragment.M3);
            String string = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.B = string;
            ((OnTheGoProfileDetailViewModel) this.f36480l).e5(string);
            this.C = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        }
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            r1();
            return;
        }
        z2(this.C.getProfileDetailBean().getAppManagement().getAppLimit());
        ((OnTheGoProfileDetailViewModel) this.f36480l).b5(this.C.getInstalledAppList());
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
