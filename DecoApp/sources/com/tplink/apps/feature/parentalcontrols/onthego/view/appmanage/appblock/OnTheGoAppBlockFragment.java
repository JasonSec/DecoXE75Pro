package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.appblock;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import b7.b;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import dagger.hilt.android.AndroidEntryPoint;
import g8.p;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import z3.f;

@AndroidEntryPoint
public class OnTheGoAppBlockFragment extends a {
    private String C = "";
    private ProfileSummaryBean D;
    private ProfileAppAccessBean E;
    private ProfileAppAccessBean F;
    private c G;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(f fVar) {
        ((OnTheGoProfileDetailViewModel) this.f36480l).P5(this.C);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean != null && profileDetailBean.getProfileInfo().getProfileId().equals(this.f36478j) && profileDetailBean.getAppManagement().getAppBlockList() != null) {
            this.D = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
            E2(profileDetailBean.getAppManagement().getAppBlockList());
            ProfileAppAccessBean profileAppAccessBean = this.F;
            if (profileAppAccessBean != null) {
                this.f36322x.setAppList(profileAppAccessBean.getAppId());
                this.f36322x.setCategoryList(this.F.getCategoryList());
                ((OnTheGoProfileDetailViewModel) this.f36480l).Y4(profileDetailBean.getAppManagement().getInstalledAppList(), this.f36322x.getCategoryList(), this.f36322x.getAppList());
            }
            this.F = null;
            this.f36321w.t(this.f36322x);
            this.f36320v.v(this.f36319u);
            F2();
            p1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(k kVar) {
        w2(kVar, true);
    }

    public static OnTheGoAppBlockFragment D2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoAppBlockFragment onTheGoAppBlockFragment = new OnTheGoAppBlockFragment();
        onTheGoAppBlockFragment.setArguments(bundle);
        return onTheGoAppBlockFragment;
    }

    private void E2(ProfileAppAccessBean profileAppAccessBean) {
        this.E = profileAppAccessBean;
        if (profileAppAccessBean != null) {
            this.f36322x = new ProfileDpiFilterCategory(new ArrayList(this.E.getCategoryList()), new ArrayList(this.E.getAppId()));
        } else {
            this.E = new ProfileAppAccessBean(new ArrayList(), new ArrayList());
            this.f36322x = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
        }
        ((OnTheGoProfileDetailViewModel) this.f36480l).b5(this.D.getInstalledAppList());
        q2((String) null);
    }

    private void F2() {
        ProfileSummaryBean profileSummaryBean = this.D;
        if (profileSummaryBean == null || !profileSummaryBean.getInstalledAppList().isEmpty()) {
            ((p) this.f28066b).f47486c.setVisibility(8);
            ((p) this.f28066b).f47487d.setVisibility(0);
            return;
        }
        ((p) this.f28066b).f47486c.setVisibility(0);
        ((p) this.f28066b).f47487d.setVisibility(8);
    }

    private void w2(k<Long> kVar, boolean z10) {
        if (kVar != null && this.D.isIOSPlatform()) {
            int i10 = 8;
            if (kVar.h()) {
                ((p) this.f28066b).f47491h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                T t10 = this.f28066b;
                TPLoadingIndicator tPLoadingIndicator = ((p) t10).f47489f;
                if (!((p) t10).f47490g.g0()) {
                    i10 = 0;
                }
                tPLoadingIndicator.setVisibility(i10);
            } else {
                if (kVar.j()) {
                    this.F = new ProfileAppAccessBean(this.f36322x.getAppList(), this.f36322x.getCategoryList());
                    ((p) this.f28066b).f47489f.setVisibility(8);
                    ((p) this.f28066b).f47491h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                } else {
                    if (z10) {
                        d.w(getString(c.f.kidshield_app_list_update_fail_tip), ((p) this.f28066b).getRoot());
                    }
                    ((p) this.f28066b).f47489f.setVisibility(8);
                    ((p) this.f28066b).f47491h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.C0330c.svg_refresh, 0);
                }
                ((p) this.f28066b).f47490g.w();
            }
            if (kVar.c() != null) {
                ((p) this.f28066b).f47491h.setText(getString(c.f.kidshield_app_list_update_time, b.i(requireContext(), kVar.c().longValue())));
            }
        }
    }

    private boolean x2() {
        List<String> categoryList = this.f36322x.getCategoryList();
        List<String> appList = this.f36322x.getAppList();
        ProfileAppAccessBean profileAppAccessBean = this.E;
        if (profileAppAccessBean == null) {
            return d.o((List) null, categoryList) || d.o((List) null, appList);
        }
        return d.o(profileAppAccessBean.getCategoryList(), categoryList) || d.o(this.E.getAppId(), appList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(ProfileDpiFilterCategory profileDpiFilterCategory) {
        this.f36322x.setCategoryList(profileDpiFilterCategory.getCategoryList());
        this.f36322x.setAppList(profileDpiFilterCategory.getAppList());
        this.f36321w.t(this.f36322x);
        q2((String) null);
        this.f36320v.u(this.f36319u, this.f36322x.getCategoryList(), this.f36322x.getAppList());
        p1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.G == null) {
            this.G = new sb.c();
        }
        if (!this.G.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/appmanage/appblock/OnTheGoAppBlockFragment", "lambda$initBlockAppView$2", new Object[]{view})) && ((p) this.f28066b).f47491h.getCompoundDrawablesRelative()[2] != null) {
            ((OnTheGoProfileDetailViewModel) this.f36480l).P5(this.C);
        }
    }

    /* access modifiers changed from: protected */
    public void A1() {
        List<String> categoryList = this.f36322x.getCategoryList();
        List<String> appList = this.f36322x.getAppList();
        if (x2()) {
            ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
            profileAppManagementBean.setAppBlockList(new ProfileAppAccessBean(appList, categoryList));
            ((OnTheGoProfileDetailViewModel) this.f36480l).K5(this.f36478j, this.C, profileAppManagementBean);
            com.tplink.design.dialog.b.l(requireContext());
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        super.G1();
        ((OnTheGoProfileDetailViewModel) this.f36480l).N4().j(this, new c(this));
        ((OnTheGoProfileDetailViewModel) this.f36480l).F4().j(this, new d(this));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_BLOCKED_APPS;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return x2();
    }

    /* access modifiers changed from: protected */
    public void X1(CategoryAndAppBean categoryAndAppBean) {
        if (!this.D.isShowAdvanced()) {
            super.X1(categoryAndAppBean);
        } else if (q1()) {
            b2(categoryAndAppBean);
        }
    }

    /* access modifiers changed from: protected */
    public int a2() {
        return c.h.parent_control_blocked_apps;
    }

    /* access modifiers changed from: protected */
    public void b2(CategoryAndAppBean categoryAndAppBean) {
        OnTheGoFilterSelectAppFragment c42 = OnTheGoFilterSelectAppFragment.c4(((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryAndAppBean.getCategoryId()), this.f36322x, this.D.isShowAdvanced());
        c42.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        c42.Y3(new b(this));
    }

    /* access modifiers changed from: protected */
    public void d2() {
        ProfileSummaryBean profileSummaryBean = this.D;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            r1();
            return;
        }
        E2(this.D.getProfileDetailBean().getAppManagement().getAppBlockList());
        ((p) this.f28066b).f47492i.setEmptyActionBtnText((CharSequence) null);
        if (this.E == null) {
            this.E = new ProfileAppAccessBean(new ArrayList(), new ArrayList());
        }
        ArrayList arrayList = new ArrayList(this.E.getAppId());
        ArrayList arrayList2 = new ArrayList(this.E.getCategoryList());
        if (this.f36322x == null) {
            this.f36322x = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
        }
        ((p) this.f28066b).f47492i.setVisibility(this.D.isShowAdvanced() ? 8 : 0);
        ((p) this.f28066b).f47488e.setVisibility(this.D.isShowAdvanced() ? 8 : 0);
        if (this.D.isShowAdvanced()) {
            ((p) this.f28066b).f47485b.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), this.D.getAdvancedStatus());
        } else {
            ((p) this.f28066b).f47485b.setVisibility(8);
        }
        this.f36320v = new g(this.f36319u, arrayList2, arrayList, true);
        this.f36321w = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.d(this.f36322x);
        e2(((AtHomeProfileDetailViewModel) this.f36480l).r2());
        F2();
        p1();
        k f10 = ((OnTheGoProfileDetailViewModel) this.f36480l).F4().f();
        if (f10 != null && this.D.isIOSPlatform()) {
            if (f10.h()) {
                ((p) this.f28066b).f47489f.setVisibility(0);
            } else if (f10.j()) {
                ((p) this.f28066b).f47489f.setVisibility(8);
            } else {
                ((p) this.f28066b).f47489f.setVisibility(8);
                ((p) this.f28066b).f47491h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.C0330c.svg_refresh, 0);
                w2(f10, false);
            }
            ((p) this.f28066b).f47491h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            w2(f10, false);
        }
        if (this.D.isIOSPlatform()) {
            ((p) this.f28066b).f47491h.setVisibility(0);
            ((p) this.f28066b).f47490g.p0(true);
        } else {
            ((p) this.f28066b).f47491h.setVisibility(8);
            ((p) this.f28066b).f47490g.p0(false);
        }
        ((p) this.f28066b).f47491h.setOnClickListener(new e(this));
        ((p) this.f28066b).f47490g.P(new f(this));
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
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(x2());
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36478j = arguments.getString(OnTheGoProfileCreateFragment.M3);
            String string = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.C = string;
            ((OnTheGoProfileDetailViewModel) this.f36480l).e5(string);
            this.D = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
