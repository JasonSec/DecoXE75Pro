package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.b;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import g8.n;
import java.util.ArrayList;
import java.util.Collections;
import pb.b;

@AndroidEntryPoint
public class OnTheGoAlwaysAllowedFragment extends c {
    private String A = "";
    private ProfileSummaryBean B;

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f36266v = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        if (!(profileDpiAppAllow.getCategoryList() == null || this.f36266v.getCategoryList() == null)) {
            this.f36266v.getCategoryList().addAll(profileDpiAppAllow.getCategoryList());
        }
        if (!(profileDpiAppAllow.getAppList() == null || this.f36266v.getAppList() == null)) {
            this.f36266v.getAppList().addAll(profileDpiAppAllow.getAppList());
        }
        this.f36265u.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f36265u.setAppList(profileDpiAppAllow.getAppList());
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
        v2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f36266v = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        if (!(profileDpiAppAllow.getCategoryList() == null || this.f36266v.getCategoryList() == null)) {
            this.f36266v.getCategoryList().addAll(profileDpiAppAllow.getCategoryList());
        }
        if (!(profileDpiAppAllow.getAppList() == null || this.f36266v.getAppList() == null)) {
            this.f36266v.getAppList().addAll(profileDpiAppAllow.getAppList());
        }
        this.f36265u.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f36265u.setAppList(profileDpiAppAllow.getAppList());
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CategoryAndAppBean categoryAndAppBean, DialogInterface dialogInterface, int i10) {
        l2(categoryAndAppBean);
    }

    private void v2() {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f36478j);
        profileUpdateParams.setTerminalId(this.A);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAlwaysAllowedList(new ProfileAppAccessBean(this.f36265u.getAppList(), this.f36265u.getCategoryList()));
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        ((OnTheGoProfileDetailViewModel) this.f36480l).N5(profileUpdateParams);
    }

    public static OnTheGoAlwaysAllowedFragment w2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoAlwaysAllowedFragment onTheGoAlwaysAllowedFragment = new OnTheGoAlwaysAllowedFragment();
        onTheGoAlwaysAllowedFragment.setArguments(bundle);
        return onTheGoAlwaysAllowedFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((n) this.f28066b).f47426d.setText(c.f.parent_control_dpi_always_allowed_tip);
        if (this.B.isShowAdvanced()) {
            ((n) this.f28066b).f47425c.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), this.B.getAdvancedStatus());
            return;
        }
        ((n) this.f28066b).f47425c.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_ALWAYS_ALLOWED_APPS;
    }

    /* access modifiers changed from: protected */
    public void X1(CategoryAndAppBean categoryAndAppBean) {
        OnTheGoAllowSelectAppFragment B4 = OnTheGoAllowSelectAppFragment.B4(((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryAndAppBean.getCategoryId()), this.f36265u, true, this.f36478j);
        B4.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        B4.x4(new l(this));
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        OnTheGoAllowSelectCategoryFragment B4 = OnTheGoAllowSelectCategoryFragment.B4(this.f36265u, this.f36478j, this.A);
        B4.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        B4.m4(new n(this));
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        if (this.f36265u == null) {
            this.f36265u = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        }
        b bVar = new b(this.f36265u);
        this.f36264t = bVar;
        bVar.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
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
    public void l2(CategoryAndAppBean categoryAndAppBean) {
        String categoryId = categoryAndAppBean.getCategoryId();
        ProfileDpiAppAllow profileDpiAppAllow = this.f36265u;
        if (profileDpiAppAllow != null) {
            if (profileDpiAppAllow.getCategoryList() == null) {
                this.f36265u.setCategoryList(new ArrayList());
            }
            if (this.f36265u.getAppList() == null) {
                this.f36265u.setAppList(new ArrayList());
            }
            this.f36266v = new ProfileDpiAppAllow(new ArrayList(this.f36265u.getCategoryList()), new ArrayList(this.f36265u.getAppList()));
            if (this.f36265u.getCategoryList().contains(categoryId)) {
                this.f36265u.getCategoryList().remove(categoryId);
            } else {
                CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryId);
                if (s22 != null) {
                    this.f36265u.getAppList().removeAll(s22.getAppIdList());
                }
            }
            Collections.sort(this.f36265u.getCategoryList());
            Collections.sort(this.f36265u.getAppList());
            this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
            v2();
        }
    }

    /* access modifiers changed from: protected */
    public void n2(CategoryAndAppBean categoryAndAppBean) {
        if (categoryAndAppBean != null) {
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.f.kid_shield_delete_rule).B(c.k.common_delete, new m(this, categoryAndAppBean)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36478j = arguments.getString(OnTheGoProfileCreateFragment.M3);
            String string = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.A = string;
            ((OnTheGoProfileDetailViewModel) this.f36480l).e5(string);
            this.B = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        }
        ProfileSummaryBean profileSummaryBean = this.B;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            r1();
            return;
        }
        ProfileAppAccessBean alwaysAllowedList = this.B.getProfileDetailBean().getAppManagement().getAlwaysAllowedList();
        if (alwaysAllowedList != null) {
            this.f36265u = new ProfileDpiAppAllow(new ArrayList(alwaysAllowedList.getCategoryList()), new ArrayList(alwaysAllowedList.getAppId()));
        } else {
            this.f36265u = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        }
        ((OnTheGoProfileDetailViewModel) this.f36480l).b5(this.B.getInstalledAppList());
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
