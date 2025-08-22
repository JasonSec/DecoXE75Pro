package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.s0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import g8.s1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class DpiTimeLimitsFragment extends h1<s1, AtHomeProfileDetailViewModel> {
    protected static final String E4 = "ProfileDpiAppLimitRule";
    protected static final String M4 = "IS_QUICK_LIMIT";
    private boolean E3 = false;
    private c M3;
    protected ProfileDpiAppLimitRule O2;
    private s0 V2;

    /* renamed from: w3  reason: collision with root package name */
    private a f36403w3;

    public interface a {
        void a(ProfileDpiAppLimitRule profileDpiAppLimitRule);
    }

    private void M3(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        profileDpiAppLimitRule.setMode(this.O2.getMode());
        if ("daily".equals(this.O2.getMode())) {
            profileDpiAppLimitRule.setDailyTime(this.O2.getDailyTime());
        } else if ("workday".equals(this.O2.getMode())) {
            profileDpiAppLimitRule.setWorkdayTimeLimit(this.O2.getWorkdayTimeLimit());
            profileDpiAppLimitRule.setWorkdayTime(this.O2.getWorkdayTime());
            profileDpiAppLimitRule.setWeekendTimeLimit(this.O2.getWeekendTimeLimit());
            profileDpiAppLimitRule.setWeekendTime(this.O2.getWeekendTime());
        } else {
            profileDpiAppLimitRule.setEnableCustomDay(this.O2.getEnableCustomDay());
            profileDpiAppLimitRule.setCustomTime(this.O2.getCustomTime());
        }
    }

    private byte O3(boolean z10, int i10) {
        byte byteValue = this.O2.getEnableCustomDay() == null ? 0 : this.O2.getEnableCustomDay().byteValue();
        return (byte) (z10 ? (1 << (6 - i10)) | byteValue : (127 - (1 << (6 - i10))) & byteValue);
    }

    private void P3(String str) {
        ProfileDpiAppLimitRule profileDpiAppLimitRule = this.O2;
        Boolean bool = Boolean.TRUE;
        profileDpiAppLimitRule.setEnable(bool);
        this.O2.setMode(str);
        boolean z10 = true;
        this.V2.U(this.O2, true);
        ((s1) this.Y).f47602g.setVisibility(0);
        ((s1) this.Y).f47607l.setVisibility("workday".equals(str) ? 0 : 8);
        ((s1) this.Y).f47601f.setActionChecked("daily".equals(str));
        ((s1) this.Y).f47603h.setActionChecked("workday".equals(str));
        ((s1) this.Y).f47600e.setActionChecked("custom".equals(str));
        if (("workday".equals(str) && !bool.equals(this.O2.getWeekendTimeLimit()) && !bool.equals(this.O2.getWorkdayTimeLimit())) || ("custom".equals(str) && (this.O2.getEnableCustomDay() == null || this.O2.getEnableCustomDay().byteValue() == 0))) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0083, code lost:
        r0.setEnableCustomDay(java.lang.Byte.valueOf(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00df, code lost:
        if ("workday".equals(r5.O2.getMode()) == false) goto L_0x00fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00e1, code lost:
        r6 = java.lang.Boolean.TRUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00ed, code lost:
        if (r6.equals(r5.O2.getWeekendTimeLimit()) != false) goto L_0x00fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00f9, code lost:
        if (r6.equals(r5.O2.getWorkdayTimeLimit()) == false) goto L_0x011e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0107, code lost:
        if ("custom".equals(r5.O2.getMode()) == false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x010f, code lost:
        if (r5.O2.getEnableCustomDay() == null) goto L_0x011e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x011b, code lost:
        if (r5.O2.getEnableCustomDay().byteValue() == 0) goto L_0x011e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x011d, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x011e, code lost:
        h2(java.lang.Boolean.valueOf(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0125, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005e, code lost:
        r0.setCustomTime(r4, r3);
        r0 = r5.O2;
        r6 = O3(r6.c(), r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q3(com.tplink.apps.feature.parentalcontrols.athome.bean.c r6) {
        /*
            r5 = this;
            int r0 = r6.b()
            r1 = 0
            r2 = 1
            switch(r0) {
                case 32: goto L_0x00b9;
                case 33: goto L_0x00a2;
                case 34: goto L_0x008b;
                case 35: goto L_0x006c;
                case 36: goto L_0x0053;
                case 37: goto L_0x0047;
                case 38: goto L_0x003b;
                case 39: goto L_0x002f;
                case 40: goto L_0x0023;
                case 41: goto L_0x000b;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x00d3
        L_0x000b:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r0.setCustomTime(r1, r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r6 = r6.c()
            byte r6 = r5.O3(r6, r1)
            goto L_0x0083
        L_0x0023:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r4 = 6
            goto L_0x005e
        L_0x002f:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r4 = 5
            goto L_0x005e
        L_0x003b:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r4 = 4
            goto L_0x005e
        L_0x0047:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r4 = 3
            goto L_0x005e
        L_0x0053:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r4 = 2
        L_0x005e:
            r0.setCustomTime(r4, r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r6 = r6.c()
            byte r6 = r5.O3(r6, r4)
            goto L_0x0083
        L_0x006c:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            int r3 = r3.intValue()
            r0.setCustomTime(r2, r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r6 = r6.c()
            byte r6 = r5.O3(r6, r2)
        L_0x0083:
            java.lang.Byte r6 = java.lang.Byte.valueOf(r6)
            r0.setEnableCustomDay(r6)
            goto L_0x00d3
        L_0x008b:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            r0.setWeekendTime(r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r6 = r6.c()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r0.setWeekendTimeLimit(r6)
            goto L_0x00d3
        L_0x00a2:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Integer r3 = r6.a()
            r0.setWorkdayTime(r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r6 = r6.c()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r0.setWorkdayTimeLimit(r6)
            goto L_0x00d3
        L_0x00b9:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            boolean r3 = r6.c()
            if (r3 == 0) goto L_0x00ca
            java.lang.Integer r6 = r6.a()
            int r6 = r6.intValue()
            goto L_0x00cc
        L_0x00ca:
            r6 = 1440(0x5a0, float:2.018E-42)
        L_0x00cc:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.setDailyTime(r6)
        L_0x00d3:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.O2
            java.lang.String r6 = r6.getMode()
            java.lang.String r0 = "workday"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L_0x00fb
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Boolean r0 = r0.getWeekendTimeLimit()
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L_0x00fb
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.O2
            java.lang.Boolean r0 = r0.getWorkdayTimeLimit()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x011e
        L_0x00fb:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.O2
            java.lang.String r6 = r6.getMode()
            java.lang.String r0 = "custom"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L_0x011d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.O2
            java.lang.Byte r6 = r6.getEnableCustomDay()
            if (r6 == 0) goto L_0x011e
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.O2
            java.lang.Byte r6 = r6.getEnableCustomDay()
            byte r6 = r6.byteValue()
            if (r6 == 0) goto L_0x011e
        L_0x011d:
            r1 = r2
        L_0x011e:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            r5.h2(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiTimeLimitsFragment.Q3(com.tplink.apps.feature.parentalcontrols.athome.bean.c):void");
    }

    private void R3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        h2(Boolean.TRUE);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_add));
        V1(new b1(this));
        D2(getString(c.h.parent_control_set_limits));
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_time_limits));
    }

    private void S3() {
        if (Boolean.TRUE.equals(this.O2.getEnable())) {
            P3(this.O2.getMode());
        }
        this.V2.l(new z0(this));
    }

    private boolean U3() {
        e R;
        if (this.f36403w3 == null || (R = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2).R()) == null || R.f() == null || ((AtHomeProfileDetailViewModel) this.V1).Y() > R.f().size()) {
            return false;
        }
        new b(requireContext()).n(getString(c.h.parent_control_dpi_app_limit_reach_max, Integer.valueOf(((AtHomeProfileDetailViewModel) this.V1).Y()))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(TPModalBottomSheet tPModalBottomSheet) {
        N3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiTimeLimitsFragment", "lambda$initEditView$6", new Object[]{view}))) {
            Q3((com.tplink.apps.feature.parentalcontrols.athome.bean.c) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiTimeLimitsFragment", "lambda$initView$1", new Object[]{view}))) {
            P3("daily");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiTimeLimitsFragment", "lambda$initView$2", new Object[]{view}))) {
            P3("workday");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiTimeLimitsFragment", "lambda$initView$3", new Object[]{view}))) {
            P3("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiTimeLimitsFragment", "lambda$initView$4", new Object[]{view}))) {
            e4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(Boolean bool) {
        Dialog dialog;
        String string;
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            if (((AtHomeProfileDetailViewModel) this.V1).N2()) {
                dialog = getDialog();
                string = getString(c.h.parent_control_dpi_app_limit_reach_max, Integer.valueOf(((AtHomeProfileDetailViewModel) this.V1).Y()));
            } else {
                dialog = getDialog();
                string = getString(this.E3 ? c.h.parent_control_dpi_common_failed : c.k.common_failed);
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(dialog, string);
            return;
        }
        if (this.E3) {
            com.tplink.design.dialog.b.t(requireContext(), Integer.valueOf(c.k.common_succeeded));
        } else {
            dismiss();
        }
        this.f36403w3.a((ProfileDpiAppLimitRule) null);
    }

    public static DpiTimeLimitsFragment c4(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(E4, profileDpiAppLimitRule);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(M4, z10);
        DpiTimeLimitsFragment dpiTimeLimitsFragment = new DpiTimeLimitsFragment();
        dpiTimeLimitsFragment.setArguments(bundle);
        return dpiTimeLimitsFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        R3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public s1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return s1.a(view);
    }

    /* access modifiers changed from: protected */
    public void N3() {
        if (!((AtHomeProfileDetailViewModel) this.V1).m()) {
            w3(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_TIME_LIMITS);
            ((AtHomeProfileDetailViewModel) this.V1).P();
        } else if (!U3()) {
            ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule();
            List<String> categoryList = this.O2.getCategoryList();
            List<String> appList = this.O2.getAppList();
            if (categoryList != null) {
                Collections.sort(categoryList);
            }
            if (appList != null) {
                Collections.sort(appList);
            }
            profileDpiAppLimitRule.setEnable(this.O2.getEnable());
            profileDpiAppLimitRule.setCategoryList(categoryList);
            profileDpiAppLimitRule.setAppList(appList);
            Boolean bool = Boolean.TRUE;
            if (bool.equals(this.O2.getEnable())) {
                profileDpiAppLimitRule.setEnable(bool);
                M3(profileDpiAppLimitRule);
            } else {
                profileDpiAppLimitRule.setEnable(Boolean.FALSE);
            }
            ((AtHomeProfileDetailViewModel) this.V1).Q1(this.f36482b2, Collections.singletonList(profileDpiAppLimitRule));
            com.tplink.design.dialog.b.l(requireContext());
        }
    }

    /* access modifiers changed from: protected */
    public void T3() {
        if (this.O2.getMode() == null) {
            this.O2.setMode("daily");
        }
        if (this.O2.getDailyTime() == null) {
            this.O2.setDailyTime(0);
        }
        if (this.O2.getWorkdayTimeLimit() == null) {
            this.O2.setWorkdayTimeLimit(Boolean.FALSE);
        }
        if (this.O2.getWorkdayTime() == null) {
            this.O2.setWorkdayTime(0);
        }
        if (this.O2.getWeekendTimeLimit() == null) {
            this.O2.setWeekendTimeLimit(Boolean.FALSE);
        }
        if (this.O2.getWeekendTime() == null) {
            this.O2.setWeekendTime(0);
        }
        if (this.O2.getEnableCustomDay() == null) {
            this.O2.setEnableCustomDay((byte) 0);
        }
        if (this.O2.getCustomTime() == null) {
            this.O2.setCustomTime(new ArrayList(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0})));
        }
        if ("daily".equals(this.O2.getMode()) && this.O2.getDailyTime().intValue() == 0) {
            this.O2.setDailyTime(60);
        }
    }

    public void d4(a aVar) {
        this.f36403w3 = aVar;
    }

    /* access modifiers changed from: protected */
    public void e4() {
        Class cls;
        FragmentManager fragmentManager;
        AtHomeBaseModalSheet atHomeBaseModalSheet;
        if (((AtHomeProfileDetailViewModel) this.V1).J0()) {
            atHomeBaseModalSheet = AtHomeWorkdaySplitEditFragment.X3(this.f36482b2);
            fragmentManager = getChildFragmentManager();
            cls = AtHomeWorkdaySplitEditFragment.class;
        } else {
            atHomeBaseModalSheet = AtHomeWorkdayEditFragment.Z3(this.f36482b2);
            fragmentManager = getChildFragmentManager();
            cls = AtHomeWorkdayEditFragment.class;
        }
        atHomeBaseModalSheet.show(fragmentManager, cls.getName());
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void t3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O2 = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) arguments.getSerializable(E4));
            this.f36482b2 = arguments.getString(AtHomeBaseActivity.S);
            T3();
            this.E3 = arguments.getBoolean(M4, false);
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        s0 s0Var = new s0();
        this.V2 = s0Var;
        ((s1) this.Y).f47602g.setAdapter(s0Var);
        ((s1) this.Y).f47601f.getActionRadio().setClickable(false);
        ((s1) this.Y).f47603h.getActionRadio().setClickable(false);
        ((s1) this.Y).f47600e.getActionRadio().setClickable(false);
        ((s1) this.Y).f47601f.setOnClickListener(new v0(this));
        ((s1) this.Y).f47603h.setOnClickListener(new w0(this));
        ((s1) this.Y).f47600e.setOnClickListener(new x0(this));
        ((s1) this.Y).f47598c.setOnClickListener(new y0(this));
        ((s1) this.Y).f47607l.setVisibility(8);
        S3();
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(this, new a1(this));
    }
}
