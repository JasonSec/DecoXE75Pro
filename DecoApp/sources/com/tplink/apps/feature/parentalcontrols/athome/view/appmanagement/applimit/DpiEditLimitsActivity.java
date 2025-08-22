package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.t;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class DpiEditLimitsActivity extends e1<d, AtHomeProfileDetailViewModel> {

    /* renamed from: b2  reason: collision with root package name */
    protected static final String f36381b2 = "ProfileDpiAppLimitRule";
    private c V1;
    protected final List<CategoryAndAppBean> Z = new ArrayList();

    /* renamed from: b1  reason: collision with root package name */
    protected t f36382b1;

    /* renamed from: i1  reason: collision with root package name */
    protected MenuItem f36383i1 = null;

    /* renamed from: v1  reason: collision with root package name */
    protected ProfileDpiAppLimitRule f36384v1;

    /* renamed from: x1  reason: collision with root package name */
    protected ProfileDpiAppLimitRule f36385x1;

    /* renamed from: y1  reason: collision with root package name */
    protected final g<Intent> f36386y1 = F2();

    private void E2(boolean z10) {
        ((d) this.J).f47205h.getActionSwitch().setEnabled(z10);
        ((d) this.J).f47208k.setEnabled(z10);
        ((d) this.J).f47204g.setEnabled(z10);
        ((d) this.J).f47202e.setEnabled(z10);
    }

    private g<Intent> F2() {
        return registerForActivityResult(new b.n(), new r(this));
    }

    private String G2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (!"daily".equals(profileDpiAppLimitRule.getMode())) {
            return "workday".equals(profileDpiAppLimitRule.getMode()) ? getString(c.h.family_care_time_mode_workday) : getString(c.h.family_care_time_mode_custom);
        }
        int intValue = profileDpiAppLimitRule.getDailyTime() == null ? 0 : profileDpiAppLimitRule.getDailyTime().intValue();
        StringBuilder sb2 = new StringBuilder();
        int i10 = intValue / 60;
        sb2.append(i10);
        sb2.append(getString(c.k.parent_control_time_limit_dail_time_hour));
        String sb3 = sb2.toString();
        int i11 = intValue % 60;
        if (i11 != 0) {
            if (i10 == 0) {
                sb3 = i11 + getString(c.k.common_unit_minute_title);
            } else {
                sb3 = sb3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i11 + getString(c.k.common_unit_minute_title);
            }
        }
        return sb3 + ", " + getString(c.h.family_care_time_mode_daily);
    }

    private void J2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (profileDpiAppLimitRule != null && profileDpiAppLimitRule.getMode() != null) {
            String mode = profileDpiAppLimitRule.getMode();
            mode.hashCode();
            char c10 = 65535;
            switch (mode.hashCode()) {
                case -1349088399:
                    if (mode.equals("custom")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 95346201:
                    if (mode.equals("daily")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1525159659:
                    if (mode.equals("workday")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    profileDpiAppLimitRule.setDailyTime((Integer) null);
                    profileDpiAppLimitRule.setWorkdayTime((Integer) null);
                    profileDpiAppLimitRule.setWorkdayTimeLimit((Boolean) null);
                    profileDpiAppLimitRule.setWeekendTime((Integer) null);
                    profileDpiAppLimitRule.setWeekendTimeLimit((Boolean) null);
                    return;
                case 1:
                    profileDpiAppLimitRule.setWorkdayTime((Integer) null);
                    profileDpiAppLimitRule.setWorkdayTimeLimit((Boolean) null);
                    profileDpiAppLimitRule.setWeekendTime((Integer) null);
                    profileDpiAppLimitRule.setWeekendTimeLimit((Boolean) null);
                    break;
                case 2:
                    profileDpiAppLimitRule.setDailyTime((Integer) null);
                    break;
                default:
                    return;
            }
            profileDpiAppLimitRule.setEnableCustomDay((Byte) null);
            profileDpiAppLimitRule.setCustomTime((List<Integer>) null);
        }
    }

    private void K2(Intent intent) {
        String str;
        ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) intent.getSerializableExtra(f36381b2);
        if (profileDpiAppLimitRule != null) {
            str = profileDpiAppLimitRule.getMode();
            this.f36384v1.setMode(str);
        } else {
            str = null;
        }
        if ("daily".equals(str)) {
            this.f36384v1.setDailyTime(profileDpiAppLimitRule.getDailyTime());
        } else if ("workday".equals(str)) {
            this.f36384v1.setWorkdayTimeLimit(profileDpiAppLimitRule.getWorkdayTimeLimit());
            this.f36384v1.setWorkdayTime(profileDpiAppLimitRule.getWorkdayTime());
            this.f36384v1.setWeekendTimeLimit(profileDpiAppLimitRule.getWeekendTimeLimit());
            this.f36384v1.setWeekendTime(profileDpiAppLimitRule.getWeekendTime());
        } else if (profileDpiAppLimitRule != null) {
            this.f36384v1.setEnableCustomDay(profileDpiAppLimitRule.getEnableCustomDay());
            this.f36384v1.setCustomTime(profileDpiAppLimitRule.getCustomTime());
        }
        D2();
        ((d) this.J).f47208k.setContentText(G2(this.f36384v1));
    }

    private void N2() {
        M2();
        ((d) this.J).f47209l.f22378b.setTitle(c.h.parent_control_edit_limits);
        ((d) this.J).f47205h.setActionChecked(this.f36384v1.isEnable());
        ((d) this.J).f47205h.setActionCheckedChangeListener(new s(this));
        ((d) this.J).f47208k.setContentText(G2(this.f36384v1));
        ((d) this.J).f47208k.setOnClickListener(new t(this));
        ((d) this.J).f47201d.setAdapter(this.f36382b1);
        ((d) this.J).f47204g.setOnClickListener(new u(this));
        ((d) this.J).f47202e.setOnClickListener(new v(this));
    }

    private boolean O2() {
        if (Objects.equals(this.f36384v1.getEnable(), this.f36385x1.getEnable()) && !P2() && this.f36384v1.getMode() != null && this.f36385x1.getMode() != null && Objects.equals(this.f36384v1.getMode(), this.f36385x1.getMode())) {
            return "daily".equals(this.f36385x1.getMode()) ? !Objects.equals(this.f36384v1.getDailyTime(), this.f36385x1.getDailyTime()) : "workday".equals(this.f36385x1.getMode()) ? !Objects.equals(this.f36384v1.getWorkdayTime(), this.f36385x1.getWorkdayTime()) || !Objects.equals(this.f36384v1.getWeekendTime(), this.f36385x1.getWeekendTime()) || !Objects.equals(this.f36384v1.getWorkdayTimeLimit(), this.f36385x1.getWorkdayTimeLimit()) || !Objects.equals(this.f36384v1.getWeekendTimeLimit(), this.f36385x1.getWeekendTimeLimit()) : !Objects.equals(this.f36384v1.getEnableCustomDay(), this.f36385x1.getEnableCustomDay()) || !Objects.equals(this.f36384v1.getCustomTime(), this.f36385x1.getCustomTime());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            K2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (!(this.f36384v1.getCategoryList() == null || profileDpiAppLimitRule.getCategoryList() == null)) {
            this.f36384v1.getCategoryList().clear();
            this.f36384v1.getCategoryList().addAll(profileDpiAppLimitRule.getCategoryList());
        }
        if (!(this.f36384v1.getAppList() == null || profileDpiAppLimitRule.getAppList() == null)) {
            this.f36384v1.getAppList().clear();
            this.f36384v1.getAppList().addAll(profileDpiAppLimitRule.getAppList());
        }
        c3();
        D2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f36384v1.setEnable(Boolean.valueOf(z10));
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiEditLimitsActivity", "lambda$initView$2", new Object[]{view}))) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiEditLimitsActivity", "lambda$initView$3", new Object[]{view}))) {
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        ProfileDpiAppLimitRule profileDpiAppLimitRule;
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiEditLimitsActivity", "lambda$initView$4", new Object[]{view})) && (profileDpiAppLimitRule = this.f36384v1) != null) {
            b3(profileDpiAppLimitRule);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(Map map) {
        c3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(Boolean bool) {
        MenuItem menuItem = this.f36383i1;
        if (menuItem != null) {
            menuItem.setActionView((View) null);
        }
        E2(true);
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            MenuItem menuItem2 = this.f36383i1;
            if (menuItem2 != null) {
                menuItem2.setEnabled(true);
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, new Object[]{getString(c.h.parent_control_app_limits)}), ((d) this.J).getRoot());
            return;
        }
        MenuItem menuItem3 = this.f36383i1;
        if (menuItem3 != null) {
            menuItem3.setEnabled(false);
        }
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(ProfileDpiAppLimitRule profileDpiAppLimitRule, DialogInterface dialogInterface, int i10) {
        a3(profileDpiAppLimitRule);
    }

    private void b3(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.h.kid_shield_delete_limit).B(c.k.common_delete, new q(this, profileDpiAppLimitRule)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void D2() {
        MenuItem menuItem = this.f36383i1;
        if (menuItem != null) {
            menuItem.setEnabled(O2());
        }
    }

    /* access modifiers changed from: protected */
    public void H2() {
        DpiLimitsSelectCategoryFragment i42 = DpiLimitsSelectCategoryFragment.i4(this.f36384v1, this.P);
        i42.show(B0(), DpiLimitsSelectCategoryFragment.class.getName());
        i42.k4(new m(this));
    }

    /* access modifiers changed from: protected */
    public void I2() {
        Intent intent = new Intent(this, DpiSetLimitsActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.P);
        intent.putExtra(f36381b2, this.f36384v1);
        this.f36386y1.b(intent);
    }

    /* access modifiers changed from: protected */
    public void L2() {
        J2(this.f36384v1);
        ((AtHomeProfileDetailViewModel) this.M).E3(this.P, Collections.singletonList(this.f36384v1), true);
    }

    /* access modifiers changed from: protected */
    public void M2() {
        this.f36382b1 = new t(this.f36384v1);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.f36383i1;
        if (menuItem == null || menuItem.getActionView() == null) {
            return O2();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean P2() {
        List<String> categoryList = this.f36385x1.getCategoryList();
        if ((this.f36384v1.getCategoryList() != null ? this.f36384v1.getCategoryList().size() : 0) != (categoryList != null ? categoryList.size() : 0) || (categoryList != null && !new HashSet(categoryList).containsAll(this.f36384v1.getCategoryList()))) {
            return true;
        }
        List<String> appList = this.f36385x1.getAppList();
        return (this.f36384v1.getAppList() != null ? this.f36384v1.getAppList().size() : 0) != (appList != null ? appList.size() : 0) || (appList != null && !new HashSet(appList).containsAll(this.f36384v1.getAppList()));
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        new x2.b(this, c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new n(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void a3(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ((AtHomeProfileDetailViewModel) this.M).L3(this.P, Collections.singletonList(profileDpiAppLimitRule.getIdInt()));
        com.tplink.design.dialog.b.l(this);
    }

    /* access modifiers changed from: protected */
    public void c3() {
        this.Z.clear();
        Iterator it2 = new ArrayList(((AtHomeProfileDetailViewModel) this.M).r2().values()).iterator();
        while (it2.hasNext()) {
            CategoryAndAppBean categoryAndAppBean = (CategoryAndAppBean) it2.next();
            if (categoryAndAppBean.isCategorySelect(this.f36384v1)) {
                this.Z.add(categoryAndAppBean);
            }
        }
        Collections.sort(this.Z);
        this.f36382b1.l(this.Z, this.f36384v1);
        D2();
    }

    /* access modifiers changed from: protected */
    public void i2() {
        this.P = getIntent().getStringExtra(AtHomeBaseActivity.S);
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) getIntent().getSerializableExtra(f36381b2));
        this.f36384v1 = profileDpiAppLimitRule;
        this.f36385x1 = new ProfileDpiAppLimitRule(profileDpiAppLimitRule);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        ((d) this.J).f47209l.f22378b.setTitle(c.h.parent_control_edit_limits);
        N2();
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((AtHomeProfileDetailViewModel) this.M).p2().j(this, new o(this));
        ((AtHomeProfileDetailViewModel) this.M).a0().j(this, new p(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        this.f36383i1 = menu.findItem(c.g.common_save);
        D2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (!((AtHomeProfileDetailViewModel) this.M).m()) {
            k2(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_TIME_LIMITS);
            return true;
        }
        menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        E2(false);
        L2();
        return true;
    }
}
