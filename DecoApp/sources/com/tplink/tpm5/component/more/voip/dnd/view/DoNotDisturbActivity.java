package com.tplink.tpm5.component.more.voip.dnd.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DndBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.talkback.b;
import gk.a7;
import jk.a;
import org.jetbrains.annotations.Nullable;
import sb.c;
import vi.d;

public class DoNotDisturbActivity extends BaseActivity implements CompoundButton.OnCheckedChangeListener {
    private static final String E3 = "timePickerDialog";
    private static final int O2 = 6;
    private static final int V2 = 1290;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f68709b2 = 0;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f68710i2 = 1;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f68711v2 = 2;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f68712w2 = 3;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f68713w3 = 470;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f68714x2 = 4;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f68715y2 = 5;
    private boolean Q = false;
    private int S = V2;
    private c V1;
    private int W = f68713w3;
    private int X = V2;
    private int Y = f68713w3;
    private byte Z = 62;

    /* renamed from: b1  reason: collision with root package name */
    private byte f68716b1 = 65;

    /* renamed from: i1  reason: collision with root package name */
    private d f68717i1;

    /* renamed from: v1  reason: collision with root package name */
    private a7 f68718v1;

    /* renamed from: x1  reason: collision with root package name */
    private MenuItem f68719x1;

    /* renamed from: y1  reason: collision with root package name */
    private MaterialTimePicker f68720y1;

    private void F2() {
        MenuItem menuItem = this.f68719x1;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private String G2(int i10) {
        return a.y(this, i10);
    }

    private String H2(int i10) {
        return a.u(this, i10);
    }

    private void I2(CompoundButton compoundButton, boolean z10) {
        if (compoundButton.isPressed()) {
            l3(z10, ((Integer) compoundButton.getTag()).intValue());
        }
    }

    private void J2() {
        d3(this.f68718v1.f80448h.f83536f, 0);
        d3(this.f68718v1.f80448h.f83534d, 1);
        d3(this.f68718v1.f80448h.f83538h, 2);
        d3(this.f68718v1.f80448h.f83539i, 3);
        d3(this.f68718v1.f80448h.f83537g, 4);
        d3(this.f68718v1.f80448h.f83533c, 5);
        d3(this.f68718v1.f80448h.f83535e, 6);
        g.g(this.f68718v1.f80448h.f83540j).r(new h(this));
        g.g(this.f68718v1.f80448h.f83541k).r(new i(this));
        a7 a7Var = this.f68718v1;
        g3(a7Var.f80454n, a7Var.f80458r);
        a7 a7Var2 = this.f68718v1;
        g3(a7Var2.f80453m, a7Var2.f80457q);
        a7 a7Var3 = this.f68718v1;
        g3(a7Var3.f80461u, a7Var3.f80465y);
        a7 a7Var4 = this.f68718v1;
        g3(a7Var4.f80460t, a7Var4.f80464x);
    }

    private void K2() {
        L2();
        l2(R.string.voip_do_not_disturb);
        if (this.f68717i1.j()) {
            this.f68718v1.f80449i.getRoot().setVisibility(0);
        }
        this.f68718v1.f80450j.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        this.f68718v1.f80442b.getActionSwitch().setOnUserCheckedChangeListener(new k(this));
        this.f68718v1.f80445e.getActionSwitch().setOnUserCheckedChangeListener(new l(this));
        this.f68718v1.f80454n.setOnClickListener(new m(this));
        this.f68718v1.f80453m.setOnClickListener(new n(this));
        this.f68718v1.f80461u.setOnClickListener(new o(this));
        this.f68718v1.f80460t.setOnClickListener(new p(this));
        this.f68718v1.f80458r.setOnTimeSelectedListener(new q(this));
        this.f68718v1.f80457q.setOnTimeSelectedListener(new r(this));
        this.f68718v1.f80465y.setOnTimeSelectedListener(new b(this));
        this.f68718v1.f80464x.setOnTimeSelectedListener(new j(this));
        this.f68718v1.f80448h.f83534d.setTag(1);
        this.f68718v1.f80448h.f83538h.setTag(2);
        this.f68718v1.f80448h.f83539i.setTag(3);
        this.f68718v1.f80448h.f83537g.setTag(4);
        this.f68718v1.f80448h.f83533c.setTag(5);
        this.f68718v1.f80448h.f83535e.setTag(6);
        this.f68718v1.f80448h.f83536f.setTag(0);
        this.f68718v1.f80448h.f83534d.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83538h.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83539i.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83537g.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83533c.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83535e.setOnCheckedChangeListener(this);
        this.f68718v1.f80448h.f83536f.setOnCheckedChangeListener(this);
        k3((k<DndBean>) null);
    }

    private void L2() {
        this.f68718v1.f80448h.f83534d.setText(uj.a.e(this, 1));
        this.f68718v1.f80448h.f83538h.setText(uj.a.e(this, 2));
        this.f68718v1.f80448h.f83539i.setText(uj.a.e(this, 3));
        this.f68718v1.f80448h.f83537g.setText(uj.a.e(this, 4));
        this.f68718v1.f80448h.f83533c.setText(uj.a.e(this, 5));
        this.f68718v1.f80448h.f83535e.setText(uj.a.e(this, 6));
        this.f68718v1.f80448h.f83536f.setText(uj.a.e(this, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M2() {
        return g.s(getString(R.string.onboarding_led_guide_blue), getString(R.string.parent_control_time_control_workday));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N2() {
        return g.s(getString(R.string.mp_iot_quicksetup_switch_three_way_color_grey), getString(R.string.family_care_time_mode_weekends));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                this.f68718v1.f80450j.setActionChecked(!z10);
                return;
            }
            F2();
        }
        int i10 = z10 ? 0 : 8;
        i3(z10);
        if (!z10 || !this.f68718v1.f80442b.getActionSwitch().isChecked()) {
            this.f68718v1.f80443c.setVisibility(8);
            this.f68718v1.f80444d.setVisibility(8);
        } else {
            this.f68718v1.f80443c.setVisibility(0);
        }
        if (!z10 || !this.f68718v1.f80445e.getActionSwitch().isChecked()) {
            this.f68718v1.f80446f.setVisibility(8);
            this.f68718v1.f80447g.setVisibility(8);
        } else {
            this.f68718v1.f80446f.setVisibility(0);
        }
        this.f68718v1.f80448h.getRoot().setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                this.f68718v1.f80442b.setActionChecked(true ^ z10);
                return;
            }
            F2();
        }
        if (!this.f68718v1.f80450j.getActionSwitch().isChecked() || !z10) {
            this.f68718v1.f80442b.K(false);
            this.f68718v1.f80443c.setVisibility(8);
            this.f68718v1.f80444d.setVisibility(8);
            return;
        }
        this.f68718v1.f80442b.K(true);
        this.f68718v1.f80443c.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.Y = (this.f68718v1.f80464x.getSelectedHour() * 60) + this.f68718v1.f80464x.getSelectedMinute();
        } else {
            this.Y = (((z11 ? 0 : 12) + (this.f68718v1.f80464x.getSelectedHour() % 12)) * 60) + this.f68718v1.f80464x.getSelectedMinute();
        }
        this.f68718v1.f80460t.setContentText(G2(this.Y));
        F2();
        if (b.a(this)) {
            this.f68718v1.getRoot().announceForAccessibility(H2(this.Y));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                this.f68718v1.f80445e.setActionChecked(true ^ z10);
                return;
            }
            F2();
        }
        if (!this.f68718v1.f80450j.getActionSwitch().isChecked() || !z10) {
            this.f68718v1.f80445e.K(false);
            this.f68718v1.f80446f.setVisibility(8);
            this.f68718v1.f80447g.setVisibility(8);
            return;
        }
        this.f68718v1.f80445e.K(true);
        this.f68718v1.f80446f.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/voip/dnd/view/DoNotDisturbActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                return;
            }
            TPTimePickerView tPTimePickerView = this.f68718v1.f80458r;
            tPTimePickerView.setVisibility(tPTimePickerView.getVisibility() == 0 ? 8 : 0);
            a7 a7Var = this.f68718v1;
            a7Var.f80456p.setVisibility(a7Var.f80458r.getVisibility() == 0 ? 0 : 8);
            this.f68718v1.f80457q.setVisibility(8);
            this.f68718v1.f80453m.K(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        boolean z10 = true;
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/voip/dnd/view/DoNotDisturbActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                return;
            }
            TPTimePickerView tPTimePickerView = this.f68718v1.f80457q;
            tPTimePickerView.setVisibility(tPTimePickerView.getVisibility() == 0 ? 8 : 0);
            a7 a7Var = this.f68718v1;
            TPTwoLineItemView tPTwoLineItemView = a7Var.f80453m;
            if (a7Var.f80457q.getVisibility() != 0) {
                z10 = false;
            }
            tPTwoLineItemView.K(z10);
            this.f68718v1.f80458r.setVisibility(8);
            this.f68718v1.f80456p.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/voip/dnd/view/DoNotDisturbActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                return;
            }
            TPTimePickerView tPTimePickerView = this.f68718v1.f80465y;
            tPTimePickerView.setVisibility(tPTimePickerView.getVisibility() == 0 ? 8 : 0);
            a7 a7Var = this.f68718v1;
            a7Var.f80463w.setVisibility(a7Var.f80465y.getVisibility() == 0 ? 0 : 8);
            this.f68718v1.f80464x.setVisibility(8);
            this.f68718v1.f80460t.K(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        boolean z10 = true;
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/voip/dnd/view/DoNotDisturbActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.f68717i1.j()) {
                onPageReadOnly(this.f68718v1.getRoot());
                return;
            }
            TPTimePickerView tPTimePickerView = this.f68718v1.f80464x;
            tPTimePickerView.setVisibility(tPTimePickerView.getVisibility() == 0 ? 8 : 0);
            a7 a7Var = this.f68718v1;
            TPTwoLineItemView tPTwoLineItemView = a7Var.f80460t;
            if (a7Var.f80464x.getVisibility() != 0) {
                z10 = false;
            }
            tPTwoLineItemView.K(z10);
            this.f68718v1.f80465y.setVisibility(8);
            this.f68718v1.f80463w.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.S = (this.f68718v1.f80458r.getSelectedHour() * 60) + this.f68718v1.f80458r.getSelectedMinute();
        } else {
            this.S = (((z11 ? 0 : 12) + (this.f68718v1.f80458r.getSelectedHour() % 12)) * 60) + this.f68718v1.f80458r.getSelectedMinute();
        }
        this.f68718v1.f80454n.setContentText(G2(this.S));
        F2();
        if (b.a(this)) {
            this.f68718v1.getRoot().announceForAccessibility(H2(this.S));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.W = (this.f68718v1.f80457q.getSelectedHour() * 60) + this.f68718v1.f80457q.getSelectedMinute();
        } else {
            this.W = (((z11 ? 0 : 12) + (this.f68718v1.f80457q.getSelectedHour() % 12)) * 60) + this.f68718v1.f80457q.getSelectedMinute();
        }
        this.f68718v1.f80453m.setContentText(G2(this.W));
        F2();
        if (b.a(this)) {
            this.f68718v1.getRoot().announceForAccessibility(H2(this.W));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.X = (this.f68718v1.f80465y.getSelectedHour() * 60) + this.f68718v1.f80465y.getSelectedMinute();
        } else {
            this.X = (((z11 ? 0 : 12) + (this.f68718v1.f80465y.getSelectedHour() % 12)) * 60) + this.f68718v1.f80465y.getSelectedMinute();
        }
        this.f68718v1.f80461u.setContentText(G2(this.X));
        F2();
        if (b.a(this)) {
            this.f68718v1.getRoot().announceForAccessibility(H2(this.X));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z2(CheckBox checkBox) {
        return getString(checkBox.isChecked() ? R.string.camera_security_set_as_weekends : R.string.camera_security_set_as_weekdays);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a3(CheckBox checkBox, int i10) {
        if (checkBox.isChecked()) {
            return g.s(uj.a.c(this, i10), getString(R.string.parent_control_time_control_workday));
        }
        return g.s(uj.a.c(this, i10), getString(R.string.family_care_time_mode_weekends));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3(TPTimePickerView tPTimePickerView) {
        return getString(tPTimePickerView.getVisibility() == 0 ? R.string.camera_security_activate_to_collapse : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(Integer num) {
        if (num == null) {
            ExtensionsKt.a0(this.f68719x1, true);
        } else if (num.intValue() == 0) {
            ExtensionsKt.a0(this.f68719x1, false);
            F2();
        } else {
            ExtensionsKt.a0(this.f68719x1, false);
            nk.b.D(getString(R.string.common_failed), this.f68718v1.getRoot());
        }
    }

    private void d3(CheckBox checkBox, int i10) {
        g.g(checkBox).g().h(new d(this, checkBox)).r(new e(this, checkBox, i10));
    }

    private void e3() {
        this.f68717i1.n(new DndBean(this.f68718v1.f80450j.getActionSwitch().isChecked(), this.f68718v1.f80442b.getActionSwitch().isChecked(), this.f68718v1.f80445e.getActionSwitch().isChecked(), this.S, this.W, this.X, this.Y, this.Z, this.f68716b1));
    }

    private void f3(int i10, boolean z10) {
        TPCheckbox tPCheckbox;
        switch (i10) {
            case 0:
                tPCheckbox = this.f68718v1.f80448h.f83535e;
                break;
            case 1:
                tPCheckbox = this.f68718v1.f80448h.f83533c;
                break;
            case 2:
                tPCheckbox = this.f68718v1.f80448h.f83537g;
                break;
            case 3:
                tPCheckbox = this.f68718v1.f80448h.f83539i;
                break;
            case 4:
                tPCheckbox = this.f68718v1.f80448h.f83538h;
                break;
            case 5:
                tPCheckbox = this.f68718v1.f80448h.f83534d;
                break;
            case 6:
                tPCheckbox = this.f68718v1.f80448h.f83536f;
                break;
            default:
                return;
        }
        tPCheckbox.setChecked(z10);
    }

    private void g3(TPTwoLineItemView tPTwoLineItemView, TPTimePickerView tPTimePickerView) {
        g.g(tPTwoLineItemView).h(new c(this, tPTimePickerView));
    }

    private void h3(int i10) {
        for (int i11 = 0; i11 <= 6; i11++) {
            boolean z10 = true;
            if ((i10 & 1) != 1) {
                z10 = false;
            }
            f3(i11, z10);
            i10 >>= 1;
        }
    }

    private void i3(boolean z10) {
        int i10 = 0;
        this.f68718v1.f80452l.setVisibility(z10 ? 0 : 8);
        this.f68718v1.f80459s.setVisibility(z10 ? 0 : 8);
        this.f68718v1.f80455o.setVisibility(z10 ? 0 : 8);
        TPListSectionView tPListSectionView = this.f68718v1.f80462v;
        if (!z10) {
            i10 = 8;
        }
        tPListSectionView.setVisibility(i10);
    }

    private void j3() {
        this.f68717i1.f().j(this, new f(this));
        this.f68717i1.g().j(this, new g(this));
    }

    /* access modifiers changed from: private */
    public void k3(k<DndBean> kVar) {
        DndBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.Z = c10.getWeekdays().byteValue();
            this.f68716b1 = c10.getWeekends().byteValue();
            this.S = c10.getWeekdayTimeBegin().intValue();
            this.W = c10.getWeekdayTimeEnd().intValue();
            this.X = c10.getWeekendTimeBegin().intValue();
            this.Y = c10.getWeekendTimeEnd().intValue();
            this.f68718v1.f80450j.getActionSwitch().setChecked(c10.isEnable());
            this.f68718v1.f80442b.getActionSwitch().setChecked(c10.getWeekdayEnable().booleanValue());
            this.f68718v1.f80445e.getActionSwitch().setChecked(c10.getWeekendEnable().booleanValue());
            i3(c10.isEnable());
        } else {
            this.S = V2;
            this.W = f68713w3;
            this.X = V2;
            this.Y = f68713w3;
            this.Z = 62;
            this.f68716b1 = 65;
            this.f68718v1.f80450j.getActionSwitch().setChecked(false);
            this.f68718v1.f80442b.getActionSwitch().setChecked(false);
            this.f68718v1.f80445e.getActionSwitch().setChecked(false);
            this.f68718v1.f80448h.getRoot().setVisibility(8);
            i3(false);
        }
        this.f68718v1.f80454n.setContentText(G2(this.S));
        this.f68718v1.f80453m.setContentText(G2(this.W));
        this.f68718v1.f80461u.setContentText(G2(this.X));
        this.f68718v1.f80460t.setContentText(G2(this.Y));
        a7 a7Var = this.f68718v1;
        n3(true, a7Var.f80458r, a7Var.f80457q);
        a7 a7Var2 = this.f68718v1;
        n3(false, a7Var2.f80465y, a7Var2.f80464x);
        h3(this.Z);
    }

    private void l3(boolean z10, int i10) {
        byte b10;
        if (z10) {
            int i11 = 1 << (6 - i10);
            this.Z = (byte) (this.Z | i11);
            b10 = this.f68716b1 & (127 - i11);
        } else {
            int i12 = 1 << (6 - i10);
            this.Z = (byte) (this.Z & (127 - i12));
            b10 = this.f68716b1 | i12;
        }
        this.f68716b1 = (byte) b10;
        F2();
    }

    private void m3() {
        this.f68718v1.f80448h.f83536f.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83534d.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83538h.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83539i.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83537g.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83533c.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83535e.setBackgroundResourceHighContrast(R.drawable.mp_selector_checkbox_circle_high_contrast);
        this.f68718v1.f80448h.f83540j.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this, R.drawable.mp_shape_circle_dot_color_primary), ContextCompat.getDrawable(this, R.drawable.mp_shape_circle_dot_color_primary_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f68718v1.f80448h.f83541k.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this, R.drawable.mp_shape_circle_dot_text_color_secondary), ContextCompat.getDrawable(this, R.drawable.mp_shape_circle_dot_color_gray_dark_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void n3(boolean z10, TPTimePickerView tPTimePickerView, TPTimePickerView tPTimePickerView2) {
        int i10;
        int i11;
        int i12;
        if (z10) {
            int i13 = this.S;
            i12 = i13 / 60;
            i10 = i13 % 60;
            i11 = this.W;
        } else {
            int i14 = this.X;
            i12 = i14 / 60;
            i10 = i14 % 60;
            i11 = this.Y;
        }
        int i15 = i11 / 60;
        int i16 = i11 % 60;
        if (PlatformUtils.h(this)) {
            tPTimePickerView.setTimeFor24(i12, i10, 0);
        } else if (i12 < 12) {
            tPTimePickerView.setTimeFor12(i12, i10, 0, true);
        } else {
            if (i12 != 12) {
                i12 -= 12;
            }
            tPTimePickerView.setTimeFor12(i12, i10, 0, false);
        }
        if (PlatformUtils.h(this)) {
            tPTimePickerView2.setTimeFor24(i15, i16, 0);
        } else if (i15 < 12) {
            tPTimePickerView2.setTimeFor12(i15, i16, 0, true);
        } else {
            if (i15 != 12) {
                i15 -= 12;
            }
            tPTimePickerView2.setTimeFor12(i15, i16, 0, false);
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.f68717i1.i(this.f68718v1.f80450j.getActionSwitch().isChecked(), this.Z, this.f68716b1, this.f68718v1.f80442b.getActionSwitch().isChecked(), this.S, this.W, this.f68718v1.f80445e.getActionSwitch().isChecked(), this.X, this.Y);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f68717i1 = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        j3();
        K2();
        this.f68717i1.h();
        J2();
        m3();
    }

    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        if (this.f68717i1.j()) {
            onPageReadOnly(this.f68718v1.getRoot());
        } else {
            I2(compoundButton, z10);
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f68719x1 = findItem;
        findItem.setEnabled(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f68717i1.j()) {
            onPageReadOnly(this.f68718v1.getRoot());
            return true;
        }
        e3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        a7 c10 = a7.c(getLayoutInflater());
        this.f68718v1 = c10;
        setContentView((View) c10.getRoot());
    }
}
