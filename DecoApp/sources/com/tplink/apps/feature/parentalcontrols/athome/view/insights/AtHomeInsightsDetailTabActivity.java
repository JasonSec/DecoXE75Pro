package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.f;
import org.jetbrains.annotations.NotNull;

@AndroidEntryPoint
public class AtHomeInsightsDetailTabActivity extends b4<f, AtHomeProfileInsightsViewModel> {
    private static final int V1 = 1;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f36724b2 = 2;

    /* renamed from: v1  reason: collision with root package name */
    public static final String f36725v1 = "insights_date_info";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f36726x1 = "is_visited_websites";

    /* renamed from: y1  reason: collision with root package name */
    private static final int f36727y1 = 0;
    protected InsightsDateBean Z;

    /* renamed from: b1  reason: collision with root package name */
    protected boolean f36728b1 = false;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public int f36729i1 = 0;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            int unused = AtHomeInsightsDetailTabActivity.this.f36729i1 = gVar.k();
        }
    }

    class b extends FragmentStateAdapter {
        b(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            InsightsDateBean insightsDateBean;
            String str;
            if (i10 == 1) {
                insightsDateBean = AtHomeInsightsDetailTabActivity.this.Z;
                str = AtHomeInsightsModeFragment.Y;
            } else if (i10 != 2) {
                insightsDateBean = AtHomeInsightsDetailTabActivity.this.Z;
                str = AtHomeInsightsModeFragment.X;
            } else {
                insightsDateBean = AtHomeInsightsDetailTabActivity.this.Z;
                str = AtHomeInsightsModeFragment.Z;
            }
            insightsDateBean.setDateMode(str);
            return AtHomeInsightsDetailTabActivity.this.v2();
        }

        public int getItemCount() {
            return 3;
        }
    }

    private void w2() {
        ((f) this.J).f47251c.setVisibility(((AtHomeProfileInsightsViewModel) this.M).d5() ? 0 : 8);
        ((f) this.J).f47254f.setUserInputEnabled(((AtHomeProfileInsightsViewModel) this.M).d5());
        x2();
        T t10 = this.J;
        new d(((f) t10).f47251c, ((f) t10).f47254f, new x0()).a();
        ((f) this.J).f47251c.h(new a());
    }

    private void x2() {
        ((f) this.J).f47254f.setAdapter(new b(this));
        ((f) this.J).f47254f.setCurrentItem(this.f36729i1, true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y2(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? i10 != 2 ? c.h.parent_control_insights_tab_day : c.h.parent_control_insights_tab_month : c.h.parent_control_insights_tab_week);
    }

    /* access modifiers changed from: protected */
    public void i2() {
        int i10;
        Bundle extras;
        Intent intent = getIntent();
        if (!(intent == null || (extras = intent.getExtras()) == null)) {
            String string = extras.getString(AtHomeBaseActivity.S);
            this.P = string;
            this.Q = ((AtHomeProfileInsightsViewModel) this.M).c0(string);
            this.f36728b1 = extras.getBoolean(f36726x1);
            this.Z = (InsightsDateBean) extras.getSerializable(f36725v1);
        }
        InsightsDateBean insightsDateBean = this.Z;
        if (insightsDateBean != null) {
            String dateMode = insightsDateBean.getDateMode();
            if (AtHomeInsightsModeFragment.Y.equals(dateMode)) {
                i10 = 1;
            } else if (AtHomeInsightsModeFragment.Z.equals(dateMode)) {
                i10 = 2;
            } else {
                return;
            }
            this.f36729i1 = i10;
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> j2() {
        return AtHomeProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        ((f) this.J).f47253e.setTitle(this.f36728b1 ? c.h.parent_control_insights_top_visited_title : c.h.parent_control_insights_block_history_title);
        w2();
    }

    /* access modifiers changed from: protected */
    public void n2() {
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public f t1(@Nullable Bundle bundle) {
        return f.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public Fragment v2() {
        return AtHomeInsightsDetailFragment.t3(this.Z, this.P, this.f36728b1);
    }
}
