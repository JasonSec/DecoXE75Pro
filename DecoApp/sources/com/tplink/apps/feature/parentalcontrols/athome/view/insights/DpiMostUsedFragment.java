package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.y;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.f;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.s;
import java.util.List;
import java.util.Objects;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class DpiMostUsedFragment extends f4 {
    public static final String M = "-1";
    private y H;
    private boolean I = true;
    private ProfileInsights J;
    private boolean K = false;
    private c L;

    private void U3(ProfileInsightDpiUsedApp profileInsightDpiUsedApp, ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory) {
        if ((profileInsightDpiUsedApp == null || !X3(profileInsightDpiUsedApp.getAppId(), profileInsightDpiUsedApp.getAppName())) && (profileInsightDpiUsedAppCategory == null || !X3(profileInsightDpiUsedAppCategory.getCategoryId(), profileInsightDpiUsedAppCategory.getCategoryName()))) {
            V3(profileInsightDpiUsedApp, profileInsightDpiUsedAppCategory);
        } else {
            W3();
        }
    }

    private void V3(ProfileInsightDpiUsedApp profileInsightDpiUsedApp, ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory) {
        Intent intent = new Intent(getActivity(), DpiDateModeSelectActivity.class);
        intent.putExtra(AtHomeInsightsDetailTabActivity.f36725v1, this.f36722z);
        intent.putExtra(DpiDateModeSelectActivity.V2, DpiDateModeSelectActivity.E3);
        intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
        intent.putExtra(DpiDateModeSelectActivity.M4, this.I);
        if (this.I) {
            intent.putExtra(DpiTypeUsageFragment.Q, profileInsightDpiUsedApp);
        } else {
            intent.putExtra(DpiTypeUsageFragment.Q, profileInsightDpiUsedAppCategory);
        }
        startActivity(intent);
    }

    private void W3() {
        Intent intent = new Intent(getActivity(), AtHomeInsightsDetailTabActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
        intent.putExtra(AtHomeInsightsDetailTabActivity.f36726x1, true);
        intent.putExtra(AtHomeInsightsDetailTabActivity.f36725v1, this.f36722z);
        startActivity(intent);
    }

    private boolean X3(String str, String str2) {
        return Objects.equals(str, M) && getString(c.k.parent_control_filter_website).equals(str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.L == null) {
            this.L = new sb.c();
        }
        if (!this.L.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiMostUsedFragment", "lambda$initDetailData$0", new Object[]{view}))) {
            this.I = !this.I;
            d4();
            O3(this.J, this.f36722z.getDateMode());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.L == null) {
            this.L = new sb.c();
        }
        if (!this.L.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiMostUsedFragment", "lambda$initDetailData$1", new Object[]{view}))) {
            boolean z10 = this.I;
            Object tag = view.getTag();
            if (z10) {
                U3((ProfileInsightDpiUsedApp) tag, (ProfileInsightDpiUsedAppCategory) null);
            } else {
                U3((ProfileInsightDpiUsedApp) null, (ProfileInsightDpiUsedAppCategory) tag);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a4() {
        return getString(c.h.mp_hs_parent_control_insights_select_date_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        x1("");
    }

    public static DpiMostUsedFragment c4(InsightsDateBean insightsDateBean, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(DpiDateModeSelectActivity.M4, z10);
        DpiMostUsedFragment dpiMostUsedFragment = new DpiMostUsedFragment();
        dpiMostUsedFragment.setArguments(bundle);
        return dpiMostUsedFragment;
    }

    private void d4() {
        ((s) this.f28066b).f47588v.setText(this.I ? c.h.parent_control_insights_most_used_app : c.h.parent_control_insights_most_used_category);
        ((s) this.f28066b).f47587u.setText(this.I ? c.h.parent_control_insights_show_category : c.h.parent_control_insights_show_app);
    }

    /* access modifiers changed from: protected */
    public void G2() {
        int i10 = 0;
        ((s) this.f28066b).f47581o.setVisibility(0);
        if (AtHomeInsightsModeFragment.Y.equals(this.f36722z.getDateMode()) || AtHomeInsightsModeFragment.Z.equals(this.f36722z.getDateMode())) {
            ConstraintLayout constraintLayout = ((s) this.f28066b).f47581o;
            if (!this.K) {
                i10 = 8;
            }
            constraintLayout.setVisibility(i10);
        }
        y yVar = new y();
        this.H = yVar;
        ((s) this.f28066b).f47591y.setAdapter(yVar);
        ((s) this.f28066b).f47569c.setBlankLabel(c.k.home_care_no_data);
        d4();
        ((s) this.f28066b).f47587u.setOnClickListener(new i3(this));
        this.H.k(new j3(this));
        g.g(((s) this.f28066b).f47582p.getTitleView()).h(new k3(this)).g();
        g.g(((s) this.f28066b).f47588v).t();
    }

    /* access modifiers changed from: protected */
    public void O3(ProfileInsights profileInsights, String str) {
        this.J = profileInsights;
        if (str.equals(this.f36722z.getDateMode())) {
            SpannableString r10 = a.H().r(requireContext(), c.h.mp_hs_parent_control_homecare_unlock_insights, getString(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling), true, B0(16842907), B0(b.c.textColorLinkVariant), new h3(this));
            boolean z10 = true;
            if (this.I) {
                List<f> x42 = ((AtHomeProfileInsightsViewModel) this.f36480l).x4(profileInsights);
                I3(false, x42.isEmpty());
                if (!x42.isEmpty()) {
                    y yVar = this.H;
                    if (!this.K && !((AtHomeProfileInsightsViewModel) this.f36480l).x0()) {
                        z10 = false;
                    }
                    if (this.K || !((AtHomeProfileInsightsViewModel) this.f36480l).x0()) {
                        r10 = null;
                    }
                    yVar.m(x42, z10, r10);
                    return;
                }
                return;
            }
            List<ProfileInsightDpiUsedAppCategory> w42 = ((AtHomeProfileInsightsViewModel) this.f36480l).w4(profileInsights, requireContext());
            I3(false, w42.isEmpty());
            if (!w42.isEmpty()) {
                y yVar2 = this.H;
                if (!this.K && !((AtHomeProfileInsightsViewModel) this.f36480l).x0()) {
                    z10 = false;
                }
                if (this.K || !((AtHomeProfileInsightsViewModel) this.f36480l).x0()) {
                    r10 = null;
                }
                yVar2.n(w42, z10, r10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.I = arguments.getBoolean(DpiDateModeSelectActivity.M4);
        }
        this.K = ((AtHomeProfileInsightsViewModel) this.f36480l).m();
    }
}
