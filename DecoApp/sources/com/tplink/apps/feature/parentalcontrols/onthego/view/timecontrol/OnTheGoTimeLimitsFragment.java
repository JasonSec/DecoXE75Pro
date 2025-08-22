package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.x;

@AndroidEntryPoint
public class OnTheGoTimeLimitsFragment extends e {
    private String B = "";
    private ProfileSummaryBean C;

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    public static OnTheGoTimeLimitsFragment w2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoTimeLimitsFragment onTheGoTimeLimitsFragment = new OnTheGoTimeLimitsFragment();
        onTheGoTimeLimitsFragment.setArguments(bundle);
        return onTheGoTimeLimitsFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((x) this.f28066b).f47711f.setText(c.f.kid_shield_time_limit_note);
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        if (P4.isShowAdvanced()) {
            ((x) this.f28066b).f47707b.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), P4.getAdvancedStatus());
            return;
        }
        ((x) this.f28066b).f47707b.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_TIME_LIMTS;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
            return super.Q0();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public l Y1() {
        return this.f37114t;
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
        MenuItem menuItem;
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced() || (menuItem = this.f36481m) == null) {
            super.p1();
        } else {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null) {
            this.B = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
        ((OnTheGoProfileDetailViewModel) this.f36480l).e5(this.B);
        this.C = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
    }

    /* access modifiers changed from: protected */
    public void s2() {
        OnTheGoWorkdayEditFragment d42 = OnTheGoWorkdayEditFragment.d4(this.f36478j, this.B);
        d42.b4(new m(this));
        d42.show(getChildFragmentManager(), OnTheGoWorkdayEditFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
