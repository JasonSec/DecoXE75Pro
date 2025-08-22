package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.lifecycle.a1;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.k;

@AndroidEntryPoint
public class OnTheGoBedtimeFragment extends b {
    private String D = "";
    private ProfileSummaryBean E;

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    public static OnTheGoBedtimeFragment V2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoBedtimeFragment onTheGoBedtimeFragment = new OnTheGoBedtimeFragment();
        onTheGoBedtimeFragment.setArguments(bundle);
        return onTheGoBedtimeFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((k) this.f28066b).f47351d.setText(c.f.kid_shield_bed_time_note);
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        if (P4.isShowAdvanced()) {
            ((k) this.f28066b).f47349b.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), P4.getAdvancedStatus());
            return;
        }
        ((k) this.f28066b).f47349b.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_BED_TIME;
    }

    /* access modifiers changed from: protected */
    public void O2() {
        OnTheGoWorkdayEditFragment d42 = OnTheGoWorkdayEditFragment.d4(this.f36478j, this.D);
        d42.b4(new h(this));
        d42.show(getChildFragmentManager(), OnTheGoWorkdayEditFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        ProfileSummaryBean profileSummaryBean = this.E;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
            return super.Q0();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void Q2(int i10) {
        ((AtHomeProfileDetailViewModel) this.f36480l).W3(this.f37094t);
        getParentFragmentManager().u().y(this).f(c.d.parental_control_container, OnTheGoBedtimeEditFragment.o2(i10, this.f36478j)).o((String) null).r();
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
    public d i2() {
        return this.f37094t;
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem;
        ProfileSummaryBean profileSummaryBean = this.E;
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
            this.D = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
        ((OnTheGoProfileDetailViewModel) this.f36480l).e5(this.D);
        this.E = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public a1 w1() {
        return getActivity() != null ? requireActivity() : this;
    }
}
