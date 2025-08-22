package com.tplink.apps.feature.report.view;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.apps.data.report.model.ParentControlReportBean;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import m8.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class HomeCareReportSubscribeFragment extends BaseMvvmFragment<f> {
    public static final int A = 2;
    public static final int B = 3;

    /* renamed from: t  reason: collision with root package name */
    public static final String f38866t = "REPORT_LOADING_TAG";

    /* renamed from: u  reason: collision with root package name */
    public static final String f38867u = "REPORT_SECURITY_PRO";

    /* renamed from: v  reason: collision with root package name */
    public static final String f38868v = "REPORT_PARENT_CONTROL_PRO";

    /* renamed from: w  reason: collision with root package name */
    public static final String f38869w = "REPORT_EXAMPLE_TAG";

    /* renamed from: x  reason: collision with root package name */
    public static final String f38870x = "REPORT_CONTENT_TAG";

    /* renamed from: y  reason: collision with root package name */
    public static final int f38871y = 0;

    /* renamed from: z  reason: collision with root package name */
    public static final int f38872z = 1;

    /* renamed from: j  reason: collision with root package name */
    private String f38873j;

    /* renamed from: k  reason: collision with root package name */
    private q2 f38874k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f38875l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f38876m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f38877n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f38878o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f38879p;

    /* renamed from: q  reason: collision with root package name */
    private HomecareAviraReportViewModel f38880q;

    /* renamed from: r  reason: collision with root package name */
    private int f38881r;

    /* renamed from: s  reason: collision with root package name */
    private c f38882s;

    /* access modifiers changed from: private */
    public /* synthetic */ String A1() {
        return ((f) this.f28066b).f48708k.getText().toString();
    }

    private void B1(DpiMonthlyReportResult dpiMonthlyReportResult) {
        ((f) this.f28066b).f48705h.setLoading(this.f38879p);
        ((f) this.f28066b).f48705h.setBlankLabel("weekly".equals(this.f38873j) ? c.h.homecare_report_no_weekly_data : c.h.homecare_report_no_monthly_data);
        if (dpiMonthlyReportResult == null || this.f38879p) {
            ((f) this.f28066b).f48705h.setVisibility(0);
            ((f) this.f28066b).f48703f.setVisibility(8);
            ((f) this.f28066b).f48702e.setVisibility(8);
            ((f) this.f28066b).f48704g.setVisibility(8);
            ((f) this.f28066b).f48699b.setVisibility(8);
            ((f) this.f28066b).f48707j.setVisibility(8);
            ((f) this.f28066b).f48701d.setVisibility(8);
            ((f) this.f28066b).f48700c.setVisibility(8);
            return;
        }
        MonthlyReportResult monthlyReportResult = new MonthlyReportResult(dpiMonthlyReportResult.getAntivirusAnalysis(), (ParentControlReportBean) null, dpiMonthlyReportResult.getSmart());
        ((f) this.f28066b).f48705h.setVisibility(8);
        int i10 = this.f38881r;
        if (i10 == 1) {
            ((f) this.f28066b).f48703f.setVisibility(0);
            K1(false, c.e.fragment_protection);
        } else if (i10 == 2) {
            ((f) this.f28066b).f48702e.setVisibility(0);
            H1(dpiMonthlyReportResult, c.e.fragment_parent_control);
            I1();
            return;
        } else if (i10 == 3) {
            ((f) this.f28066b).f48704g.setVisibility(0);
            L1(monthlyReportResult);
            return;
        } else {
            ((f) this.f28066b).f48705h.setVisibility(8);
            ((f) this.f28066b).f48703f.setVisibility(0);
            ((f) this.f28066b).f48702e.setVisibility(0);
            ((f) this.f28066b).f48704g.setVisibility(0);
            K1(false, c.e.fragment_protection);
            H1(dpiMonthlyReportResult, c.e.fragment_parent_control);
            L1(monthlyReportResult);
        }
        I1();
        G1();
    }

    private void C1(MonthlyReportResult monthlyReportResult) {
        ((f) this.f28066b).f48705h.setLoading(this.f38879p);
        ((f) this.f28066b).f48705h.setBlankLabel("weekly".equals(this.f38873j) ? c.h.homecare_report_no_weekly_data : c.h.homecare_report_no_monthly_data);
        if (monthlyReportResult == null) {
            ((f) this.f28066b).f48705h.setVisibility(0);
            ((f) this.f28066b).f48703f.setVisibility(8);
            ((f) this.f28066b).f48702e.setVisibility(8);
            ((f) this.f28066b).f48704g.setVisibility(8);
            ((f) this.f28066b).f48699b.setVisibility(8);
            ((f) this.f28066b).f48707j.setVisibility(8);
            ((f) this.f28066b).f48701d.setVisibility(8);
            ((f) this.f28066b).f48700c.setVisibility(8);
            return;
        }
        ((f) this.f28066b).f48705h.setVisibility(8);
        int i10 = this.f38881r;
        if (i10 == 1) {
            ((f) this.f28066b).f48703f.setVisibility(0);
            K1(false, c.e.fragment_protection);
        } else if (i10 == 2) {
            ((f) this.f28066b).f48702e.setVisibility(0);
            J1(monthlyReportResult, false, c.e.fragment_parent_control);
            I1();
            return;
        } else if (i10 == 3) {
            ((f) this.f28066b).f48704g.setVisibility(0);
            L1(monthlyReportResult);
            return;
        } else {
            ((f) this.f28066b).f48705h.setVisibility(8);
            ((f) this.f28066b).f48703f.setVisibility(0);
            ((f) this.f28066b).f48702e.setVisibility(0);
            ((f) this.f28066b).f48704g.setVisibility(0);
            K1(false, c.e.fragment_protection);
            J1(monthlyReportResult, false, c.e.fragment_parent_control);
            L1(monthlyReportResult);
        }
        I1();
        G1();
    }

    private void E1() {
        ((f) this.f28066b).f48699b.setText(this.f38878o ? c.h.homecare_report_retract_example : c.h.parent_control_insights_show_more);
        int i10 = 0;
        ((f) this.f28066b).f48707j.setVisibility(this.f38878o ? 0 : 8);
        ((f) this.f28066b).f48701d.setVisibility(this.f38878o ? 0 : 8);
        FrameLayout frameLayout = ((f) this.f28066b).f48700c;
        if (!this.f38878o) {
            i10 = 8;
        }
        frameLayout.setVisibility(i10);
    }

    private void G1() {
        if (I0() != null) {
            I0().a(((f) this.f28066b).f48706i, this.f38880q.t0() ? IAMPageId.PAGE_DPI_REPORT : IAMPageId.PAGE_AVIRA_REPORT);
        }
    }

    private void H1(DpiMonthlyReportResult dpiMonthlyReportResult, int i10) {
        HomeCareReportParentControlDpiFragment homeCareReportParentControlDpiFragment = new HomeCareReportParentControlDpiFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f38868v, this.f38880q.z0() ? this.f38880q.x0() : this.f38877n);
        bundle.putBoolean(f38869w, false);
        homeCareReportParentControlDpiFragment.setArguments(bundle);
        getChildFragmentManager().u().f(i10, homeCareReportParentControlDpiFragment).q();
    }

    private void I1() {
        ((f) this.f28066b).f48699b.setText(this.f38878o ? c.h.homecare_report_retract_example : c.h.parent_control_insights_show_more);
        int i10 = this.f38881r;
        int i11 = 0;
        if (i10 != 1) {
            if (i10 == 2) {
                if (!this.f38877n) {
                    ((f) this.f28066b).f48699b.setVisibility(0);
                    ((f) this.f28066b).f48708k.setVisibility(0);
                    if (this.f38880q.y0()) {
                        ((f) this.f28066b).f48708k.setText(this.f38880q.q0());
                    } else {
                        ((f) this.f28066b).f48708k.setText(H0(this.f38880q.z0() ? c.h.homecare_report_describe_tips : c.h.homecare_report_describe_parent_control_tips));
                    }
                    ((f) this.f28066b).f48701d.setVisibility(8);
                    FrameLayout frameLayout = ((f) this.f28066b).f48700c;
                    if (!this.f38878o) {
                        i11 = 8;
                    }
                    frameLayout.setVisibility(i11);
                }
            } else if (i10 != 3 && !this.f38880q.x0()) {
                ((f) this.f28066b).f48699b.setVisibility(0);
                ((f) this.f28066b).f48708k.setVisibility(0);
                ((f) this.f28066b).f48708k.setText(H0(this.f38880q.q0()));
                ((f) this.f28066b).f48701d.setVisibility(this.f38878o ? 0 : 8);
                FrameLayout frameLayout2 = ((f) this.f28066b).f48700c;
                if (!this.f38878o) {
                    i11 = 8;
                }
                frameLayout2.setVisibility(i11);
                K1(true, c.e.fragment_example_security);
            }
            J1((MonthlyReportResult) null, true, c.e.fragment_example_parent_control);
            return;
        } else if (!this.f38876m) {
            ((f) this.f28066b).f48699b.setVisibility(this.f38880q.w0() ? 8 : 0);
            ((f) this.f28066b).f48708k.setVisibility(0);
            if (this.f38880q.y0()) {
                ((f) this.f28066b).f48708k.setText(this.f38880q.q0());
            } else {
                ((f) this.f28066b).f48708k.setText(H0(this.f38880q.z0() ? c.h.homecare_report_describe_tips : c.h.homecare_report_describe_security_tips));
            }
            FrameLayout frameLayout3 = ((f) this.f28066b).f48701d;
            if (!this.f38878o) {
                i11 = 8;
            }
            frameLayout3.setVisibility(i11);
            ((f) this.f28066b).f48700c.setVisibility(8);
            K1(true, c.e.fragment_example_security);
            return;
        }
        ((f) this.f28066b).f48699b.setVisibility(8);
        ((f) this.f28066b).f48708k.setVisibility(8);
        ((f) this.f28066b).f48701d.setVisibility(8);
        ((f) this.f28066b).f48700c.setVisibility(8);
    }

    private void J1(MonthlyReportResult monthlyReportResult, boolean z10, int i10) {
        HomeCareReportParentControlsFragment homeCareReportParentControlsFragment = new HomeCareReportParentControlsFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f38868v, this.f38880q.z0() ? this.f38880q.x0() : this.f38877n);
        bundle.putBoolean(f38869w, z10);
        homeCareReportParentControlsFragment.setArguments(bundle);
        getChildFragmentManager().u().f(i10, homeCareReportParentControlsFragment).q();
    }

    private void K1(boolean z10, int i10) {
        HomeCareReportAntivirusFragment homeCareReportAntivirusFragment = new HomeCareReportAntivirusFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f38867u, this.f38880q.z0() ? this.f38880q.x0() : this.f38876m);
        bundle.putBoolean(f38869w, z10);
        homeCareReportAntivirusFragment.setArguments(bundle);
        getChildFragmentManager().u().f(i10, homeCareReportAntivirusFragment).q();
    }

    private void L1(MonthlyReportResult monthlyReportResult) {
        if (monthlyReportResult != null && monthlyReportResult.getSmart() != null) {
            if (monthlyReportResult.getSmart().getShortcut().getTotalCount() != 0 || monthlyReportResult.getSmart().getAutomation().getTotalCount() != 0) {
                HomeCareReportSmartFragment homeCareReportSmartFragment = new HomeCareReportSmartFragment();
                homeCareReportSmartFragment.setArguments(new Bundle());
                getChildFragmentManager().u().f(c.e.fragment_smart, homeCareReportSmartFragment).q();
            }
        }
    }

    private String t1() {
        if (this.f38880q.z0()) {
            return "pkgmgr";
        }
        int i10 = this.f38881r;
        return i10 == 1 ? "pkgmgr/networkProtection" : i10 == 2 ? "pkgmgr/familyCare" : "homepage";
    }

    private void u1() {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, t1());
        bundle.putString("label", "report");
        bundle.putString("module", this.f38881r == 1 ? "security" : "parentalControl");
        bundle.putInt("extra_idx", this.f38881r == 1 ? 0 : 4);
        U0("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    private void v1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f38881r = arguments.getInt(f38870x);
            this.f38876m = arguments.getBoolean(f38867u, false);
            this.f38877n = arguments.getBoolean(f38868v, false);
            this.f38879p = arguments.getBoolean(f38866t, false);
            this.f38873j = this.f38880q.S();
            if (this.f38880q.t0()) {
                B1(this.f38880q.W());
            } else {
                C1(this.f38880q.e0());
            }
        }
    }

    private void w1() {
        ((f) this.f28066b).getRoot().setOnScrollChangeListener(new h2(this));
        ((f) this.f28066b).f48699b.setOnClickListener(new i2(this));
        ((f) this.f28066b).f48707j.setOnClickListener(new j2(this));
        g.g(((f) this.f28066b).f48707j).g().r(new k2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        q2 q2Var;
        q2 q2Var2;
        int i14;
        Rect rect = new Rect();
        nestedScrollView.getHitRect(rect);
        if (this.f38875l) {
            this.f38875l = false;
            return;
        }
        if (((f) this.f28066b).f48704g.getLocalVisibleRect(rect)) {
            q2Var2 = this.f38874k;
            if (q2Var2 != null) {
                i14 = 2;
            } else {
                return;
            }
        } else if (((f) this.f28066b).f48702e.getLocalVisibleRect(rect)) {
            q2Var2 = this.f38874k;
            if (q2Var2 != null) {
                i14 = 1;
            } else {
                return;
            }
        } else if (((f) this.f28066b).f48703f.getLocalVisibleRect(rect) && (q2Var = this.f38874k) != null) {
            q2Var.a(0);
            return;
        } else {
            return;
        }
        q2Var2.a(i14);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f38882s == null) {
            this.f38882s = new sb.c();
        }
        if (!this.f38882s.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportSubscribeFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f38878o = !this.f38878o;
            E1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        if (this.f38882s == null) {
            this.f38882s = new sb.c();
        }
        if (!this.f38882s.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportSubscribeFragment", "lambda$initView$2", new Object[]{view}))) {
            u1();
        }
    }

    public void D1(int i10) {
        NestedScrollView b10;
        FrameLayout frameLayout;
        this.f38875l = true;
        if (i10 == 1) {
            b10 = ((f) this.f28066b).getRoot();
            frameLayout = ((f) this.f28066b).f48702e;
        } else if (i10 != 2) {
            b10 = ((f) this.f28066b).getRoot();
            frameLayout = ((f) this.f28066b).f48703f;
        } else {
            b10 = ((f) this.f28066b).getRoot();
            frameLayout = ((f) this.f28066b).f48704g;
        }
        b10.scrollTo(0, frameLayout.getTop());
    }

    public void F1(q2 q2Var) {
        this.f38874k = q2Var;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f38880q = (HomecareAviraReportViewModel) new w0(requireActivity()).a(HomecareAviraReportViewModel.class);
        w1();
        v1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: s1 */
    public f q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return f.d(layoutInflater, viewGroup, false);
    }
}
