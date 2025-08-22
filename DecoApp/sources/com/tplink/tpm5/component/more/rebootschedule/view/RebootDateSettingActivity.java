package com.tplink.tpm5.component.more.rebootschedule.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.p5;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class RebootDateSettingActivity extends BaseActivity {
    public static final String Y = "isEveryDay";
    public static final String Z = "repeatDay";
    private boolean Q;
    private int S;
    private p5 W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            I2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            this.S = 6;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            this.S = 0;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            this.S = 1;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            this.S = 2;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            this.S = 3;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            this.S = 4;
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$8", new Object[]{view}))) {
            this.S = 5;
            K2();
        }
    }

    private void I2(boolean z10) {
        this.W.f84355c.getActionRadio().setChecked(z10);
        this.W.f84356d.getActionRadio().setChecked(!z10);
        int i10 = 8;
        this.W.f84359g.setVisibility(z10 ? 8 : 0);
        TPConstraintCardView tPConstraintCardView = this.W.f84365m;
        if (!z10) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        this.Q = z10;
    }

    private void J2() {
        Intent intent = new Intent();
        intent.putExtra(Y, this.Q);
        intent.putExtra(Z, this.S);
        setResult(-1, intent);
        finish();
    }

    private void K2() {
        boolean z10 = true;
        this.W.f84361i.getActionRadio().setChecked(this.W.f84361i.getTitle().getText() == x2());
        this.W.f84358f.getActionRadio().setChecked(this.W.f84358f.getTitle().getText() == x2());
        this.W.f84363k.getActionRadio().setChecked(this.W.f84363k.getTitle().getText() == x2());
        this.W.f84364l.getActionRadio().setChecked(this.W.f84364l.getTitle().getText() == x2());
        this.W.f84362j.getActionRadio().setChecked(this.W.f84362j.getTitle().getText() == x2());
        this.W.f84357e.getActionRadio().setChecked(this.W.f84357e.getTitle().getText() == x2());
        TPRadioButton actionRadio = this.W.f84360h.getActionRadio();
        if (this.W.f84360h.getTitle().getText() != x2()) {
            z10 = false;
        }
        actionRadio.setChecked(z10);
    }

    private void w2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.Q = extras.getBoolean(Y, true);
            this.S = extras.getInt(Z, 0);
        }
    }

    private String x2() {
        int i10 = this.S;
        return getString(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? R.string.parent_control_time_control_sunday : R.string.parent_control_time_control_saturday : R.string.parent_control_time_control_friday : R.string.parent_control_time_control_thursday : R.string.parent_control_time_control_wednesday : R.string.parent_control_time_control_tuesday : R.string.parent_control_time_control_monday);
    }

    private void y2() {
        l2(R.string.m6_automation_add_new_task_repeat);
        I2(this.Q);
        K2();
        this.W.f84355c.getActionRadio().setClickable(false);
        this.W.f84356d.getActionRadio().setClickable(false);
        this.W.f84355c.setOnClickListener(new a(this));
        this.W.f84356d.setOnClickListener(new b(this));
        this.W.f84361i.getActionRadio().setClickable(false);
        this.W.f84358f.getActionRadio().setClickable(false);
        this.W.f84363k.getActionRadio().setClickable(false);
        this.W.f84364l.getActionRadio().setClickable(false);
        this.W.f84362j.getActionRadio().setClickable(false);
        this.W.f84357e.getActionRadio().setClickable(false);
        this.W.f84360h.getActionRadio().setClickable(false);
        this.W.f84361i.setOnClickListener(new c(this));
        this.W.f84358f.setOnClickListener(new d(this));
        this.W.f84363k.setOnClickListener(new e(this));
        this.W.f84364l.setOnClickListener(new f(this));
        this.W.f84362j.setOnClickListener(new g(this));
        this.W.f84357e.setOnClickListener(new h(this));
        this.W.f84360h.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDateSettingActivity", "lambda$initView$0", new Object[]{view}))) {
            I2(true);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        J2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        J2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        p5 c10 = p5.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        w2();
        y2();
    }
}
