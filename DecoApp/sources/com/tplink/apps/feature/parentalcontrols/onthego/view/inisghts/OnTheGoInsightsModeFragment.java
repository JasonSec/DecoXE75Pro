package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.os.Bundle;
import androidx.lifecycle.w0;
import b7.b;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailTabActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.OnTheGoInsightAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.TimeZone;

@AndroidEntryPoint
public class OnTheGoInsightsModeFragment extends b {

    /* renamed from: v2  reason: collision with root package name */
    private ProfileSummaryBean f37800v2;

    /* renamed from: w2  reason: collision with root package name */
    private OnTheGoProfileDetailViewModel f37801w2;

    /* access modifiers changed from: private */
    public static /* synthetic */ String f5() {
        return "";
    }

    public static OnTheGoInsightsModeFragment g5(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeInsightsModeFragment.W, str);
        bundle.putString(AtHomeBaseActivity.S, str2);
        OnTheGoInsightsModeFragment onTheGoInsightsModeFragment = new OnTheGoInsightsModeFragment();
        onTheGoInsightsModeFragment.setArguments(bundle);
        return onTheGoInsightsModeFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        this.D = false;
        super.C1();
    }

    /* access modifiers changed from: protected */
    public void D1() {
        super.D1();
        this.f37801w2 = (OnTheGoProfileDetailViewModel) new w0(w1()).a(OnTheGoProfileDetailViewModel.class);
    }

    /* access modifiers changed from: protected */
    public boolean I3(Float f10) {
        return f10 != null && f10.floatValue() >= 1.0f;
    }

    /* access modifiers changed from: protected */
    public boolean J3() {
        return false;
    }

    /* access modifiers changed from: protected */
    public long b3() {
        long j10 = (long) Calendar.getInstance().get(15);
        long j11 = (long) Calendar.getInstance(TimeZone.getTimeZone(this.f37800v2.getTerminalTimeZone())).get(15);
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
    public Class<? extends AtHomeInsightsDetailTabActivity> d3() {
        return OnTheGoInsightsWebsitesActivity.class;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        String str = this.f36740w;
        str.hashCode();
        Y0(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_PERIOD_SWITCH, new OnTheGoInsightAnalysisBean(!str.equals(AtHomeInsightsModeFragment.Y) ? !str.equals(AtHomeInsightsModeFragment.Z) ? "day" : "month" : "week").toString());
    }

    /* access modifiers changed from: protected */
    public int j3(ProfileInsights profileInsights) {
        return profileInsights != null ? profileInsights.getTotalElapsedTime() : super.j3((ProfileInsights) null);
    }

    /* access modifiers changed from: protected */
    public void n3(boolean z10) {
        super.n3(z10);
        X0(z10 ? KidShieldAnalysis.CATEGORY_KSP_VISITED_WEBSITE : KidShieldAnalysis.CATEGORY_KSP_BLOCKED_WEBSITE, KidShieldAnalysis.ACTION_KSP_ENTRY);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        ProfileSummaryBean P4 = this.f37801w2.P4(this.f36478j);
        this.f37800v2 = P4;
        ((OnTheGoProfileInsightsViewModel) this.f36480l).M5(P4);
        Calendar T2 = T2();
        this.B = T2;
        T2.setTimeInMillis(b3());
        this.G = this.B.get(1);
        this.H = this.B.get(2) + 1;
        t3();
        this.f37800v2.setProfileTodayInUtcMilliseconds(b.t0(b3()));
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> v1() {
        return OnTheGoProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void v3() {
        ((r) this.f28066b).f47554y.setText(AtHomeInsightsModeFragment.X.equals(this.f36740w) ? c.f.kid_shield_screen_time : c.f.kid_shield_avarage_screen_time);
        ((r) this.f28066b).C.p0(false);
        ((r) this.f28066b).J.setVisibility(4);
        g.g(((r) this.f28066b).B).n("").h(new a0());
        ((r) this.f28066b).f47554y.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }
}
