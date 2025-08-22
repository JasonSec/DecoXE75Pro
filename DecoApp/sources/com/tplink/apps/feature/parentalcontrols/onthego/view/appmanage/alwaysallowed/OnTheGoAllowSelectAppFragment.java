package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.h;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import g8.q1;

@AndroidEntryPoint
public class OnTheGoAllowSelectAppFragment extends a {

    /* renamed from: ad  reason: collision with root package name */
    private boolean f37677ad = false;

    /* renamed from: ed  reason: collision with root package name */
    private ProfileSummaryBean f37678ed;

    /* renamed from: pc  reason: collision with root package name */
    private String f37679pc = "";

    public static OnTheGoAllowSelectAppFragment B4(CategoryAndAppBean categoryAndAppBean, ProfileDpiAppAllow profileDpiAppAllow, boolean z10, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("DpiBlockListByCategoryBean", categoryAndAppBean);
        bundle.putSerializable("AppAllowBean", profileDpiAppAllow);
        bundle.putBoolean("isModify", z10);
        bundle.putString(AtHomeBaseActivity.S, str);
        OnTheGoAllowSelectAppFragment onTheGoAllowSelectAppFragment = new OnTheGoAllowSelectAppFragment();
        onTheGoAllowSelectAppFragment.setArguments(bundle);
        return onTheGoAllowSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    public void Z3(ProfileAppMetadata profileAppMetadata) {
        if (this.f37677ad) {
            n0.g(requireActivity());
        } else {
            super.Z3(profileAppMetadata);
        }
    }

    /* access modifiers changed from: protected */
    public void e4() {
        ((q1) this.Y).f47528l.setEmptyActionBtnText((CharSequence) null);
        ((q1) this.Y).f47518b.setVisibility(this.f37677ad ? 8 : 0);
        this.f36259w3 = new h(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
        this.E3 = new g(this.V2, this.E4.getCategoryList(), this.E4.getAppList(), false);
    }

    /* access modifiers changed from: protected */
    public void t3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f37679pc = arguments.getString(AtHomeBaseActivity.S);
        }
        super.t3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void u4() {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f37679pc);
        profileUpdateParams.setTerminalId(this.f37678ed.getTerminalId());
        ProfileAppManagementBean profileAppManagementBean = new ProfileAppManagementBean();
        profileAppManagementBean.setAlwaysAllowedList(new ProfileAppAccessBean(this.E4.getAppList(), this.E4.getCategoryList()));
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        ((OnTheGoProfileDetailViewModel) this.V1).N5(profileUpdateParams);
        b.l(requireContext());
    }

    /* access modifiers changed from: protected */
    public void x3() {
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f37679pc);
        this.f37678ed = P4;
        this.f37677ad = P4.isShowAdvanced();
        super.x3();
    }
}
