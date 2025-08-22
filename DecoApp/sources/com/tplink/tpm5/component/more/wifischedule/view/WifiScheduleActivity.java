package com.tplink.tpm5.component.more.wifischedule.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.p7;
import hj.c;
import jk.a;
import nk.b;
import sb.d;

public class WifiScheduleActivity extends BaseActivity {

    /* renamed from: y1  reason: collision with root package name */
    public static final String f70893y1 = "is_wifi_schedule_turned_off";
    private int Q = 0;
    private int S = 420;
    private p7 W;
    private c X;
    private MenuItem Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f70894b1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f70895i1 = false;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f70896v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private sb.c f70897x1;

    private void A2() {
        if (this.W.f84391r.getVisibility() == 0) {
            this.W.f84391r.setVisibility(8);
        }
        if (this.W.f84390q.getVisibility() == 0) {
            this.W.f84390q.setVisibility(8);
        }
        P2();
    }

    private void B2() {
        l2(R.string.eco_mode_wifi_schedule);
        if (this.f70895i1) {
            T2();
        } else {
            this.W.f84375b.setVisibility(0);
            this.W.f84376c.setVisibility(8);
            this.W.f84378e.setVisibility(8);
            this.W.f84385l.setVisibility(8);
        }
        this.W.f84388o.setOnClickListener(new d(this));
        this.W.f84377d.getActionSwitch().setOnUserCheckedChangeListener(new e(this));
        this.W.f84389p.setOnClickListener(new f(this));
        this.W.f84384k.setOnClickListener(new g(this));
        this.W.f84391r.setOnTimeSelectedListener(new h(this));
        this.W.f84390q.setOnTimeSelectedListener(new i(this));
        this.W.f84382i.getActionSwitch().setOnUserCheckedChangeListener(new j(this));
    }

    private boolean C2() {
        return this.X.i(this.W.f84377d.getActionSwitch().isChecked(), this.Q, this.S, this.W.f84382i.getActionSwitch().isChecked());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f70897x1 == null) {
            this.f70897x1 = new sb.c();
        }
        if (!this.f70897x1.b(d.b("com/tplink/tpm5/component/more/wifischedule/view/WifiScheduleActivity", "lambda$initView$0", new Object[]{view}))) {
            T2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 8;
        this.W.f84378e.setVisibility(z10 ? 8 : 0);
        Group group = this.W.f84385l;
        if (z10) {
            i10 = 0;
        }
        group.setVisibility(i10);
        if (z11) {
            this.f70896v1 = true;
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setEnabled(C2());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f70897x1 == null) {
            this.f70897x1 = new sb.c();
        }
        if (!this.f70897x1.b(d.b("com/tplink/tpm5/component/more/wifischedule/view/WifiScheduleActivity", "lambda$initView$2", new Object[]{view}))) {
            z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f70897x1 == null) {
            this.f70897x1 = new sb.c();
        }
        if (!this.f70897x1.b(d.b("com/tplink/tpm5/component/more/wifischedule/view/WifiScheduleActivity", "lambda$initView$3", new Object[]{view}))) {
            y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(boolean z10, int i10, int i11, int i12, boolean z11) {
        this.f70896v1 = true;
        if (z10) {
            this.Q = (this.W.f84391r.getSelectedHour() * 60) + this.W.f84391r.getSelectedMinute();
        } else {
            this.Q = (((z11 ? 0 : 12) + (this.W.f84391r.getSelectedHour() % 12)) * 60) + this.W.f84391r.getSelectedMinute();
        }
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(C2());
        }
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(boolean z10, int i10, int i11, int i12, boolean z11) {
        this.f70896v1 = true;
        if (z10) {
            this.S = (this.W.f84390q.getSelectedHour() * 60) + this.W.f84390q.getSelectedMinute();
        } else {
            this.S = (((z11 ? 0 : 12) + (this.W.f84390q.getSelectedHour() % 12)) * 60) + this.W.f84390q.getSelectedMinute();
        }
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(C2());
        }
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f70896v1 = true;
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setEnabled(C2());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        this.X.n(this.W.f84377d.getActionSwitch().isChecked(), this.Q, this.S, this.W.f84382i.getActionSwitch().isChecked());
        N2(false);
        ExtensionsKt.a0(this.Y, true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(DialogInterface dialogInterface, int i10) {
        this.X.n(this.W.f84377d.getActionSwitch().isChecked(), this.Q, this.S, this.W.f84382i.getActionSwitch().isChecked());
        N2(false);
        ExtensionsKt.a0(this.Y, true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Boolean bool) {
        if (bool != null) {
            N2(true);
            ExtensionsKt.a0(this.Y, false);
            if (!bool.booleanValue()) {
                b.D(getString(R.string.common_failed), this.W.getRoot());
                MenuItem menuItem = this.Y;
                if (menuItem != null) {
                    menuItem.setEnabled(true);
                    return;
                }
                return;
            }
            this.f70896v1 = false;
            Intent intent = new Intent();
            intent.putExtra(f70893y1, true ^ this.W.f84377d.getActionSwitch().isChecked());
            setResult(-1, intent);
            finish();
        }
    }

    private void N2(boolean z10) {
        this.W.f84388o.setEnabled(z10);
        this.W.f84377d.setEnabled(z10);
        this.W.f84389p.setEnabled(z10);
        this.W.f84384k.setEnabled(z10);
        this.W.f84391r.getTPWheelHourView().setEnabled(z10);
        this.W.f84391r.getTPWheelMinuteView().setEnabled(z10);
        this.W.f84391r.getTPWheelAmPmView().setEnabled(z10);
        this.W.f84390q.getTPWheelHourView().setEnabled(z10);
        this.W.f84390q.getTPWheelMinuteView().setEnabled(z10);
        this.W.f84390q.getTPWheelAmPmView().setEnabled(z10);
        this.W.f84382i.setEnabled(z10);
    }

    private void O2() {
        S2();
        int i10 = this.Q;
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (this.Z) {
            this.W.f84391r.setTimeFor24(i11, i12, 0);
        } else {
            TPTimePickerView tPTimePickerView = this.W.f84391r;
            if (i11 < 12) {
                tPTimePickerView.setTimeFor12(i11, i12, 0, true);
            } else {
                if (i11 != 12) {
                    i11 -= 12;
                }
                tPTimePickerView.setTimeFor12(i11, i12, 0, false);
            }
        }
        int i13 = this.S;
        int i14 = i13 / 60;
        int i15 = i13 % 60;
        if (this.Z) {
            this.W.f84390q.setTimeFor24(i14, i15, 0);
            return;
        }
        TPTimePickerView tPTimePickerView2 = this.W.f84390q;
        if (i14 < 12) {
            tPTimePickerView2.setTimeFor12(i14, i15, 0, true);
            return;
        }
        if (i14 != 12) {
            i14 -= 12;
        }
        tPTimePickerView2.setTimeFor12(i14, i15, 0, false);
    }

    private void P2() {
        DialogInterface.OnClickListener onClickListener;
        x2.b bVar;
        x2.b bVar2 = new x2.b(this);
        if (this.f70894b1 && !this.W.f84382i.getActionSwitch().isChecked()) {
            bVar = bVar2.m(R.string.wifi_schedule_turn_on_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null);
            onClickListener = new a(this);
        } else if (this.X.k()) {
            bVar = bVar2.J(R.string.wifi_schedule_change_title).m(R.string.wifi_schedule_change_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null);
            onClickListener = new c(this);
        } else {
            this.X.n(this.W.f84377d.getActionSwitch().isChecked(), this.Q, this.S, this.W.f84382i.getActionSwitch().isChecked());
            N2(false);
            ExtensionsKt.a0(this.Y, true);
            return;
        }
        bVar.B(R.string.common_confirm, onClickListener).O();
    }

    private void Q2() {
        this.X.e().j(this, new k(this));
        this.X.f().j(this, new b(this));
    }

    /* access modifiers changed from: private */
    public void R2(k<WifiScheduleBean> kVar) {
        if (!this.f70896v1) {
            if (kVar == null || kVar.c() == null) {
                O2();
                return;
            }
            WifiScheduleBean c10 = kVar.c();
            this.f70895i1 = c10.isSetWifiSchedule();
            if (c10.getTimeBegin() != null && c10.getTimeBegin().intValue() > 0) {
                this.Q = c10.getTimeBegin().intValue();
            }
            if (c10.getTimeEnd() != null && c10.getTimeEnd().intValue() > 0) {
                this.S = c10.getTimeEnd().intValue();
            }
            if (c10.isEnableBand24() != null) {
                this.f70894b1 = c10.isEnableBand24().booleanValue();
            }
            this.W.f84377d.getActionSwitch().setChecked(c10.isEnable());
            if (this.f70895i1 || c10.isEnable()) {
                T2();
                this.W.f84382i.getActionSwitch().setChecked(this.f70894b1);
            } else {
                this.W.f84375b.setVisibility(0);
                this.W.f84376c.setVisibility(8);
                this.W.f84378e.setVisibility(8);
                this.W.f84385l.setVisibility(8);
            }
            O2();
        }
    }

    private void S2() {
        String str;
        String str2;
        if (this.Z) {
            str2 = a.x(this.Q);
            str = a.x(this.S);
        } else {
            str2 = a.B(this.Q);
            str = a.B(this.S);
        }
        if (this.Q >= this.S) {
            str = String.format("%s (%s)", new Object[]{str, getString(R.string.led_next_day)});
        }
        this.W.f84389p.setContentText(str2);
        this.W.f84384k.setContentText(str);
        this.W.f84392s.setText(getString(R.string.wifi_schedule_tip, new Object[]{str2, str}));
    }

    private void T2() {
        int i10 = 8;
        this.W.f84375b.setVisibility(8);
        this.W.f84376c.setVisibility(0);
        if (!this.f70895i1) {
            this.f70895i1 = true;
            if (!this.W.f84377d.getActionSwitch().isChecked()) {
                this.W.f84377d.getActionSwitch().setChecked(true);
                this.W.f84382i.getActionSwitch().setChecked(this.X.h());
            }
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setEnabled(C2());
            }
        }
        p7 p7Var = this.W;
        p7Var.f84378e.setVisibility(p7Var.f84377d.getActionSwitch().isChecked() ? 8 : 0);
        p7 p7Var2 = this.W;
        Group group = p7Var2.f84385l;
        if (p7Var2.f84377d.getActionSwitch().isChecked()) {
            i10 = 0;
        }
        group.setVisibility(i10);
        MenuItem menuItem2 = this.Y;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
        }
    }

    private void y2() {
        TPTimePickerView tPTimePickerView;
        int i10 = 8;
        if (this.W.f84390q.getVisibility() == 0) {
            tPTimePickerView = this.W.f84390q;
        } else {
            this.W.f84391r.setVisibility(8);
            tPTimePickerView = this.W.f84390q;
            i10 = 0;
        }
        tPTimePickerView.setVisibility(i10);
    }

    private void z2() {
        TPTimePickerView tPTimePickerView;
        int i10 = 8;
        if (this.W.f84391r.getVisibility() == 0) {
            tPTimePickerView = this.W.f84391r;
        } else {
            this.W.f84390q.setVisibility(8);
            tPTimePickerView = this.W.f84391r;
            i10 = 0;
        }
        tPTimePickerView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (!this.f70895i1) {
            return false;
        }
        return C2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        this.Z = PlatformUtils.h(this);
        B2();
        Q2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Y = findItem;
        findItem.setEnabled(false);
        this.Y.setVisible(this.f70895i1);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        A2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p7 c10 = p7.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}
