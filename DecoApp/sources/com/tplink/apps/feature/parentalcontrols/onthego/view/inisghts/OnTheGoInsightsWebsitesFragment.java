package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.os.Bundle;
import androidx.lifecycle.w0;
import b7.b;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailTabActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import dagger.hilt.android.AndroidEntryPoint;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.TimeZone;

@AndroidEntryPoint
public class OnTheGoInsightsWebsitesFragment extends d {
    private ProfileSummaryBean H;
    private OnTheGoProfileDetailViewModel I;

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean != null) {
            D2();
        }
    }

    public static OnTheGoInsightsWebsitesFragment T3(InsightsDateBean insightsDateBean, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(AtHomeInsightsDetailTabActivity.f36726x1, z10);
        OnTheGoInsightsWebsitesFragment onTheGoInsightsWebsitesFragment = new OnTheGoInsightsWebsitesFragment();
        onTheGoInsightsWebsitesFragment.setArguments(bundle);
        return onTheGoInsightsWebsitesFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        this.f36721y = false;
        super.C1();
    }

    /* access modifiers changed from: protected */
    public void D1() {
        super.D1();
        this.I = (OnTheGoProfileDetailViewModel) new w0(w1()).a(OnTheGoProfileDetailViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void D2() {
        this.f36479k = this.I.c0(this.f36478j);
        super.D2();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        super.G1();
        this.I.N4().j(this, new d0(this));
        this.I.a0().j(this, new e0(this));
    }

    /* access modifiers changed from: protected */
    public boolean O2() {
        return this.H.isShowAdvanced();
    }

    /* access modifiers changed from: protected */
    public void r3(a aVar) {
        this.I.n(aVar);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        ProfileSummaryBean P4 = this.I.P4(this.f36478j);
        this.H = P4;
        ((OnTheGoProfileInsightsViewModel) this.f36480l).M5(P4);
        this.I.c5(this.f36478j);
        this.I.e5(((OnTheGoProfileInsightsViewModel) this.f36480l).I5().getTerminalId());
        Calendar q22 = q2();
        this.A = q22;
        q22.setTimeInMillis(t2());
        this.H.setProfileTodayInUtcMilliseconds(b.t0(t2()));
    }

    /* access modifiers changed from: protected */
    public void s3(String str, boolean z10) {
        if (z10) {
            this.I.S1(this.f36478j, str);
        } else {
            this.I.M3(this.f36478j, str);
        }
    }

    /* access modifiers changed from: protected */
    public long t2() {
        long j10 = (long) Calendar.getInstance().get(15);
        long j11 = (long) Calendar.getInstance(TimeZone.getTimeZone(this.H.getTerminalTimeZone())).get(15);
        long j12 = MaterialDatePicker.todayInUtcMilliseconds();
        if (b.k0(new Timestamp(System.currentTimeMillis()), new Timestamp((System.currentTimeMillis() - j10) + j11))) {
            return j12;
        }
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 > 0 && j11 < 0) {
            j12 -= 86400000;
        }
        return (i10 >= 0 || j11 <= 0) ? j12 : j12 + 86400000;
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> v1() {
        return OnTheGoProfileInsightsViewModel.class;
    }
}
