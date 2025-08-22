package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.util.n;
import com.bumptech.glide.k;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.OnTheGoProfileAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.client.OnTheGoClientActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileInternetContentBean;
import com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import dagger.hilt.android.AndroidEntryPoint;
import g8.g;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class OnTheGoProfileInfoActivity extends d {
    private boolean V1 = true;

    /* renamed from: b2  reason: collision with root package name */
    private c f37944b2;

    /* renamed from: x1  reason: collision with root package name */
    private String f37945x1 = "";

    /* renamed from: y1  reason: collision with root package name */
    private ProfileSummaryBean f37946y1;

    /* access modifiers changed from: private */
    public /* synthetic */ void R5(String str) {
        this.Q.T0(str);
        l5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S5(n nVar) {
        ProfileSummaryBean profileSummaryBean;
        String profileName;
        String str;
        ProfileSummaryBean profileSummaryBean2;
        b.d();
        Boolean bool = nVar != null ? (Boolean) nVar.f9452a : null;
        int i10 = -1;
        if (bool == null || !bool.booleanValue()) {
            if (nVar != null) {
                i10 = ((Integer) nVar.f9453b).intValue();
            }
            if (i10 == -16024 && (profileSummaryBean2 = this.f37946y1) != null) {
                profileName = profileSummaryBean2.getProfileName();
                str = TerminalInfoBean.AdvancedStatus.PRESUPERVISED;
            } else if (i10 != -16027 || (profileSummaryBean = this.f37946y1) == null) {
                b.k(this, Integer.valueOf(c.k.common_failed), (CharSequence) null);
                return;
            } else {
                profileName = profileSummaryBean.getProfileName();
                str = TerminalInfoBean.AdvancedStatus.SUPERVISED;
            }
            n0.h(this, profileName, str);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("remove_owner", true);
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T5(ProfileDetailBean profileDetailBean) {
        String str;
        b.d();
        if (profileDetailBean == null || (str = this.P) == null || !str.equals(profileDetailBean.getProfileInfo().getProfileId())) {
            ProfileSummaryBean profileSummaryBean = this.f37946y1;
            if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
                this.V1 = false;
                d.w(getString(c.k.common_failed), ((g) this.J).getRoot());
                z1().postDelayed(new b1(this), 2000);
                return;
            }
            return;
        }
        this.f37946y1 = ((OnTheGoProfileDetailViewModel) this.M).P4(this.P);
        a c02 = ((AtHomeProfileDetailViewModel) this.M).c0(this.P);
        this.Q = c02;
        if (c02 != null) {
            l5();
            if (this.Q.L() != null) {
                x5(this.Z.f47154g, Boolean.TRUE.equals(this.Q.L().l()), this.Q.L().m());
            }
            if (this.Q.i0() != null) {
                x5(this.Z.f47166s, Boolean.TRUE.equals(this.Q.i0().o()), this.Q.i0().q());
            }
            if (this.Q.V() != null) {
                x5(this.Z.f47160m, Boolean.TRUE.equals(this.Q.V().o()), this.Q.V().s());
            }
        }
        u5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U5(String str) {
        if (str != null && str.equals(this.f37945x1)) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V5(DialogInterface dialogInterface, int i10) {
        if (this.f37946y1.isAdvancedDevice()) {
            n0.h(this, this.Q.getName(), this.f37946y1.getAdvancedStatus());
            return;
        }
        b.n(this, (Integer) null, (CharSequence) null);
        ((OnTheGoProfileDetailViewModel) this.M).Q5(this.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W5(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$0", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X5(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$1", new Object[]{view}))) {
            P3(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y5(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$10", new Object[]{view}))) {
            P3(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z5(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$11", new Object[]{view}))) {
            P3(9);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$12", new Object[]{view}))) {
            d5();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$2", new Object[]{view}))) {
            P3(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$3", new Object[]{view}))) {
            P3(10);
        }
    }

    private void d5() {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).d(true).K(getString(c.f.kid_shield_remove_profile_message_title)).n(getString(c.f.kid_shield_remove_profile_note)).B(c.k.common_delete, new e1(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        V1("CategoryKSPManagement", KidShieldAnalysis.ACTION_CATEGORY_KSP_DELETE_PROFILE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$4", new Object[]{view}))) {
            P3(11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$5", new Object[]{view}))) {
            P3(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$6", new Object[]{view}))) {
            P3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$7", new Object[]{view}))) {
            P3(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$8", new Object[]{view}))) {
            P3(6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i6(View view) {
        if (this.f37944b2 == null) {
            this.f37944b2 = new sb.c();
        }
        if (!this.f37944b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileInfoActivity", "lambda$updateInfoViewPro$9", new Object[]{view}))) {
            P3(7);
        }
    }

    private void j6(StringBuilder sb2, int i10) {
        if (!TextUtils.isEmpty(sb2.toString())) {
            sb2.append(", ");
        }
        sb2.append(getString(i10));
    }

    private void k5() {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            this.Z.f47151d.setLabelText((String) null);
            int C4 = ((OnTheGoProfileDetailViewModel) this.M).C4(this.f37946y1.getProfileDetailBean().getAppManagement().getAppBlockList());
            if (C4 == 0) {
                this.Z.f47151d.setContentText(c.k.m6_iot_space_detail_display_none);
            } else if (C4 == 1) {
                this.Z.f47151d.setContentText(getString(c.h.parent_control_1_app_blocked, new Object[]{1}));
            } else {
                this.Z.f47151d.setContentText(getString(c.h.parent_control_apps_blocked, new Object[]{Integer.valueOf(C4)}));
            }
        }
    }

    private void k6() {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            int C4 = ((OnTheGoProfileDetailViewModel) this.M).C4(this.f37946y1.getProfileDetailBean().getAppManagement().getAlwaysAllowedList());
            if (C4 == 0) {
                this.Z.f47150c.setContentText(c.k.m6_iot_space_detail_display_none);
            } else if (C4 == 1) {
                this.Z.f47150c.setContentText(getString(c.h.parent_control_dpi_allowed_app_note, new Object[]{1}));
            } else {
                this.Z.f47150c.setContentText(getString(c.h.parent_control_dpi_allowed_apps_note, new Object[]{Integer.valueOf(C4)}));
            }
        }
    }

    private void l6() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            ProfileAppLimitBean appLimit = this.f37946y1.getProfileDetailBean().getAppManagement().getAppLimit();
            if (appLimit == null || !appLimit.isEnable() || appLimit.getAppLimitRule() == null || appLimit.getAppLimitRule().isEmpty()) {
                tPTwoLineItemView = this.Z.f47152e;
                i10 = c.k.common_off;
            } else {
                tPTwoLineItemView = this.Z.f47152e;
                i10 = c.k.common_on;
            }
            tPTwoLineItemView.setContentText(i10);
        }
    }

    private void m5() {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            if (this.f37946y1.getProfileBlackWebsiteList() == null || this.f37946y1.getProfileBlackWebsiteList().isEmpty()) {
                this.Z.f47156i.setContentText(c.k.m6_iot_space_detail_display_none);
            } else {
                this.Z.f47156i.setContentText(b5(this.f37946y1.getProfileBlackWebsiteList().size()));
            }
        }
    }

    private void m6() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null && this.f37946y1.getProfileDetailBean().getInternetContent() != null) {
            if (Boolean.TRUE.equals(this.f37946y1.getProfileDetailBean().getInternetContent().getSafeSearch())) {
                tPTwoLineItemView = this.Z.f47162o;
                i10 = c.k.common_on;
            } else {
                tPTwoLineItemView = this.Z.f47162o;
                i10 = c.k.common_off;
            }
            tPTwoLineItemView.setContentText(i10);
        }
    }

    private void n6() {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            ProfileSystemPermissionBean systemPermission = this.f37946y1.getProfileDetailBean().getSystemPermission();
            StringBuilder sb2 = new StringBuilder();
            if (!systemPermission.isAppInstallment()) {
                sb2.append(getString(c.f.system_permission_app_installment_title));
            }
            if (!systemPermission.isAppRemoval()) {
                j6(sb2, c.f.system_permission_app_removal_title);
            }
            if (this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getInAppPurchases())) {
                j6(sb2, c.f.system_permission_app_purchase_title);
            }
            if (this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getSiri())) {
                j6(sb2, c.f.system_permission_app_siri_title);
            }
            if (this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getAirDrop())) {
                j6(sb2, c.f.system_permission_air_drop_title);
            }
            if (this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getPasscodeChange())) {
                j6(sb2, c.f.system_permission_passcode_change_title);
            }
            if (this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getFactoryReset())) {
                j6(sb2, c.f.system_permission_reset_title);
            }
            if (!this.f37946y1.isIOSPlatform() && Boolean.FALSE.equals(systemPermission.getDeviceSetting())) {
                j6(sb2, c.f.system_permission_device_setting_title);
            }
            if (this.f37946y1.isIOSPlatform() && !systemPermission.isAdTracking()) {
                j6(sb2, c.f.system_permission_ad_track_title);
            }
            if (!systemPermission.isTimeChanges()) {
                j6(sb2, c.f.system_permission_time_change_title);
            }
            if (TextUtils.isEmpty(sb2.toString())) {
                sb2.append(getString(c.f.system_management_tip));
            }
            this.Z.f47165r.setContentText(sb2.toString());
        }
    }

    private void o6() {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null) {
            ProfileInternetContentBean.WebFilteringBean webFiltering = this.f37946y1.getProfileDetailBean().getInternetContent().getWebFiltering();
            StringBuilder sb2 = new StringBuilder(getString(c.k.home_care_antivirus_malicious_content));
            if (Boolean.TRUE.equals(webFiltering.getExplicitContent())) {
                sb2.append(", ");
                sb2.append(getString(c.f.kid_shield_web_filter_explicit_dlg_msg));
            }
            this.Z.f47159l.getDivider().setVisibility((((AtHomeProfileDetailViewModel) this.M).I0() || ((AtHomeProfileDetailViewModel) this.M).K0()) ? 0 : 8);
            this.Z.f47159l.setContentText(sb2.toString());
        }
    }

    private void p6() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null && profileSummaryBean.getProfileDetailBean() != null && this.f37946y1.getProfileDetailBean().getInternetContent() != null) {
            if (Boolean.TRUE.equals(this.f37946y1.getProfileDetailBean().getInternetContent().getYouTubeRestricted())) {
                tPTwoLineItemView = this.Z.f47167t;
                i10 = c.k.common_on;
            } else {
                tPTwoLineItemView = this.Z.f47167t;
                i10 = c.k.common_off;
            }
            tPTwoLineItemView.setContentText(i10);
        }
    }

    private void q6(String str) {
        ProfileSummaryBean profileSummaryBean = this.f37946y1;
        if (profileSummaryBean != null) {
            W1("CategoryKSPManagement", str, new OnTheGoProfileAnalysisBean(profileSummaryBean.getTerminalModel(), this.f37946y1.getTerminalSystemVersion()).toString());
        }
    }

    /* access modifiers changed from: protected */
    public void P3(int i10) {
        Intent intent = new Intent(this, OnTheGoContainerActivity.class);
        intent.putExtra(OnTheGoContainerActivity.f37938y1, i10);
        intent.putExtra(OnTheGoProfileCreateFragment.M3, this.P);
        intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37945x1);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void R3() {
        OnTheGoProfileSettingFragment c52 = OnTheGoProfileSettingFragment.c5(this.P, this.f37945x1);
        c52.H4(new f1(this));
        c52.show(B0(), OnTheGoProfileSettingFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void S3() {
        Intent intent = new Intent(this, OnTheGoClientActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.P);
        startActivity(intent);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return !this.V1 || super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.P = extras.getString(OnTheGoProfileCreateFragment.M3);
                this.f37945x1 = extras.getString(OnTheGoBaseFragment.f37725o);
                ((OnTheGoProfileDetailViewModel) this.M).c5(this.P);
                ((OnTheGoProfileDetailViewModel) this.M).e5(this.f37945x1);
            }
            String str = this.P;
            if (str != null) {
                this.f37946y1 = ((OnTheGoProfileDetailViewModel) this.M).P4(str);
            }
            ProfileSummaryBean profileSummaryBean = this.f37946y1;
            if (profileSummaryBean == null) {
                finish();
            } else if (profileSummaryBean.getProfileDetailBean() == null) {
                ((OnTheGoProfileDetailViewModel) this.M).O4();
                com.tplink.design.dialog.b.m(this, Integer.valueOf(c.k.common_loading));
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l5() {
        ((g) this.J).f47277i.setText(this.Q.getName());
        String Q = ((AtHomeProfileDetailViewModel) this.M).Q(this.P);
        if (Q != null) {
            ((k) ((k) com.bumptech.glide.c.H(this).p(Integer.valueOf(n0.e(Q))).z0(com.tplink.libtputility.platform.a.b(this, 76.0f))).k()).u1(((g) this.J).f47276h);
        }
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((OnTheGoProfileDetailViewModel) this.M).e5(this.f37945x1);
        ((OnTheGoProfileDetailViewModel) this.M).I4().j(this, new s0(this));
        ((OnTheGoProfileDetailViewModel) this.M).N4().j(this, new c1(this));
        ((OnTheGoProfileDetailViewModel) this.M).R4().j(this, new d1(this));
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        q6(KidShieldAnalysis.ACTION_KSP_EXIT);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        q6(KidShieldAnalysis.ACTION_KSP_ENTRY);
    }

    /* access modifiers changed from: protected */
    public void t5() {
        u5();
        this.Z.f47157j.setVisibility(0);
        this.Z.f47158k.setTitleText(c.k.smart_iot_device_info);
        this.Z.f47158k.setOnClickListener(new g1(this));
        this.Z.f47159l.setTitleText(c.h.kid_shield_web_filter_title);
        this.Z.f47159l.setContentText(c.k.home_care_antivirus_malicious_content);
        this.Z.f47159l.setOnClickListener(new k1(this));
        this.Z.f47156i.setOnClickListener(new t0(this));
        this.Z.f47162o.setVisibility(((AtHomeProfileDetailViewModel) this.M).I0() ? 0 : 8);
        this.Z.f47162o.setOnClickListener(new u0(this));
        this.Z.f47167t.setVisibility(((AtHomeProfileDetailViewModel) this.M).K0() ? 0 : 8);
        this.Z.f47167t.setOnClickListener(new v0(this));
        this.Z.f47153f.setVisibility(0);
        this.Z.f47151d.setOnClickListener(new w0(this));
        this.Z.f47152e.setOnClickListener(new x0(this));
        this.Z.f47152e.setVisibility(this.f37946y1.isIOSPlatform() ? 8 : 0);
        this.Z.f47150c.setOnClickListener(new y0(this));
        this.Z.f47154g.setOnClickListener(new z0(this));
        this.Z.f47166s.setOnClickListener(new a1(this));
        this.Z.f47160m.setOnClickListener(new h1(this));
        this.Z.f47165r.setContentText(c.f.system_management_tip);
        this.Z.f47165r.getContent().setMaxLines(5);
        this.Z.f47164q.setVisibility(0);
        this.Z.f47164q.setOnClickListener(new i1(this));
        if (this.f37946y1.isShowAdvanced()) {
            this.Z.f47149b.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.M).a5(B0(), this.f37946y1.getAdvancedStatus());
        } else {
            this.Z.f47149b.setVisibility(8);
        }
        this.Z.f47161n.setOnClickListener(new j1(this));
        this.Z.f47151d.getEndIcon().setVisibility(8);
        this.Z.f47150c.getEndIcon().setVisibility(8);
        this.Z.f47152e.getEndIcon().setVisibility(8);
        this.Z.f47162o.getEndIcon().setVisibility(8);
        this.Z.f47167t.getEndIcon().setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void u5() {
        ((OnTheGoProfileDetailViewModel) this.M).b5(this.f37946y1.getInstalledAppList());
        o6();
        m5();
        m6();
        p6();
        k5();
        l6();
        k6();
        n6();
    }
}
