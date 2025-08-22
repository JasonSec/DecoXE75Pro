package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.s0;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.e;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class DpiSetLimitsActivity extends g1<e, AtHomeProfileDetailViewModel> {

    /* renamed from: y1  reason: collision with root package name */
    protected static final String f36398y1 = "ProfileDpiAppLimitRule";
    protected ProfileDpiAppLimitRule Z;

    /* renamed from: b1  reason: collision with root package name */
    private ProfileDpiAppLimitRule f36399b1;

    /* renamed from: i1  reason: collision with root package name */
    private s0 f36400i1;

    /* renamed from: v1  reason: collision with root package name */
    private MenuItem f36401v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f36402x1;

    private void A2(String str) {
        this.Z.setEnable(Boolean.TRUE);
        this.Z.setMode(str);
        this.f36400i1.U(this.Z, true);
        int i10 = 0;
        ((e) this.J).f47234f.setVisibility(0);
        MaterialCardView materialCardView = ((e) this.J).f47239k;
        if (!"workday".equals(str)) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
        ((e) this.J).f47233e.setActionChecked("daily".equals(str));
        ((e) this.J).f47235g.setActionChecked("workday".equals(str));
        ((e) this.J).f47232d.setActionChecked("custom".equals(str));
        MenuItem menuItem = this.f36401v1;
        if (menuItem != null) {
            menuItem.setEnabled(E2(str));
        }
    }

    private void C2(com.tplink.apps.feature.parentalcontrols.athome.bean.c cVar) {
        int i10;
        int i11;
        ProfileDpiAppLimitRule profileDpiAppLimitRule;
        switch (cVar.b()) {
            case 32:
                this.Z.setDailyTime(Integer.valueOf(cVar.c() ? cVar.a().intValue() : 1440));
                break;
            case 33:
                this.Z.setWorkdayTime(cVar.a());
                this.Z.setWorkdayTimeLimit(Boolean.valueOf(cVar.c()));
                break;
            case 34:
                this.Z.setWeekendTime(cVar.a());
                this.Z.setWeekendTimeLimit(Boolean.valueOf(cVar.c()));
                break;
            case 35:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 1;
                break;
            case 36:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 2;
                break;
            case 37:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 3;
                break;
            case 38:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 4;
                break;
            case 39:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 5;
                break;
            case 40:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 6;
                break;
            case 41:
                profileDpiAppLimitRule = this.Z;
                i11 = cVar.a().intValue();
                i10 = 0;
                break;
        }
        profileDpiAppLimitRule.setCustomTime(i10, i11);
        this.Z.setEnableCustomDay(Byte.valueOf(z2(cVar.c(), i10)));
        MenuItem menuItem = this.f36401v1;
        if (menuItem != null) {
            menuItem.setEnabled(E2(this.Z.getMode()));
        }
    }

    private void D2() {
        ((e) this.J).f47237i.f22378b.setTitle(c.h.parent_control_set_limits);
        s0 s0Var = new s0();
        this.f36400i1 = s0Var;
        ((e) this.J).f47234f.setAdapter(s0Var);
        this.f36400i1.l(new p0(this));
        ((e) this.J).f47233e.getActionRadio().setClickable(false);
        ((e) this.J).f47235g.getActionRadio().setClickable(false);
        ((e) this.J).f47232d.getActionRadio().setClickable(false);
        ((e) this.J).f47233e.setOnClickListener(new q0(this));
        ((e) this.J).f47235g.setOnClickListener(new r0(this));
        ((e) this.J).f47232d.setOnClickListener(new s0(this));
        ((e) this.J).f47230b.setOnClickListener(new t0(this));
        ((e) this.J).f47230b.setVisibility(8);
        A2(this.Z.getMode());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        if (r0.equals(r2.Z.getWorkdayTimeLimit()) == false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean E2(java.lang.String r3) {
        /*
            r2 = this;
            boolean r0 = r2.O1()
            if (r0 == 0) goto L_0x0046
            java.lang.String r0 = "workday"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0028
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r1 = r2.Z
            java.lang.Boolean r1 = r1.getWeekendTimeLimit()
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0028
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r1 = r2.Z
            java.lang.Boolean r1 = r1.getWorkdayTimeLimit()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0046
        L_0x0028:
            java.lang.String r0 = "custom"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0044
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r3 = r2.Z
            java.lang.Byte r3 = r3.getEnableCustomDay()
            if (r3 == 0) goto L_0x0046
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r3 = r2.Z
            java.lang.Byte r3 = r3.getEnableCustomDay()
            byte r3 = r3.byteValue()
            if (r3 == 0) goto L_0x0046
        L_0x0044:
            r3 = 1
            goto L_0x0047
        L_0x0046:
            r3 = 0
        L_0x0047:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiSetLimitsActivity.E2(java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f36402x1 == null) {
            this.f36402x1 = new sb.c();
        }
        if (!this.f36402x1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiSetLimitsActivity", "lambda$initView$0", new Object[]{view}))) {
            C2((com.tplink.apps.feature.parentalcontrols.athome.bean.c) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f36402x1 == null) {
            this.f36402x1 = new sb.c();
        }
        if (!this.f36402x1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiSetLimitsActivity", "lambda$initView$1", new Object[]{view}))) {
            A2("daily");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.f36402x1 == null) {
            this.f36402x1 = new sb.c();
        }
        if (!this.f36402x1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiSetLimitsActivity", "lambda$initView$2", new Object[]{view}))) {
            A2("workday");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.f36402x1 == null) {
            this.f36402x1 = new sb.c();
        }
        if (!this.f36402x1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiSetLimitsActivity", "lambda$initView$3", new Object[]{view}))) {
            A2("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f36402x1 == null) {
            this.f36402x1 = new sb.c();
        }
        if (!this.f36402x1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiSetLimitsActivity", "lambda$initView$4", new Object[]{view}))) {
            K2();
        }
    }

    private void y2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        profileDpiAppLimitRule.setMode(this.Z.getMode());
        if ("daily".equals(this.Z.getMode())) {
            profileDpiAppLimitRule.setDailyTime(this.Z.getDailyTime());
        } else if ("workday".equals(this.Z.getMode())) {
            profileDpiAppLimitRule.setWorkdayTimeLimit(this.Z.getWorkdayTimeLimit());
            profileDpiAppLimitRule.setWorkdayTime(this.Z.getWorkdayTime());
            profileDpiAppLimitRule.setWeekendTimeLimit(this.Z.getWeekendTimeLimit());
            profileDpiAppLimitRule.setWeekendTime(this.Z.getWeekendTime());
        } else {
            profileDpiAppLimitRule.setEnableCustomDay(this.Z.getEnableCustomDay());
            profileDpiAppLimitRule.setCustomTime(this.Z.getCustomTime());
        }
    }

    private byte z2(boolean z10, int i10) {
        byte byteValue = this.Z.getEnableCustomDay() == null ? 0 : this.Z.getEnableCustomDay().byteValue();
        return (byte) (z10 ? (1 << (6 - i10)) | byteValue : (127 - (1 << (6 - i10))) & byteValue);
    }

    /* access modifiers changed from: protected */
    public void B2() {
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule(this.Z);
        List<String> categoryList = profileDpiAppLimitRule.getCategoryList();
        List<String> appList = profileDpiAppLimitRule.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        profileDpiAppLimitRule.setEnable(this.Z.getEnable());
        profileDpiAppLimitRule.setCategoryList(categoryList);
        profileDpiAppLimitRule.setAppList(appList);
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.Z.getEnable())) {
            profileDpiAppLimitRule.setEnable(bool);
            y2(profileDpiAppLimitRule);
        } else {
            profileDpiAppLimitRule.setEnable(Boolean.FALSE);
        }
        Intent intent = new Intent();
        intent.putExtra(f36398y1, new ProfileDpiAppLimitRule(profileDpiAppLimitRule));
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void K2() {
        Class cls;
        FragmentManager fragmentManager;
        AtHomeBaseModalSheet atHomeBaseModalSheet;
        if (((AtHomeProfileDetailViewModel) this.M).J0()) {
            atHomeBaseModalSheet = AtHomeWorkdaySplitEditFragment.X3(this.P);
            fragmentManager = B0();
            cls = AtHomeWorkdaySplitEditFragment.class;
        } else {
            atHomeBaseModalSheet = AtHomeWorkdayEditFragment.Z3(this.P);
            fragmentManager = B0();
            cls = AtHomeWorkdayEditFragment.class;
        }
        atHomeBaseModalSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009b, code lost:
        if (r4.f36399b1.getWorkdayTime().equals(r4.Z.getWorkdayTime()) == false) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b5, code lost:
        if (r4.f36399b1.getWeekendTimeLimit().equals(r4.Z.getWeekendTimeLimit()) == false) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00db, code lost:
        if (r4.f36399b1.getWeekendTime().equals(r4.Z.getWeekendTime()) == false) goto L_0x00dd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean O1() {
        /*
            r4 = this;
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            r1 = 1
            if (r0 == 0) goto L_0x0108
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            if (r2 != 0) goto L_0x000b
            goto L_0x0108
        L_0x000b:
            java.lang.String r0 = r0.getMode()
            if (r0 == 0) goto L_0x0024
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.String r0 = r0.getMode()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            java.lang.String r2 = r2.getMode()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0024
            return r1
        L_0x0024:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.Z
            java.lang.String r0 = r0.getMode()
            java.lang.String r2 = "daily"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x004d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Integer r0 = r0.getDailyTime()
            if (r0 == 0) goto L_0x004d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Integer r0 = r0.getDailyTime()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            java.lang.Integer r2 = r2.getDailyTime()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x004d
            return r1
        L_0x004d:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.Z
            java.lang.String r0 = r0.getMode()
            java.lang.String r2 = "workday"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00de
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Boolean r0 = r0.getWorkdayTimeLimit()
            if (r0 == 0) goto L_0x0075
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Boolean r0 = r0.getWorkdayTimeLimit()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            java.lang.Boolean r2 = r2.getWorkdayTimeLimit()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00dd
        L_0x0075:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Boolean r2 = r2.getWorkdayTimeLimit()
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x009d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Integer r2 = r2.getWorkdayTime()
            if (r2 == 0) goto L_0x009d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Integer r2 = r2.getWorkdayTime()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r3 = r4.Z
            java.lang.Integer r3 = r3.getWorkdayTime()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00dd
        L_0x009d:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Boolean r2 = r2.getWeekendTimeLimit()
            if (r2 == 0) goto L_0x00b7
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Boolean r2 = r2.getWeekendTimeLimit()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r3 = r4.Z
            java.lang.Boolean r3 = r3.getWeekendTimeLimit()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00dd
        L_0x00b7:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.f36399b1
            java.lang.Boolean r2 = r2.getWeekendTimeLimit()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00de
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Integer r0 = r0.getWeekendTime()
            if (r0 == 0) goto L_0x00de
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.lang.Integer r0 = r0.getWeekendTime()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            java.lang.Integer r2 = r2.getWeekendTime()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00de
        L_0x00dd:
            return r1
        L_0x00de:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.Z
            java.lang.String r0 = r0.getMode()
            java.lang.String r2 = "custom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0107
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.util.List r0 = r0.getCustomTime()
            if (r0 == 0) goto L_0x0107
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r4.f36399b1
            java.util.List r0 = r0.getCustomTime()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r4.Z
            java.util.List r2 = r2.getCustomTime()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0107
            goto L_0x0108
        L_0x0107:
            r1 = 0
        L_0x0108:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiSetLimitsActivity.O1():boolean");
    }

    /* access modifiers changed from: protected */
    public void i2() {
        this.P = getIntent().getStringExtra(AtHomeBaseActivity.S);
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) getIntent().getSerializableExtra(f36398y1));
        this.Z = profileDpiAppLimitRule;
        if (profileDpiAppLimitRule.getMode() == null) {
            this.Z.setMode("daily");
        }
        this.f36399b1 = new ProfileDpiAppLimitRule(this.Z);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        D2();
    }

    /* access modifiers changed from: protected */
    public void n2() {
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_done, menu);
        MenuItem findItem = menu.findItem(c.g.common_done);
        this.f36401v1 = findItem;
        findItem.setEnabled(E2(this.Z.getMode()));
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        B2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: x2 */
    public e t1(@Nullable Bundle bundle) {
        return e.c(getLayoutInflater());
    }
}
