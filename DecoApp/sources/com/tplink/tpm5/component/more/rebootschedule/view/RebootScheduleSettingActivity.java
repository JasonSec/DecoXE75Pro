package com.tplink.tpm5.component.more.rebootschedule.view;

import ai.i;
import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.rebootschedule.repository.bo.RebootScheduleBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.r5;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class RebootScheduleSettingActivity extends BaseActivity {
    private MenuItem Q;
    private int S;
    private int W;
    private boolean X = true;
    private int Y = 0;
    private int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    private i f64413b1;

    /* renamed from: i1  reason: collision with root package name */
    private r5 f64414i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f64415v1;

    private void A2() {
        l2(R.string.reboot_schedule);
        this.f64414i1.f84934c.getActionSwitch().setOnUserCheckedChangeListener(new q(this));
        this.f64414i1.f84933b.setOnClickListener(new s(this, registerForActivityResult(new b.n(), new r(this))));
        this.f64414i1.f84939h.setOnClickListener(new t(this));
        this.f64414i1.f84940i.set24Hour(B2());
        this.f64414i1.f84940i.setOnTimeSelectedListener(new u(this));
        g.g(this.f64414i1.f84939h).r(new v(this)).h(new w(this));
    }

    private boolean B2() {
        return DateFormat.is24HourFormat(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            int i10 = 8;
            this.f64414i1.f84936e.setVisibility(z10 ? 8 : 0);
            this.f64414i1.f84937f.setVisibility(z10 ? 0 : 8);
            TextView textView = this.f64414i1.f84938g;
            if (z10) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            this.X = activityResult.b().getBooleanExtra(RebootDateSettingActivity.Y, true);
            int intExtra = activityResult.b().getIntExtra(RebootDateSettingActivity.Z, 0);
            this.Y = intExtra;
            if (this.X) {
                this.f64414i1.f84933b.setContentText((int) R.string.family_care_time_mode_daily);
            } else {
                this.f64414i1.f84933b.setContentText(getString(R.string.common_every_week_day, new Object[]{uj.b.i(this, intExtra)}));
            }
            M2();
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(androidx.activity.result.g gVar, View view) {
        if (this.f64415v1 == null) {
            this.f64415v1 = new c();
        }
        if (!this.f64415v1.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootScheduleSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            Intent intent = new Intent(this, RebootDateSettingActivity.class);
            intent.putExtra(RebootDateSettingActivity.Y, this.X);
            intent.putExtra(RebootDateSettingActivity.Z, this.Y);
            gVar.b(intent);
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f64415v1 == null) {
            this.f64415v1 = new c();
        }
        if (!this.f64415v1.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootScheduleSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.f64414i1.f84940i.getVisibility() == 0) {
                this.f64414i1.f84940i.setVisibility(8);
            } else {
                this.f64414i1.f84940i.setVisibility(0);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int i13;
        if (z10) {
            i13 = this.f64414i1.f84940i.getSelectedHour();
        } else {
            int selectedHour = this.f64414i1.f84940i.getSelectedHour();
            i13 = z11 ? selectedHour % 12 : ((selectedHour + 12) % 12) + 12;
        }
        this.S = i13;
        int selectedMinute = this.f64414i1.f84940i.getSelectedMinute();
        this.W = selectedMinute;
        this.Z = (this.S * 60) + selectedMinute;
        M2();
        w2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H2() {
        String[] strArr = new String[3];
        strArr[0] = this.f64414i1.f84939h.getTitle().getText().toString();
        strArr[1] = this.f64414i1.f84939h.getContent().getText().toString();
        strArr[2] = getString(this.f64414i1.f84940i.getVisibility() == 0 ? R.string.client_list_title_expanded_value : R.string.client_list_title_collapse_value);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        return getString(this.f64414i1.f84940i.getVisibility() == 0 ? R.string.more_system_auto_upgrade_schedule_expanded_hint : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    private void J2() {
        this.f64413b1.g().j(this, new x(this));
        this.f64413b1.h().j(this, new y(this));
    }

    /* access modifiers changed from: private */
    public void K2(Boolean bool) {
        if (bool == null) {
            ExtensionsKt.a0(this.Q, true);
            return;
        }
        ExtensionsKt.a0(this.Q, false);
        if (bool.booleanValue()) {
            MenuItem menuItem = this.Q;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
            finish();
            return;
        }
        nk.b.D(getString(R.string.common_save_failed), this.f64414i1.getRoot());
    }

    /* access modifiers changed from: private */
    public void L2(RebootScheduleBean rebootScheduleBean) {
        if (rebootScheduleBean != null) {
            this.f64414i1.f84934c.getActionSwitch().setChecked(rebootScheduleBean.isEnable());
            int i10 = 8;
            this.f64414i1.f84936e.setVisibility(rebootScheduleBean.isEnable() ? 8 : 0);
            this.f64414i1.f84937f.setVisibility(rebootScheduleBean.isEnable() ? 0 : 8);
            TextView textView = this.f64414i1.f84938g;
            if (rebootScheduleBean.isEnable()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            if (rebootScheduleBean.getSetting() != null) {
                this.X = "every_day".equals(rebootScheduleBean.getSetting().getMode());
                this.Y = rebootScheduleBean.getSetting().getDay() == null ? 0 : rebootScheduleBean.getSetting().getDay().intValue();
                int time = rebootScheduleBean.getSetting().getTime();
                this.S = time / 60;
                this.W = time % 60;
                this.Z = time;
                if (B2()) {
                    this.f64414i1.f84940i.setTimeFor24(this.S, this.W, 0);
                } else {
                    int i11 = this.S;
                    if (i11 < 12) {
                        this.f64414i1.f84940i.setTimeFor12(i11, this.W, 0, true);
                    } else {
                        this.f64414i1.f84940i.setTimeFor12(i11 - 12, this.W, 0, false);
                    }
                }
            }
        }
        z2();
    }

    private void M2() {
        TextView textView;
        String string;
        Calendar instance = Calendar.getInstance();
        instance.set(11, this.S);
        instance.set(12, this.W);
        instance.set(13, 0);
        String format = (B2() ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), Locale.getDefault()) : new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault())).format(instance.getTime());
        this.f64414i1.f84939h.setContentText(format);
        Calendar j10 = this.f64413b1.j();
        int i10 = (j10.get(7) + 5) % 7;
        if (!this.X) {
            int i11 = this.Y;
            if (i11 == i10) {
                if ((j10.get(11) * 60) + j10.get(12) > this.Z) {
                    textView = this.f64414i1.f84938g;
                    string = getString(R.string.reboot_schedule_time_with_next_illusion, new Object[]{uj.b.i(this, this.Y), format});
                } else {
                    textView = this.f64414i1.f84938g;
                    string = getString(R.string.reboot_schedule_time_illusion, new Object[]{getString(R.string.common_today).toLowerCase(), format});
                }
            } else if (i11 - i10 == 1) {
                textView = this.f64414i1.f84938g;
                string = getString(R.string.reboot_schedule_time_illusion, new Object[]{getString(R.string.common_tomorrow), format});
            } else {
                textView = this.f64414i1.f84938g;
                Object[] objArr = new Object[2];
                String i12 = uj.b.i(this, i11);
                if (i11 > i10) {
                    objArr[0] = i12;
                    objArr[1] = format;
                    string = getString(R.string.reboot_schedule_time_illusion, objArr);
                } else {
                    objArr[0] = i12;
                    objArr[1] = format;
                    string = getString(R.string.reboot_schedule_time_with_next_illusion, objArr);
                }
            }
        } else if ((j10.get(11) * 60) + j10.get(12) > this.Z) {
            textView = this.f64414i1.f84938g;
            string = getString(R.string.reboot_schedule_time_illusion, new Object[]{getString(R.string.common_tomorrow), format});
        } else {
            textView = this.f64414i1.f84938g;
            string = getString(R.string.reboot_schedule_time_illusion, new Object[]{getString(R.string.common_today).toLowerCase(), format});
        }
        textView.setText(string);
    }

    private void w2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(this.f64413b1.l(this.f64414i1.f84934c.I(), this.X, this.Y, this.Z));
        }
    }

    private void x2() {
        this.f64413b1.i();
    }

    private RebootScheduleBean y2() {
        RebootScheduleBean rebootScheduleBean = new RebootScheduleBean();
        rebootScheduleBean.setEnable(this.f64414i1.f84934c.getActionSwitch().isChecked());
        RebootScheduleBean.ScheduleSetting scheduleSetting = new RebootScheduleBean.ScheduleSetting();
        scheduleSetting.setMode(this.X ? "every_day" : "every_week");
        scheduleSetting.setDay(Integer.valueOf(this.Y));
        scheduleSetting.setTime(this.Z);
        rebootScheduleBean.setSetting(scheduleSetting);
        return rebootScheduleBean;
    }

    private void z2() {
        if (this.X) {
            this.f64414i1.f84933b.setContentText((int) R.string.family_care_time_mode_daily);
        } else {
            this.f64414i1.f84933b.setContentText(getString(R.string.common_every_week_day, new Object[]{uj.b.i(this, this.Y)}));
        }
        M2();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.Q;
        return menuItem != null && menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f64413b1 = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(i.class);
        J2();
        x2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem item = menu.getItem(0);
        this.Q = item;
        item.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.f64413b1.q(y2());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@androidx.annotation.Nullable Bundle bundle) {
        r5 c10 = r5.c(getLayoutInflater());
        this.f64414i1 = c10;
        setContentView((View) c10.getRoot());
        A2();
    }
}
