package com.tplink.tpm5.component.more.led.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.led.adapter.b;
import com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import e.a;
import gk.q;
import java.util.List;
import nh.n;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class LedSettingActivity extends BaseMvvmActivity<q> {

    /* renamed from: b1  reason: collision with root package name */
    private static final int f63677b1 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f63678i1 = 1;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f63679v1 = 2;
    private boolean M = false;
    private n P;
    private MenuItem Q;
    private int S = 0;
    private LEDBean W;
    private b X;
    private g<Intent> Y;
    private c Z;

    private void A2() {
        int i10 = 8;
        if (((q) this.J).f84580j.f81363g.getVisibility() != 0) {
            ((q) this.J).f84580j.f81366j.setVisibility(8);
            i10 = 0;
            ((q) this.J).f84580j.f81367k.K(false);
        }
        ((q) this.J).f84580j.f81363g.setVisibility(i10);
        ((q) this.J).f84580j.f81363g.setOnTimeSelectedListener(new v(this));
        ((q) this.J).f84580j.f81363g.getTPWheelHourView().setAccessibilityLiveRegion(1);
        ((q) this.J).f84580j.f81363g.getTPWheelMinuteView().setAccessibilityLiveRegion(1);
    }

    private void B2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private int C2(TPTimePickerView tPTimePickerView) {
        int selectedHour;
        if (this.M) {
            selectedHour = tPTimePickerView.getSelectedHour();
        } else {
            selectedHour = tPTimePickerView.getSelectedHour() % 12;
            if (!tPTimePickerView.e()) {
                selectedHour += 12;
            }
        }
        return (selectedHour * 60) + tPTimePickerView.getSelectedMinute();
    }

    private void D2(LedScheduleDeviceBean ledScheduleDeviceBean) {
        Intent intent = new Intent(this, LedScheduleDetailActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("LedScheduleBean", ledScheduleDeviceBean);
        intent.putExtras(bundle);
        this.Y.b(intent);
    }

    /* access modifiers changed from: private */
    public void E2(LEDBean lEDBean) {
        if (lEDBean == null) {
            return;
        }
        if (this.W == null || !O1()) {
            ((q) this.J).f84579i.getRoot().setVisibility(this.P.J() ? 0 : 8);
            this.W = lEDBean.copy();
            if (this.P.H()) {
                ((q) this.J).f84578h.setLoading(false);
                ((q) this.J).f84578h.setVisibility(8);
                j3(lEDBean);
                return;
            }
            this.S = 0;
            ((q) this.J).f84578h.setLoading(false);
            ((q) this.J).f84578h.setVisibility(8);
            h3(lEDBean, false);
            g3();
        }
    }

    private void F2() {
        if (this.S != 1) {
            this.S = 1;
            this.W.setLedIndividualControl(Boolean.FALSE);
            h3(this.W, true);
            B2();
        }
    }

    private void G2() {
        if (this.S != 2) {
            this.S = 2;
            this.W.setLedIndividualControl(Boolean.TRUE);
            k3(this.P.u(this.W));
            B2();
        }
    }

    private void H2() {
        com.tplink.design.util.accessibility.g.g(((q) this.J).f84580j.f81364h).h(new w(this)).r(new x(this));
        com.tplink.design.util.accessibility.g.g(((q) this.J).f84580j.f81367k).h(new y(this)).r(new z(this));
    }

    private boolean I2() {
        return this.P.L(this.W);
    }

    private boolean J2() {
        return this.P.M(this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int timeBeginOrDefault = this.W.getTimeBeginOrDefault();
        int C2 = C2(((q) this.J).f84580j.f81366j);
        this.W.setTimeEnd(Integer.valueOf(C2));
        f3(timeBeginOrDefault, C2);
        B2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int C2 = C2(((q) this.J).f84580j.f81363g);
        this.W.setTimeBegin(Integer.valueOf(C2));
        f3(C2, this.W.getTimeEndOrDefault());
        B2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M2() {
        return getString(((q) this.J).f84580j.f81363g.getVisibility() == 0 ? R.string.camera_security_activate_to_collapse : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N2() {
        if (((q) this.J).f84580j.f81363g.getVisibility() == 0) {
            return com.tplink.design.util.accessibility.g.s(((q) this.J).f84580j.f81364h.getTitle().getText().toString(), ((q) this.J).f84580j.f81364h.getContent().getText().toString(), getString(R.string.mp_security_expanded));
        }
        return com.tplink.design.util.accessibility.g.s(((q) this.J).f84580j.f81364h.getTitle().getText().toString(), ((q) this.J).f84580j.f81364h.getContent().getText().toString(), getString(R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O2() {
        return getString(((q) this.J).f84580j.f81366j.getVisibility() == 0 ? R.string.camera_security_activate_to_collapse : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P2() {
        if (((q) this.J).f84580j.f81366j.getVisibility() == 0) {
            return com.tplink.design.util.accessibility.g.s(((q) this.J).f84580j.f81367k.getTitle().getText().toString(), ((q) this.J).f84580j.f81367k.getContent().getText().toString(), getString(R.string.mp_security_expanded));
        }
        return com.tplink.design.util.accessibility.g.s(((q) this.J).f84580j.f81367k.getTitle().getText().toString(), ((q) this.J).f84580j.f81367k.getContent().getText().toString(), getString(R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            LEDBean.LEDSchedule lEDSchedule = (LEDBean.LEDSchedule) b10.getSerializableExtra("LedSchedule");
            this.X.l(lEDSchedule);
            this.P.e0(this.W, lEDSchedule);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$2", new Object[]{view}))) {
            c3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$3", new Object[]{view}))) {
            if (this.P.J()) {
                onPageReadOnly(((q) this.J).getRoot());
            } else {
                A2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$4", new Object[]{view}))) {
            if (this.P.J()) {
                onPageReadOnly(((q) this.J).getRoot());
            } else {
                z2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$5", new Object[]{view}))) {
            if (this.P.J()) {
                onPageReadOnly(((q) this.J).getRoot());
                return;
            }
            LEDBean lEDBean = this.W;
            Boolean bool = Boolean.TRUE;
            lEDBean.setEnable(bool);
            this.W.setEnableNightMode(bool);
            ((q) this.J).f84580j.f81361e.setActionChecked(true);
            ((q) this.J).f84580j.f81359c.setActionChecked(false);
            ((q) this.J).f84580j.f81360d.setActionChecked(false);
            ((q) this.J).f84580j.f81368l.setVisibility(0);
            f3(this.W.getTimeBeginOrDefault(), this.W.getTimeEndOrDefault());
            l3(this.W.getTimeBeginOrDefault(), this.W.getTimeEndOrDefault());
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$6", new Object[]{view}))) {
            if (this.P.J()) {
                onPageReadOnly(((q) this.J).getRoot());
                return;
            }
            this.W.setEnable(Boolean.FALSE);
            ((q) this.J).f84580j.f81361e.setActionChecked(false);
            ((q) this.J).f84580j.f81359c.setActionChecked(true);
            ((q) this.J).f84580j.f81360d.setActionChecked(false);
            ((q) this.J).f84580j.f81368l.setVisibility(8);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDInfo$7", new Object[]{view}))) {
            if (this.P.J()) {
                onPageReadOnly(((q) this.J).getRoot());
                return;
            }
            this.W.setEnable(Boolean.TRUE);
            this.W.setEnableNightMode(Boolean.FALSE);
            ((q) this.J).f84580j.f81361e.setActionChecked(false);
            ((q) this.J).f84580j.f81359c.setActionChecked(false);
            ((q) this.J).f84580j.f81360d.setActionChecked(true);
            ((q) this.J).f84580j.f81368l.setVisibility(8);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDScheduleList$0", new Object[]{view}))) {
            c3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/led/view/LedSettingActivity", "lambda$updateLEDScheduleList$1", new Object[]{view}))) {
            D2((LedScheduleDeviceBean) view.getTag());
        }
    }

    private g<Intent> Z2() {
        return registerForActivityResult(new b.n(), new a0(this));
    }

    private void a3(boolean z10) {
        ((q) this.J).f84573c.setEnabled(z10);
        ((q) this.J).f84573c.getTitle().setEnabled(z10);
        ((q) this.J).f84581k.setEnabled(z10);
        ((q) this.J).f84580j.getRoot().setEnabled(z10);
        ((q) this.J).f84580j.f81358b.setEnabled(z10);
        ((q) this.J).f84580j.f81360d.setEnabled(z10);
        ((q) this.J).f84580j.f81360d.getTitle().setEnabled(z10);
        ((q) this.J).f84580j.f81359c.getTitle().setEnabled(z10);
        ((q) this.J).f84580j.f81359c.setEnabled(z10);
        ((q) this.J).f84580j.f81361e.setEnabled(z10);
        ((q) this.J).f84580j.f81361e.getTitle().setEnabled(z10);
        ((q) this.J).f84580j.f81365i.setEnabled(z10);
        ((q) this.J).f84580j.f81364h.setEnabled(z10);
        ((q) this.J).f84580j.f81367k.setEnabled(z10);
        ((q) this.J).f84580j.f81363g.getTPWheelHourView().setEnabled(z10);
        ((q) this.J).f84580j.f81363g.getTPWheelMinuteView().setEnabled(z10);
        ((q) this.J).f84580j.f81363g.getTPWheelAmPmView().setEnabled(z10);
        ((q) this.J).f84580j.f81366j.getTPWheelHourView().setEnabled(z10);
        ((q) this.J).f84580j.f81366j.getTPWheelMinuteView().setEnabled(z10);
        ((q) this.J).f84580j.f81366j.getTPWheelAmPmView().setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void b3(DialogInterface dialogInterface, int i10) {
        if (i10 != 1) {
            F2();
        } else {
            G2();
        }
        dialogInterface.dismiss();
    }

    private void c3() {
        if (this.P.J()) {
            onPageReadOnly(((q) this.J).getRoot());
            return;
        }
        int i10 = 0;
        String[] strArr = {getString(R.string.led_schedule_set_all), getString(R.string.led_schedule_set_individually)};
        if (this.S == 2) {
            i10 = 1;
        }
        x2.b bVar = new x2.b(this);
        bVar.U(a.b(this, R.drawable.mp_shape_card_background_both_corner));
        bVar.J(R.string.advanced_led);
        bVar.I(strArr, i10, new t(this));
        bVar.O();
    }

    private String d3(int i10, int i11) {
        String str;
        if (this.M) {
            if (i10 < i11) {
                str = jk.a.x(i11);
            } else {
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{jk.a.x(i11), "(" + getString(R.string.led_next_day) + ")"});
            }
        } else if (i10 < i11) {
            str = jk.a.B(i11);
        } else {
            str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{jk.a.B(i11), "(" + getString(R.string.led_next_day) + ")"});
        }
        ((q) this.J).f84580j.f81367k.setContentText(str);
        return str;
    }

    private String e3(int i10) {
        String x10 = this.M ? jk.a.x(i10) : jk.a.B(i10);
        ((q) this.J).f84580j.f81364h.setContentText(x10);
        return x10;
    }

    private void f3(int i10, int i11) {
        String e32 = e3(i10);
        String d32 = d3(i10, i11);
        ((q) this.J).f84580j.f81369m.setText(getString(R.string.led_schedule_off_tip, new Object[]{e32, d32}));
    }

    private void g3() {
        if (this.P.E()) {
            ((q) this.J).f84576f.setVisibility(0);
            ((q) this.J).f84572b.setText(this.P.D() ? R.string.eco_mode_v2_led_off_turnoff_tip : R.string.eco_mode_v2_led_off_skip_tip);
            ((q) this.J).f84575e.setEnabled(false);
            ((q) this.J).f84577g.setEnabled(false);
            ((q) this.J).f84579i.getRoot().setVisibility(8);
            ((q) this.J).f84574d.setVisibility(8);
            ((q) this.J).f84580j.getRoot().setVisibility(8);
            ((q) this.J).f84581k.setVisibility(8);
            return;
        }
        ((q) this.J).f84576f.setVisibility(8);
    }

    private void h3(LEDBean lEDBean, boolean z10) {
        ((q) this.J).f84573c.setContentText((int) R.string.led_schedule_set_all);
        ((q) this.J).f84574d.setVisibility(z10 ? 0 : 8);
        ((q) this.J).f84574d.setOnClickListener(new n(this));
        ((q) this.J).f84580j.getRoot().setVisibility(0);
        ((q) this.J).f84581k.setVisibility(8);
        ((q) this.J).f84580j.f81364h.setOnClickListener(new o(this));
        ((q) this.J).f84580j.f81367k.setOnClickListener(new p(this));
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(lEDBean.getEnable())) {
            ((q) this.J).f84580j.f81361e.setActionChecked(false);
            ((q) this.J).f84580j.f81359c.setActionChecked(true);
            ((q) this.J).f84580j.f81360d.setActionChecked(false);
        } else if (bool.equals(lEDBean.getEnableNightMode())) {
            ((q) this.J).f84580j.f81361e.setActionChecked(true);
            ((q) this.J).f84580j.f81359c.setActionChecked(false);
            ((q) this.J).f84580j.f81360d.setActionChecked(false);
            ((q) this.J).f84580j.f81368l.setVisibility(0);
            f3(lEDBean.getTimeBeginOrDefault(), lEDBean.getTimeEndOrDefault());
            l3(lEDBean.getTimeBeginOrDefault(), lEDBean.getTimeEndOrDefault());
        } else {
            ((q) this.J).f84580j.f81361e.setActionChecked(false);
            ((q) this.J).f84580j.f81359c.setActionChecked(false);
            ((q) this.J).f84580j.f81360d.setActionChecked(true);
        }
        ((q) this.J).f84580j.f81361e.getActionRadio().setClickable(false);
        ((q) this.J).f84580j.f81359c.getActionRadio().setClickable(false);
        ((q) this.J).f84580j.f81360d.getActionRadio().setClickable(false);
        ((q) this.J).f84580j.f81361e.setOnClickListener(new q(this));
        ((q) this.J).f84580j.f81359c.setOnClickListener(new r(this));
        ((q) this.J).f84580j.f81360d.setOnClickListener(new s(this));
    }

    /* access modifiers changed from: private */
    public void i3(Boolean bool) {
        if (bool == null) {
            ExtensionsKt.a0(this.Q, true);
            return;
        }
        a3(true);
        ExtensionsKt.a0(this.Q, false);
        B2();
        if (!bool.booleanValue()) {
            nk.b.D(getString(R.string.common_failed), ((q) this.J).getRoot());
        }
        if (this.S != 2) {
            finish();
        }
    }

    private void j3(LEDBean lEDBean) {
        if (lEDBean != null) {
            boolean d02 = this.P.d0();
            if (!lEDBean.isLedIndividualControl() || !d02) {
                this.S = 1;
                h3(lEDBean, d02);
            } else {
                this.S = 2;
                k3(this.P.u(lEDBean));
            }
            g3();
        }
    }

    private void k3(List<LedScheduleDeviceBean> list) {
        ((q) this.J).f84573c.setContentText((int) R.string.led_schedule_set_individually);
        ((q) this.J).f84574d.setVisibility(0);
        ((q) this.J).f84574d.setOnClickListener(new b0(this));
        ((q) this.J).f84581k.setVisibility(0);
        ((q) this.J).f84580j.getRoot().setVisibility(8);
        com.tplink.tpm5.component.more.led.adapter.b bVar = new com.tplink.tpm5.component.more.led.adapter.b(this, list);
        this.X = bVar;
        bVar.k(new c0(this));
        ((q) this.J).f84581k.setAdapter(this.X);
    }

    private void l3(int i10, int i11) {
        m3(((q) this.J).f84580j.f81363g, i10);
        m3(((q) this.J).f84580j.f81366j, i11);
    }

    private void m3(TPTimePickerView tPTimePickerView, int i10) {
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (this.M) {
            tPTimePickerView.setTimeFor24(i11, i12, 0);
        } else if (i11 < 12) {
            tPTimePickerView.setTimeFor12(i11, i12, 0, true);
        } else {
            if (i11 != 12) {
                i11 -= 12;
            }
            tPTimePickerView.setTimeFor12(i11, i12, 0, false);
        }
    }

    private void z2() {
        if (((q) this.J).f84580j.f81366j.getVisibility() == 0) {
            ((q) this.J).f84580j.f81366j.setVisibility(8);
            ((q) this.J).f84580j.f81367k.K(false);
        } else {
            ((q) this.J).f84580j.f81363g.setVisibility(8);
            ((q) this.J).f84580j.f81366j.setVisibility(0);
            ((q) this.J).f84580j.f81367k.K(true);
        }
        ((q) this.J).f84580j.f81366j.setOnTimeSelectedListener(new m(this));
        ((q) this.J).f84580j.f81366j.getTPWheelHourView().setAccessibilityLiveRegion(1);
        ((q) this.J).f84580j.f81366j.getTPWheelMinuteView().setAccessibilityLiveRegion(1);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.D;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.P.H() ? J2() : I2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.P = (n) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(n.class);
        this.Y = Z2();
        ((q) this.J).f84582l.f22378b.setTitle((int) R.string.advanced_led);
        this.P.t().j(this, new l(this));
        if (this.P.H()) {
            this.P.s();
        } else {
            this.P.q();
        }
        this.P.A().j(this, new u(this));
        H2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            a3(false);
            this.P.Z(this.W);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.M = PlatformUtils.h(this);
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: y2 */
    public q t1(@androidx.annotation.Nullable Bundle bundle) {
        return q.c(getLayoutInflater());
    }
}
