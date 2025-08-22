package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import b7.b;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.a;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import z3.f;

@AndroidEntryPoint
public class OnTheGoAllowSelectCategoryFragment extends b {
    private ProfileSummaryBean P7;
    private ProfileDpiAppAllow P9;
    private String S7 = "";

    /* renamed from: sa  reason: collision with root package name */
    private c f37680sa;

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean != null && profileDetailBean.getProfileInfo().getProfileId().equals(this.f36482b2)) {
            ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2);
            this.P7 = P4;
            ((OnTheGoProfileDetailViewModel) this.V1).b5(P4.getInstalledAppList());
            ProfileDpiAppAllow profileDpiAppAllow = this.P9;
            if (profileDpiAppAllow != null) {
                this.E3 = profileDpiAppAllow;
                ((OnTheGoProfileDetailViewModel) this.V1).Y4(profileDetailBean.getAppManagement().getInstalledAppList(), this.E3.getCategoryList(), this.E3.getAppList());
            }
            this.P9 = null;
            this.V2.p(this.E3);
            C4();
            this.f36262w3.v(this.O2);
            R3();
        }
    }

    public static OnTheGoAllowSelectCategoryFragment B4(ProfileDpiAppAllow profileDpiAppAllow, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("AppAllowBean", profileDpiAppAllow);
        bundle.putString("OwnerId", str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoAllowSelectCategoryFragment onTheGoAllowSelectCategoryFragment = new OnTheGoAllowSelectCategoryFragment();
        onTheGoAllowSelectCategoryFragment.setArguments(bundle);
        return onTheGoAllowSelectCategoryFragment;
    }

    private void C4() {
        ProfileSummaryBean profileSummaryBean = this.P7;
        if (profileSummaryBean == null || !profileSummaryBean.getInstalledAppList().isEmpty()) {
            ((r1) this.Y).f47560c.setVisibility(8);
            ((r1) this.Y).f47561d.setVisibility(0);
            return;
        }
        ((r1) this.Y).f47560c.setVisibility(0);
        ((r1) this.Y).f47561d.setVisibility(8);
    }

    private void R3() {
        h2(Boolean.valueOf(v4()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.f37680sa == null) {
            this.f37680sa = new c();
        }
        if (!this.f37680sa.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/appmanage/alwaysallowed/OnTheGoAllowSelectCategoryFragment", "lambda$initView$0", new Object[]{view})) && ((r1) this.Y).f47565h.getCompoundDrawablesRelative()[2] != null) {
            ((OnTheGoProfileDetailViewModel) this.V1).P5(this.S7);
        }
    }

    private void u4(k<Long> kVar, boolean z10) {
        if (kVar != null && this.P7.isIOSPlatform()) {
            int i10 = 8;
            if (kVar.h()) {
                ((r1) this.Y).f47565h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                T t10 = this.Y;
                TPLoadingIndicator tPLoadingIndicator = ((r1) t10).f47563f;
                if (!((r1) t10).f47564g.g0()) {
                    i10 = 0;
                }
                tPLoadingIndicator.setVisibility(i10);
            } else {
                if (kVar.j()) {
                    this.P9 = this.E3;
                    ((r1) this.Y).f47563f.setVisibility(8);
                    ((r1) this.Y).f47565h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                } else {
                    if (z10) {
                        com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(getDialog(), getString(c.f.kidshield_app_list_update_fail_tip));
                    }
                    ((r1) this.Y).f47563f.setVisibility(8);
                    ((r1) this.Y).f47565h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.C0330c.svg_refresh, 0);
                }
                ((r1) this.Y).f47564g.w();
            }
            if (kVar.c() != null) {
                ((r1) this.Y).f47565h.setText(getString(c.f.kidshield_app_list_update_time, b.i(requireContext(), kVar.c().longValue())));
            }
        }
    }

    private boolean v4() {
        ArrayList arrayList = new ArrayList();
        if (this.E3.getCategoryList() != null) {
            arrayList.addAll(this.E3.getCategoryList());
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.E3.getAppList() != null) {
            arrayList2.addAll(this.E3.getAppList());
        }
        ProfileAppAccessBean alwaysAllowedList = this.P7.getProfileDetailBean().getAppManagement().getAlwaysAllowedList();
        if (alwaysAllowedList == null) {
            return com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(new ArrayList(), arrayList) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(new ArrayList(), arrayList2);
        }
        List<String> categoryList = alwaysAllowedList.getCategoryList();
        List<String> appId = alwaysAllowedList.getAppId();
        Collections.sort(categoryList);
        Collections.sort(appId);
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(categoryList, arrayList) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(appId, arrayList2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(ProfileDpiAppAllow profileDpiAppAllow) {
        this.E3.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.E3.setAppList(profileDpiAppAllow.getAppList());
        this.V2.p(this.E3);
        n4((String) null);
        this.f36262w3.u(this.O2, this.E3.getCategoryList(), this.E3.getAppList());
        R3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(f fVar) {
        ((OnTheGoProfileDetailViewModel) this.V1).P5(this.S7);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(k kVar) {
        u4(kVar, true);
    }

    /* access modifiers changed from: protected */
    public void Q3(CategoryAndAppBean categoryAndAppBean) {
        if (this.P7.isShowAdvanced()) {
            U3(categoryAndAppBean);
        } else {
            super.Q3(categoryAndAppBean);
        }
    }

    /* access modifiers changed from: protected */
    public void S3() {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f36482b2);
        profileUpdateParams.setTerminalId(this.S7);
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAlwaysAllowedList(new ProfileAppAccessBean(this.E3.getAppList(), this.E3.getCategoryList()));
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        if (v4()) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            ((OnTheGoProfileDetailViewModel) this.V1).N5(profileUpdateParams);
            return;
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(CategoryAndAppBean categoryAndAppBean) {
        OnTheGoAllowSelectAppFragment B4 = OnTheGoAllowSelectAppFragment.B4(((AtHomeProfileDetailViewModel) this.V1).s2(categoryAndAppBean.getCategoryId()), this.E3, false, this.f36482b2);
        B4.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        B4.x4(new i(this));
    }

    /* access modifiers changed from: protected */
    public void V3() {
        if (v4()) {
            new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new j(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void W3() {
        ((r1) this.Y).f47566i.setEmptyActionBtnText((CharSequence) null);
        ((r1) this.Y).f47566i.setVisibility(this.P7.isShowAdvanced() ? 8 : 0);
        ArrayList arrayList = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values());
        Collections.sort(arrayList);
        this.V2 = new a(arrayList, this.E3);
        this.f36262w3 = new g(this.O2, this.E3.getCategoryList(), this.E3.getAppList(), true);
        C4();
    }

    /* access modifiers changed from: protected */
    public void X3() {
        super.X3();
        a2(false);
    }

    /* access modifiers changed from: protected */
    public void Y3() {
        super.Y3();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.S7 = string;
            ((OnTheGoProfileDetailViewModel) this.V1).e5(string);
            ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2);
            this.P7 = P4;
            ((OnTheGoProfileDetailViewModel) this.V1).b5(P4.getInstalledAppList());
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        super.x3();
        k f10 = ((OnTheGoProfileDetailViewModel) this.V1).F4().f();
        if (f10 != null && this.P7.isIOSPlatform()) {
            if (f10.h()) {
                ((r1) this.Y).f47563f.setVisibility(0);
            } else if (f10.j()) {
                ((r1) this.Y).f47563f.setVisibility(8);
            } else {
                ((r1) this.Y).f47563f.setVisibility(8);
                ((r1) this.Y).f47565h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.C0330c.svg_refresh, 0);
                u4(f10, false);
            }
            ((r1) this.Y).f47565h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            u4(f10, false);
        }
        if (this.P7.isIOSPlatform()) {
            ((r1) this.Y).f47565h.setVisibility(0);
            ((r1) this.Y).f47564g.p0(true);
        } else {
            ((r1) this.Y).f47565h.setVisibility(8);
            ((r1) this.Y).f47564g.p0(false);
        }
        ((r1) this.Y).f47565h.setOnClickListener(new e(this));
        ((r1) this.Y).f47564g.P(new f(this));
    }

    /* access modifiers changed from: protected */
    public void z3() {
        super.z3();
        ((OnTheGoProfileDetailViewModel) this.V1).F4().j(getViewLifecycleOwner(), new g(this));
        ((OnTheGoProfileDetailViewModel) this.V1).N4().j(getViewLifecycleOwner(), new h(this));
    }
}
