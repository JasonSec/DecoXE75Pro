package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.lifecycle.a1;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.t;
import java.util.Objects;

@AndroidEntryPoint
public class OnTheGoOffTimeFragment extends d {
    private String D = "";
    private ProfileSummaryBean E;

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    public static OnTheGoOffTimeFragment p3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoOffTimeFragment onTheGoOffTimeFragment = new OnTheGoOffTimeFragment();
        onTheGoOffTimeFragment.setArguments(bundle);
        return onTheGoOffTimeFragment;
    }

    /* access modifiers changed from: protected */
    public boolean A2() {
        i V = this.f36479k.V();
        if (V == null || !Objects.equals(V.o(), this.f37109v.o())) {
            return true;
        }
        if (Boolean.FALSE.equals(V.o())) {
            return false;
        }
        if (!Objects.equals(V.s(), this.f37109v.s())) {
            return true;
        }
        if ("daily".equals(V.s()) && n0.i(V.n(), this.f37109v.n())) {
            return true;
        }
        if ("workday".equals(V.s()) && (!Objects.equals(V.r(), this.f37109v.r()) || !Objects.equals(V.q(), this.f37109v.q()) || n0.i(V.u(), this.f37109v.u()) || n0.i(V.t(), this.f37109v.t()))) {
            return true;
        }
        if (!"custom".equals(V.s())) {
            return false;
        }
        if (!Objects.equals(V.p(), this.f37109v.p())) {
            return true;
        }
        return n0.j(V.l(), this.f37109v.l());
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((t) this.f28066b).f47615h.setText(c.f.kid_shield_off_time_note);
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        if (P4.isShowAdvanced()) {
            ((t) this.f28066b).f47609b.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), P4.getAdvancedStatus());
            return;
        }
        ((t) this.f28066b).f47609b.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_OFF_TIME;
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
    public void k3(int i10) {
        ((AtHomeProfileDetailViewModel) this.f36480l).X3(this.f37109v);
        getParentFragmentManager().u().y(this).f(c.d.parental_control_container, OnTheGoOffTimeEditFragment.q2(i10, this.f36478j)).o((String) null).r();
    }

    /* access modifiers changed from: protected */
    public void l3() {
        OnTheGoWorkdayEditFragment d42 = OnTheGoWorkdayEditFragment.d4(this.f36478j, this.D);
        d42.b4(new k(this));
        d42.show(getChildFragmentManager(), OnTheGoWorkdayEditFragment.class.getName());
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
    public i s2() {
        return this.f37109v;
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
