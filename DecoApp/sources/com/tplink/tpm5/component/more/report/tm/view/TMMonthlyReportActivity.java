package com.tplink.tpm5.component.more.report.tm.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.StringRes;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import ci.u;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.report.tm.bean.MonthlyNetworkBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.j4;
import gk.qq;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class TMMonthlyReportActivity extends BaseActivity implements TabLayout.d {
    public static final int O2 = 0;

    /* renamed from: i2  reason: collision with root package name */
    public static final String f64510i2 = "m6_message_id";

    /* renamed from: v2  reason: collision with root package name */
    public static final String f64511v2 = "m6_monthly_mode";

    /* renamed from: w2  reason: collision with root package name */
    public static final int f64512w2 = 1;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f64513x2 = 2;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f64514y2 = -1;
    private final List<String> Q = new ArrayList();
    private final List<NewMonthlyReportBean> S = new ArrayList();
    private int V1;
    private final g<Intent> W = registerForActivityResult(new b.n(), new i(this));
    private String X;
    private int Y = -1;
    private int Z = -1;

    /* renamed from: b1  reason: collision with root package name */
    private NewMonthlyReportBean f64515b1;

    /* renamed from: b2  reason: collision with root package name */
    private c f64516b2;

    /* renamed from: i1  reason: collision with root package name */
    private int f64517i1 = 1;

    /* renamed from: v1  reason: collision with root package name */
    private u f64518v1;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public j4 f64519x1;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f64520y1;

    private String A2(NewMonthlyReportBean newMonthlyReportBean, boolean z10) {
        int i10 = R.string.m6_monthly_report_january;
        String string = getString(R.string.m6_monthly_report_january);
        if (newMonthlyReportBean == null) {
            return string;
        }
        int month = newMonthlyReportBean.getMonth();
        if (month <= 0) {
            month += 12;
        }
        String valueOf = z10 ? String.valueOf(newMonthlyReportBean.getYear()) : "";
        switch (month) {
            case 1:
                break;
            case 2:
                i10 = R.string.m6_monthly_report_february;
                break;
            case 3:
                i10 = R.string.m6_monthly_report_march;
                break;
            case 4:
                i10 = R.string.m6_monthly_report_april;
                break;
            case 5:
                i10 = R.string.m6_monthly_report_may;
                break;
            case 6:
                i10 = R.string.m6_monthly_report_june;
                break;
            case 7:
                i10 = R.string.m6_monthly_report_july;
                break;
            case 8:
                i10 = R.string.m6_monthly_report_august;
                break;
            case 9:
                i10 = R.string.m6_monthly_report_september;
                break;
            case 10:
                i10 = R.string.m6_monthly_report_october;
                break;
            case 11:
                i10 = R.string.m6_monthly_report_november;
                break;
            case 12:
                i10 = R.string.m6_monthly_report_december;
                break;
        }
        string = getString(i10);
        if (!z10) {
            return string;
        }
        return string + ", " + valueOf;
    }

    private int B2(NewMonthlyReportBean newMonthlyReportBean, int i10) {
        int i11 = (newMonthlyReportBean == null || (newMonthlyReportBean.getSecurity() == null && newMonthlyReportBean.getNetworkOptimization() == null && newMonthlyReportBean.getCalculateDailyClients() == null)) ? 0 : 1;
        boolean z10 = newMonthlyReportBean != null && newMonthlyReportBean.getParentalControl() != null && this.f64518v1.R() && !newMonthlyReportBean.getParentalControl().getOwners().isEmpty();
        if (i10 == 1) {
            return i11;
        }
        if (i10 != 2) {
            return 0;
        }
        if (i11 == 0 || !z10) {
            return i11 != 0 ? 1 : 0;
        }
        return 2;
    }

    private TabLayout.g C2(@StringRes int i10) {
        TabLayout.g I = this.f64519x1.f82840q.I();
        I.u(R.layout.layout_report_tab);
        TextView textView = (TextView) I.g().findViewById(R.id.tab_custom);
        if (textView != null) {
            textView.setText(i10);
        }
        return I;
    }

    private void D0() {
        p.t().B2(this.f64518v1.P());
        y2();
        x2();
        K2();
        T2();
    }

    private NewMonthlyReportBean D2(int i10, int i11) {
        int i12 = i10 - 1;
        if (i11 > 2) {
            i12 = i10;
        }
        return this.f64518v1.z(i12, (i11 - 2) + ((i10 - i12) * 12));
    }

    private void E2() {
        this.W.b(new Intent(this, TMMonthlyReportSettingActivity.class));
    }

    private void F2() {
        if (this.S.size() <= 1) {
            this.f64519x1.f82834k.setOnClickListener((View.OnClickListener) null);
            this.f64519x1.f82835l.setOnClickListener((View.OnClickListener) null);
            this.f64519x1.f82834k.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            this.f64519x1.f82835l.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            return;
        }
        this.f64519x1.f82834k.setOnClickListener(new c(this));
        this.f64519x1.f82835l.setOnClickListener(new d(this));
        this.f64519x1.f82835l.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_down_surface, 0);
        this.f64519x1.f82834k.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_down_surface, 0);
    }

    private void G2(List<NewMonthlyReportBean> list) {
        if (!list.isEmpty()) {
            int i10 = 0;
            NewMonthlyReportBean newMonthlyReportBean = list.get(0);
            if (newMonthlyReportBean != null) {
                this.S.add(newMonthlyReportBean);
                int year = newMonthlyReportBean.getYear();
                int month = newMonthlyReportBean.getMonth();
                NewMonthlyReportBean z22 = z2(year, month);
                NewMonthlyReportBean D2 = D2(year, month);
                if (z22 != null) {
                    this.S.add(z22);
                }
                if (D2 != null) {
                    this.S.add(D2);
                }
                w2();
                int i11 = (((year * 12) + month) - (this.Y * 12)) - this.Z;
                if (i11 >= 0 && i11 < this.S.size()) {
                    i10 = i11;
                }
                W2(i10);
            }
        }
    }

    private void H2(List<NewMonthlyReportBean> list) {
        if (!list.isEmpty()) {
            NewMonthlyReportBean newMonthlyReportBean = list.get(0);
            this.Y = newMonthlyReportBean.getYear();
            this.Z = newMonthlyReportBean.getMonth();
            this.S.add(newMonthlyReportBean);
            NewMonthlyReportBean z22 = z2(this.Y, this.Z);
            if (z22 != null) {
                this.S.add(z22);
            }
            NewMonthlyReportBean D2 = D2(this.Y, this.Z);
            if (D2 != null) {
                this.S.add(D2);
            }
        }
        w2();
        if (!this.S.isEmpty()) {
            this.f64515b1 = this.S.get(0);
        }
        W2(0);
    }

    private void I2(NewMonthlyReportBean newMonthlyReportBean) {
        this.f64519x1.f82831h.setVisibility(0);
        this.f64519x1.f82830g.setVisibility(0);
        this.f64519x1.f82832i.setVisibility(0);
        this.f64519x1.f82840q.L();
        this.f64519x1.f82840q.t();
        if (!(newMonthlyReportBean == null || (newMonthlyReportBean.getSecurity() == null && newMonthlyReportBean.getNetworkOptimization() == null && newMonthlyReportBean.getCalculateDailyClients() == null))) {
            this.f64519x1.f82840q.i(C2(R.string.homecare_network_scanner_type_network));
            TMNetworkFragment tMNetworkFragment = new TMNetworkFragment();
            MonthlyNetworkBean monthlyNetworkBean = new MonthlyNetworkBean();
            monthlyNetworkBean.setSecurityBean(newMonthlyReportBean.getSecurity());
            monthlyNetworkBean.setNetworkOptimizationBean(newMonthlyReportBean.getNetworkOptimization());
            monthlyNetworkBean.setDailyClientsBean(newMonthlyReportBean.getCalculateDailyClients());
            monthlyNetworkBean.setDailyFlowBean(newMonthlyReportBean.getCalculateDailyFlow());
            Bundle bundle = new Bundle();
            bundle.putSerializable(TMNetworkFragment.f64522s, monthlyNetworkBean);
            bundle.putInt(TMNetworkFragment.f64523t, this.Y);
            bundle.putInt(TMNetworkFragment.f64524u, this.Z);
            tMNetworkFragment.setArguments(bundle);
            B0().u().C(R.id.fragment_protection, tMNetworkFragment).q();
            if (this.f64519x1.f82840q.D(0) != null) {
                this.f64519x1.f82840q.D(0).C(R.string.homecare_network_scanner_type_network);
                TPTabLayout tPTabLayout = this.f64519x1.f82840q;
                tPTabLayout.a0(tPTabLayout.D(0));
            }
        }
        if (newMonthlyReportBean != null && newMonthlyReportBean.getParentalControl() != null && this.f64518v1.R() && !newMonthlyReportBean.getParentalControl().getOwners().isEmpty()) {
            this.f64519x1.f82840q.i(C2(R.string.m6_setting_setting_parent_control));
            TMParentControlFragment tMParentControlFragment = new TMParentControlFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(TMParentControlFragment.f64539s, newMonthlyReportBean.getParentalControl());
            tMParentControlFragment.setArguments(bundle2);
            B0().u().C(R.id.fragment_parent_control, tMParentControlFragment).q();
            if (this.f64519x1.f82840q.D(1) != null) {
                this.f64519x1.f82840q.D(1).C(R.string.m6_setting_setting_parent_control);
                TPTabLayout tPTabLayout2 = this.f64519x1.f82840q;
                tPTabLayout2.a0(tPTabLayout2.D(1));
            }
        }
        if (newMonthlyReportBean != null && (!(newMonthlyReportBean.getShortcutAutomation() == null && newMonthlyReportBean.getIotDeviceStatus() == null) && this.f64518v1.U())) {
            this.f64519x1.f82840q.i(C2(R.string.common_smart));
            TMSmartFragment tMSmartFragment = new TMSmartFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putSerializable(TMSmartFragment.f64548o, newMonthlyReportBean.getIotDeviceStatus());
            bundle3.putSerializable(TMSmartFragment.f64549p, newMonthlyReportBean.getShortcutAutomation());
            tMSmartFragment.setArguments(bundle3);
            B0().u().C(R.id.fragment_smart, tMSmartFragment).q();
            if (this.f64519x1.f82840q.D(2) != null) {
                this.f64519x1.f82840q.D(2).C(R.string.common_smart);
                TPTabLayout tPTabLayout3 = this.f64519x1.f82840q;
                tPTabLayout3.a0(tPTabLayout3.D(2));
            }
        }
        this.f64519x1.f82840q.h(this);
    }

    private void J2(int i10) {
        this.f64519x1.f82834k.setText(this.Q.get(i10));
        this.f64519x1.f82835l.setText(this.Q.get(i10));
    }

    private void K2() {
        this.f64519x1.f82825b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                TMMonthlyReportActivity.this.f64519x1.f82829f.setAlpha(abs);
                TMMonthlyReportActivity.this.f64519x1.f82835l.setAlpha(1.0f - abs);
                if (((double) Math.abs(i10)) < 0.1d && TMMonthlyReportActivity.this.f64519x1.f82840q.D(0) != null) {
                    TabLayout.g D = TMMonthlyReportActivity.this.f64519x1.f82840q.D(0);
                    Objects.requireNonNull(D);
                    D.r();
                }
            }
        });
        this.f64519x1.f82839p.setOnScrollChangeListener(new e(this));
        this.f64519x1.f82833j.setBlankActionClickListener(new f(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.f64516b2 == null) {
            this.f64516b2 = new c();
        }
        if (!this.f64516b2.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMMonthlyReportActivity", "lambda$handleMonthStatusAndClickEvent$2", new Object[]{view}))) {
            U2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.f64516b2 == null) {
            this.f64516b2 = new c();
        }
        if (!this.f64516b2.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMMonthlyReportActivity", "lambda$handleMonthStatusAndClickEvent$3", new Object[]{view}))) {
            U2();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0061, code lost:
        if (r0.f64519x1.f82840q.D(B2(r0.f64515b1, 1)) != null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0031, code lost:
        if (r0.f64519x1.f82840q.D(B2(r0.f64515b1, 2)) != null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0033, code lost:
        r1 = r0.f64519x1.f82840q;
        r2 = B2(r0.f64515b1, r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void N2(androidx.core.widget.NestedScrollView r1, int r2, int r3, int r4, int r5) {
        /*
            r0 = this;
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.getHitRect(r2)
            boolean r1 = r0.f64520y1
            r3 = 0
            if (r1 == 0) goto L_0x0011
            r0.f64520y1 = r3
            goto L_0x0090
        L_0x0011:
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            r1.N(r0)
            gk.j4 r1 = r0.f64519x1
            android.widget.FrameLayout r1 = r1.f82832i
            boolean r1 = r1.getLocalVisibleRect(r2)
            if (r1 == 0) goto L_0x0048
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean r4 = r0.f64515b1
            r5 = 2
            int r4 = r0.B2(r4, r5)
            com.google.android.material.tabs.TabLayout$g r1 = r1.D(r4)
            if (r1 == 0) goto L_0x0048
        L_0x0033:
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean r2 = r0.f64515b1
            int r2 = r0.B2(r2, r5)
        L_0x003d:
            com.google.android.material.tabs.TabLayout$g r1 = r1.D(r2)
            java.util.Objects.requireNonNull(r1)
            r1.r()
            goto L_0x0089
        L_0x0048:
            gk.j4 r1 = r0.f64519x1
            android.widget.FrameLayout r1 = r1.f82830g
            boolean r1 = r1.getLocalVisibleRect(r2)
            if (r1 == 0) goto L_0x0064
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean r4 = r0.f64515b1
            r5 = 1
            int r4 = r0.B2(r4, r5)
            com.google.android.material.tabs.TabLayout$g r1 = r1.D(r4)
            if (r1 == 0) goto L_0x0064
            goto L_0x0033
        L_0x0064:
            gk.j4 r1 = r0.f64519x1
            android.widget.FrameLayout r1 = r1.f82831h
            boolean r1 = r1.getLocalVisibleRect(r2)
            if (r1 == 0) goto L_0x0089
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean r2 = r0.f64515b1
            int r2 = r0.B2(r2, r3)
            com.google.android.material.tabs.TabLayout$g r1 = r1.D(r2)
            if (r1 == 0) goto L_0x0089
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean r2 = r0.f64515b1
            int r2 = r0.B2(r2, r3)
            goto L_0x003d
        L_0x0089:
            gk.j4 r1 = r0.f64519x1
            com.tplink.design.tablayout.TPTabLayout r1 = r1.f82840q
            r1.h(r0)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity.N2(androidx.core.widget.NestedScrollView, int, int, int, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f64516b2 == null) {
            this.f64516b2 = new c();
        }
        if (!this.f64516b2.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMMonthlyReportActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.f64518v1.S()) {
                this.f64518v1.y();
                this.f64519x1.f82833j.setLoading(true);
                this.f64519x1.f82834k.setVisibility(4);
                this.f64519x1.f82835l.setVisibility(4);
                return;
            }
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(ActivityResult activityResult) {
        if (activityResult.c() == 0) {
            T2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(qq qqVar, String str, View view) {
        if (this.f64516b2 == null) {
            this.f64516b2 = new c();
        }
        if (!this.f64516b2.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMMonthlyReportActivity", "lambda$showMonthSelectDialog$6", new Object[]{view}))) {
            this.V1 = qqVar.f84832c.getSelectedPosition();
            W2(qqVar.f84832c.getSelectedPosition());
            Fragment s02 = B0().s0(str);
            if (s02 != null) {
                B0().u().B(s02).q();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(String str, TPModalBottomSheet tPModalBottomSheet, View view) {
        qq a10 = qq.a(view);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.S.size(); i10++) {
            arrayList.add(A2(this.S.get(i10), this.S.get(i10).getYear() != this.S.get(0).getYear()));
        }
        a10.f84832c.setData(arrayList);
        a10.f84832c.setSelectedPosition(this.V1);
        a10.f84832c.setFocusable(false);
        a10.f84831b.setOnClickListener(new j(this, a10, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(List list) {
        this.f64519x1.f82833j.setLoading(false);
        this.f64519x1.f82834k.setVisibility(0);
        this.f64519x1.f82835l.setVisibility(0);
        if (list == null || list.isEmpty()) {
            boolean S2 = this.f64518v1.S();
            this.f64519x1.f82833j.setVisibility(0);
            this.f64519x1.f82833j.setBlankLabel(S2 ? R.string.report_fail_load : R.string.monthly_report_off);
            this.f64519x1.f82833j.setBlankActionText(S2 ? R.string.common_try_again : R.string.monthly_report_turn_on_now);
            this.f64519x1.f82833j.setBlankActionTextVisibility(true);
            this.f64519x1.f82834k.setVisibility(4);
            this.f64519x1.f82835l.setVisibility(4);
        } else {
            this.f64519x1.f82833j.setVisibility(8);
            this.S.clear();
            if (this.f64517i1 == 1) {
                H2(list);
            } else {
                G2(list);
            }
            this.P.a(this.f64519x1.f82837n, IAMPageId.PAGE_TM_REPORT);
        }
        F2();
    }

    private void T2() {
        this.f64519x1.f82837n.setVisibility(8);
        this.f64519x1.f82833j.setVisibility(0);
        this.f64519x1.f82833j.setLoading(true);
        this.f64519x1.f82834k.setVisibility(4);
        this.f64519x1.f82835l.setVisibility(4);
        this.f64519x1.f82831h.setVisibility(8);
        this.f64519x1.f82830g.setVisibility(8);
        this.f64519x1.f82832i.setVisibility(8);
        this.f64519x1.f82840q.L();
        this.f64518v1.y();
    }

    private void U2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_date).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_month_select).h(false).z(false).g(new h(this, "picker_select_dialog")).L(B0(), "picker_select_dialog");
    }

    private void V2() {
        this.f64518v1.A().j(this, new g(this));
    }

    private void W2(int i10) {
        if (!this.f64518v1.S()) {
            this.f64519x1.f82833j.setVisibility(0);
            this.f64519x1.f82833j.setBlankLabel((int) R.string.monthly_report_off);
            this.f64519x1.f82833j.setBlankActionText((int) R.string.monthly_report_turn_on_now);
            this.f64519x1.f82833j.setBlankActionTextVisibility(true);
        } else if (i10 >= 0 && i10 < this.S.size()) {
            this.f64515b1 = this.S.get(i10);
            J2(i10);
            NewMonthlyReportBean newMonthlyReportBean = this.f64515b1;
            if (newMonthlyReportBean == null || (newMonthlyReportBean.getCalculateDailyClients() == null && this.f64515b1.getCalculateDailyFlow() == null && this.f64515b1.getSecurity() == null && this.f64515b1.getIotDeviceStatus() == null && this.f64515b1.getNetworkOptimization() == null && this.f64515b1.getParentalControl() == null && this.f64515b1.getShortcutAutomation() == null)) {
                this.f64519x1.f82833j.setVisibility(0);
                this.f64519x1.f82833j.setBlankActionTextVisibility(false);
                this.f64519x1.f82833j.setBlankLabel((int) R.string.homecare_report_no_monthly_data);
                return;
            }
            this.Y = this.f64515b1.getYear();
            this.Z = this.f64515b1.getMonth();
            I2(this.f64515b1);
            this.f64519x1.f82833j.setVisibility(8);
        }
    }

    private void w2() {
        this.Q.clear();
        for (int i10 = 0; i10 < this.S.size(); i10++) {
            this.Q.add(A2(this.S.get(i10), this.S.get(i10).getYear() != this.S.get(0).getYear()));
        }
    }

    private void x2() {
        if (!TextUtils.isEmpty(this.X)) {
            TMPMessageBean B = this.f64518v1.B(this.X);
            if (B == null || B.getNewReportContentV2() == null) {
                this.f64517i1 = 1;
                return;
            }
            this.Y = Integer.parseInt(B.getNewReportContentV2().getYear());
            this.Z = Integer.parseInt(B.getNewReportContentV2().getMonth());
        }
    }

    private void y2() {
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra(f64511v2, 1);
            this.f64517i1 = intExtra;
            if (intExtra == 2) {
                this.X = getIntent().getStringExtra(f64510i2);
            }
        }
    }

    private NewMonthlyReportBean z2(int i10, int i11) {
        int i12 = i10 - 1;
        if (i11 != 1) {
            i12 = i10;
        }
        return this.f64518v1.z(i12, (i11 - 1) + ((i10 - i12) * 12));
    }

    public void C(TabLayout.g gVar) {
    }

    public void N(TabLayout.g gVar) {
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f64518v1 = (u) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(u.class);
        D0();
        V2();
        com.tplink.design.util.accessibility.g.g(this.f64519x1.f82834k).g();
        com.tplink.design.util.accessibility.g.g(this.f64519x1.f82835l).g();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_settings_surface, menu);
        menu.findItem(R.id.settings).setVisible(this.f64518v1.Q());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.settings) {
            E2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void q(TabLayout.g gVar) {
        FrameLayout frameLayout;
        NestedScrollView nestedScrollView;
        this.f64520y1 = true;
        int k10 = gVar.k();
        if (k10 == 0) {
            j4 j4Var = this.f64519x1;
            nestedScrollView = j4Var.f82839p;
            frameLayout = j4Var.f82831h;
        } else if (k10 == 1) {
            j4 j4Var2 = this.f64519x1;
            nestedScrollView = j4Var2.f82839p;
            frameLayout = j4Var2.f82830g;
        } else if (k10 == 2) {
            j4 j4Var3 = this.f64519x1;
            nestedScrollView = j4Var3.f82839p;
            frameLayout = j4Var3.f82832i;
        } else {
            return;
        }
        nestedScrollView.scrollTo(0, frameLayout.getTop());
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        j4 c10 = j4.c(getLayoutInflater());
        this.f64519x1 = c10;
        setContentView((View) c10.getRoot());
    }
}
