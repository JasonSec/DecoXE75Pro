package com.tplink.apps.feature.report.view;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.design.tablayout.TPTabLayout;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

@AndroidEntryPoint
public class HomeCareDpiReportActivity extends b {

    class a extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DpiMonthlyReportResult f38821l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(FragmentActivity fragmentActivity, DpiMonthlyReportResult dpiMonthlyReportResult) {
            super(fragmentActivity);
            this.f38821l = dpiMonthlyReportResult;
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            HomeCareDpiReportActivity homeCareDpiReportActivity;
            int i11 = 1;
            if (i10 != 0) {
                if (i10 != 1) {
                    homeCareDpiReportActivity = HomeCareDpiReportActivity.this;
                    i11 = 3;
                } else {
                    homeCareDpiReportActivity = HomeCareDpiReportActivity.this;
                    i11 = 2;
                }
            } else if (HomeCareDpiReportActivity.this.S.z0()) {
                homeCareDpiReportActivity = HomeCareDpiReportActivity.this;
                i11 = 0;
            } else {
                homeCareDpiReportActivity = HomeCareDpiReportActivity.this;
            }
            return homeCareDpiReportActivity.R2(i11);
        }

        public int getItemCount() {
            DpiMonthlyReportResult dpiMonthlyReportResult;
            if (HomeCareDpiReportActivity.this.S.z0() || (dpiMonthlyReportResult = this.f38821l) == null) {
                return 1;
            }
            HomeCareDpiReportActivity homeCareDpiReportActivity = HomeCareDpiReportActivity.this;
            if (homeCareDpiReportActivity.X) {
                return 1;
            }
            return homeCareDpiReportActivity.T3(dpiMonthlyReportResult) ? 3 : 2;
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            if (((m8.a) HomeCareDpiReportActivity.this.J).f48683m.D(i10) != null) {
                ((m8.a) HomeCareDpiReportActivity.this.J).f48683m.D(i10).r();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(Boolean bool) {
        boolean z10 = true;
        this.X = bool == null;
        ((m8.a) this.J).f48679i.setVisibility(0);
        ((m8.a) this.J).f48680j.setVisibility(0);
        ((m8.a) this.J).f48673c.setVisibility(0);
        D3();
        if (!this.S.y0() || this.S.x0()) {
            z10 = false;
        }
        if (z10 || this.S.W() == null) {
            ((m8.a) this.J).f48683m.setVisibility(4);
        } else {
            ((m8.a) this.J).f48683m.setVisibility(0);
        }
        S3(this.S.W());
        R3(this.S.W());
    }

    /* access modifiers changed from: private */
    public Fragment R2(int i10) {
        Bundle bundle = new Bundle();
        HomecareAviraReportViewModel homecareAviraReportViewModel = this.S;
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38867u, i10 == 0 ? homecareAviraReportViewModel.x0() : homecareAviraReportViewModel.C0());
        HomecareAviraReportViewModel homecareAviraReportViewModel2 = this.S;
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38868v, i10 == 0 ? homecareAviraReportViewModel2.x0() : homecareAviraReportViewModel2.A0());
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38866t, this.X);
        bundle.putInt(HomeCareReportSubscribeFragment.f38870x, i10);
        HomeCareReportSubscribeFragment homeCareReportSubscribeFragment = new HomeCareReportSubscribeFragment();
        this.W = homeCareReportSubscribeFragment;
        homeCareReportSubscribeFragment.setArguments(bundle);
        if (this.S.z0()) {
            this.W.F1(new b0(this));
        }
        return this.W;
    }

    private void R3(DpiMonthlyReportResult dpiMonthlyReportResult) {
        ((m8.a) this.J).f48683m.L();
        ((m8.a) this.J).f48683m.t();
        TPTabLayout tPTabLayout = ((m8.a) this.J).f48683m;
        int i10 = c.k.homecare_network_scanner_type_network;
        tPTabLayout.i(V2(i10));
        TPTabLayout tPTabLayout2 = ((m8.a) this.J).f48683m;
        int i11 = c.h.m6_setting_setting_parent_control;
        tPTabLayout2.i(V2(i11));
        if (((m8.a) this.J).f48683m.D(0) != null) {
            ((m8.a) this.J).f48683m.D(0).D(getString(i10));
            T t10 = this.J;
            ((m8.a) t10).f48683m.a0(((m8.a) t10).f48683m.D(0));
        }
        if (((m8.a) this.J).f48683m.D(1) != null) {
            ((m8.a) this.J).f48683m.D(1).D(getString(i11));
            T t11 = this.J;
            ((m8.a) t11).f48683m.a0(((m8.a) t11).f48683m.D(1));
        }
        if (T3(dpiMonthlyReportResult)) {
            TPTabLayout tPTabLayout3 = ((m8.a) this.J).f48683m;
            int i12 = c.k.common_smart;
            tPTabLayout3.i(V2(i12));
            if (((m8.a) this.J).f48683m.D(2) != null) {
                ((m8.a) this.J).f48683m.D(2).D(getString(i12));
                T t12 = this.J;
                ((m8.a) t12).f48683m.a0(((m8.a) t12).f48683m.D(2));
            }
        }
        ((m8.a) this.J).f48683m.h(this);
    }

    private void S3(DpiMonthlyReportResult dpiMonthlyReportResult) {
        ((m8.a) this.J).f48677g.setAdapter(new a(this, dpiMonthlyReportResult));
        ((m8.a) this.J).f48677g.registerOnPageChangeCallback(new b());
    }

    /* access modifiers changed from: private */
    public boolean T3(DpiMonthlyReportResult dpiMonthlyReportResult) {
        return (dpiMonthlyReportResult == null || dpiMonthlyReportResult.getSmart() == null || (dpiMonthlyReportResult.getSmart().getShortcut().getTotalCount() == 0 && dpiMonthlyReportResult.getSmart().getAutomation().getTotalCount() == 0)) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(int i10) {
        ((m8.a) this.J).f48683m.N(this);
        if (((m8.a) this.J).f48683m.D(i10) != null) {
            TabLayout.g D = ((m8.a) this.J).f48683m.D(i10);
            Objects.requireNonNull(D);
            D.r();
        }
        ((m8.a) this.J).f48683m.h(this);
    }

    /* access modifiers changed from: protected */
    public void E3() {
        ((m8.a) this.J).f48679i.setVisibility(4);
        ((m8.a) this.J).f48680j.setVisibility(4);
        ((m8.a) this.J).f48673c.setVisibility(4);
        HomecareAviraReportViewModel homecareAviraReportViewModel = this.S;
        String p02 = homecareAviraReportViewModel.p0();
        String a02 = this.S.a0();
        String str = "weekly";
        if (!str.equals(this.S.S())) {
            str = "monthly";
        }
        homecareAviraReportViewModel.U(p02, a02, str);
    }

    /* access modifiers changed from: protected */
    public void J3() {
        this.S.Y().j(this, new a0(this));
    }
}
