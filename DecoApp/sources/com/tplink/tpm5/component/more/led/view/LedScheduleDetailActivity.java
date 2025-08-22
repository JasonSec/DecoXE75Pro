package com.tplink.tpm5.component.more.led.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import gk.u3;
import jk.a;
import nh.n;
import sb.c;
import sb.d;

public class LedScheduleDetailActivity extends BaseMvvmActivity<u3> {
    private boolean M = false;
    private LEDBean.LEDSchedule P = null;
    private LEDBean.LEDSchedule Q = null;
    private n S;
    private c W;

    /* access modifiers changed from: private */
    public /* synthetic */ String A2() {
        return getString(((u3) this.J).f85621c.f81363g.getVisibility() == 0 ? R.string.camera_security_activate_to_collapse : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B2() {
        if (((u3) this.J).f85621c.f81363g.getVisibility() == 0) {
            return g.s(((u3) this.J).f85621c.f81364h.getTitle().getText().toString(), ((u3) this.J).f85621c.f81364h.getContent().getText().toString(), getString(R.string.mp_security_expanded));
        }
        return g.s(((u3) this.J).f85621c.f81364h.getTitle().getText().toString(), ((u3) this.J).f85621c.f81364h.getContent().getText().toString(), getString(R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C2() {
        return getString(((u3) this.J).f85621c.f81366j.getVisibility() == 0 ? R.string.camera_security_activate_to_collapse : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/led/view/LedScheduleDetailActivity", "lambda$updateScheduleInfo$0", new Object[]{view}))) {
            if (this.S.J()) {
                onPageReadOnly(((u3) this.J).getRoot());
            } else {
                t2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/led/view/LedScheduleDetailActivity", "lambda$updateScheduleInfo$1", new Object[]{view}))) {
            if (this.S.J()) {
                onPageReadOnly(((u3) this.J).getRoot());
            } else {
                s2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/led/view/LedScheduleDetailActivity", "lambda$updateScheduleInfo$2", new Object[]{view}))) {
            if (this.S.J()) {
                onPageReadOnly(((u3) this.J).getRoot());
                return;
            }
            LEDBean.LEDSchedule lEDSchedule = this.P;
            Boolean bool = Boolean.TRUE;
            lEDSchedule.setEnable(bool);
            this.P.setEnableNightMode(bool);
            ((u3) this.J).f85621c.f81361e.setActionChecked(true);
            ((u3) this.J).f85621c.f81359c.setActionChecked(false);
            ((u3) this.J).f85621c.f81360d.setActionChecked(false);
            ((u3) this.J).f85621c.f81368l.setVisibility(0);
            K2(this.P.getTimeBeginOrDefault(), this.P.getTimeEndOrDefault());
            L2(this.P.getTimeBeginOrDefault(), this.P.getTimeEndOrDefault());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/led/view/LedScheduleDetailActivity", "lambda$updateScheduleInfo$3", new Object[]{view}))) {
            if (this.S.J()) {
                onPageReadOnly(((u3) this.J).getRoot());
                return;
            }
            this.P.setEnable(Boolean.FALSE);
            ((u3) this.J).f85621c.f81361e.setActionChecked(false);
            ((u3) this.J).f85621c.f81359c.setActionChecked(true);
            ((u3) this.J).f85621c.f81360d.setActionChecked(false);
            ((u3) this.J).f85621c.f81368l.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/led/view/LedScheduleDetailActivity", "lambda$updateScheduleInfo$4", new Object[]{view}))) {
            if (this.S.J()) {
                onPageReadOnly(((u3) this.J).getRoot());
                return;
            }
            this.P.setEnable(Boolean.TRUE);
            this.P.setEnableNightMode(Boolean.FALSE);
            ((u3) this.J).f85621c.f81361e.setActionChecked(false);
            ((u3) this.J).f85621c.f81359c.setActionChecked(false);
            ((u3) this.J).f85621c.f81360d.setActionChecked(true);
            ((u3) this.J).f85621c.f81368l.setVisibility(8);
        }
    }

    private String I2(int i10, int i11) {
        String str;
        if (this.M) {
            if (i10 < i11) {
                str = a.x(i11);
            } else {
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{a.x(i11), "(" + getString(R.string.led_next_day) + ")"});
            }
        } else if (i10 < i11) {
            str = a.B(i11);
        } else {
            str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{a.B(i11), "(" + getString(R.string.led_next_day) + ")"});
        }
        ((u3) this.J).f85621c.f81367k.setContentText(str);
        return str;
    }

    private String J2(int i10) {
        String x10 = this.M ? a.x(i10) : a.B(i10);
        ((u3) this.J).f85621c.f81364h.setContentText(x10);
        return x10;
    }

    private void K2(int i10, int i11) {
        String J2 = J2(i10);
        String I2 = I2(i10, i11);
        ((u3) this.J).f85621c.f81369m.setText(getString(R.string.led_schedule_off_tip, new Object[]{J2, I2}));
    }

    private void L2(int i10, int i11) {
        N2(((u3) this.J).f85621c.f81363g, i10);
        N2(((u3) this.J).f85621c.f81366j, i11);
    }

    private void M2(LedScheduleDeviceBean ledScheduleDeviceBean) {
        this.P = ledScheduleDeviceBean.getLedSchedule();
        this.Q = new LEDBean.LEDSchedule(ledScheduleDeviceBean.getLedSchedule());
        ((u3) this.J).f85621c.f81364h.setOnClickListener(new a(this));
        ((u3) this.J).f85621c.f81367k.setOnClickListener(new c(this));
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(this.P.getEnable())) {
            ((u3) this.J).f85621c.f81361e.setActionChecked(false);
            ((u3) this.J).f85621c.f81359c.setActionChecked(true);
            ((u3) this.J).f85621c.f81360d.setActionChecked(false);
        } else if (bool.equals(this.P.getEnableNightMode())) {
            ((u3) this.J).f85621c.f81361e.setActionChecked(true);
            ((u3) this.J).f85621c.f81359c.setActionChecked(false);
            ((u3) this.J).f85621c.f81360d.setActionChecked(false);
            ((u3) this.J).f85621c.f81368l.setVisibility(0);
            K2(this.P.getTimeBeginOrDefault(), this.P.getTimeEndOrDefault());
            L2(this.P.getTimeBeginOrDefault(), this.P.getTimeEndOrDefault());
        } else {
            ((u3) this.J).f85621c.f81361e.setActionChecked(false);
            ((u3) this.J).f85621c.f81359c.setActionChecked(false);
            ((u3) this.J).f85621c.f81360d.setActionChecked(true);
        }
        ((u3) this.J).f85621c.f81361e.getActionRadio().setClickable(false);
        ((u3) this.J).f85621c.f81359c.getActionRadio().setClickable(false);
        ((u3) this.J).f85621c.f81360d.getActionRadio().setClickable(false);
        ((u3) this.J).f85621c.f81361e.setOnClickListener(new d(this));
        ((u3) this.J).f85621c.f81359c.setOnClickListener(new e(this));
        ((u3) this.J).f85621c.f81360d.setOnClickListener(new f(this));
    }

    private void N2(TPTimePickerView tPTimePickerView, int i10) {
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

    private void s2() {
        if (((u3) this.J).f85621c.f81366j.getVisibility() == 0) {
            ((u3) this.J).f85621c.f81366j.setVisibility(8);
            ((u3) this.J).f85621c.f81367k.K(false);
        } else {
            ((u3) this.J).f85621c.f81363g.setVisibility(8);
            ((u3) this.J).f85621c.f81366j.setVisibility(0);
            ((u3) this.J).f85621c.f81367k.K(true);
        }
        ((u3) this.J).f85621c.f81366j.setOnTimeSelectedListener(new g(this));
        ((u3) this.J).f85621c.f81366j.getTPWheelHourView().setAccessibilityLiveRegion(1);
        ((u3) this.J).f85621c.f81366j.getTPWheelMinuteView().setAccessibilityLiveRegion(1);
    }

    private void t2() {
        int i10 = 8;
        if (((u3) this.J).f85621c.f81363g.getVisibility() != 0) {
            ((u3) this.J).f85621c.f81366j.setVisibility(8);
            i10 = 0;
            ((u3) this.J).f85621c.f81367k.K(false);
        }
        ((u3) this.J).f85621c.f81363g.setVisibility(i10);
        ((u3) this.J).f85621c.f81363g.setOnTimeSelectedListener(new h(this));
        ((u3) this.J).f85621c.f81363g.getTPWheelHourView().setAccessibilityLiveRegion(1);
        ((u3) this.J).f85621c.f81363g.getTPWheelMinuteView().setAccessibilityLiveRegion(1);
    }

    private int u2(TPTimePickerView tPTimePickerView) {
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

    private void v2() {
        g.g(((u3) this.J).f85621c.f81364h).h(new i(this)).r(new j(this));
        g.g(((u3) this.J).f85621c.f81367k).h(new k(this)).r(new b(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = getIntent().getExtras();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w2() {
        /*
            r3 = this;
            boolean r0 = com.tplink.libtputility.platform.PlatformUtils.h(r3)
            r3.M = r0
            android.content.Intent r0 = r3.getIntent()
            if (r0 == 0) goto L_0x001f
            android.content.Intent r0 = r3.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L_0x001f
            java.lang.String r1 = "LedScheduleBean"
            java.io.Serializable r0 = r0.getSerializable(r1)
            com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean r0 = (com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean) r0
            goto L_0x0020
        L_0x001f:
            r0 = 0
        L_0x0020:
            T r1 = r3.J
            gk.u3 r1 = (gk.u3) r1
            gk.ek r1 = r1.f85620b
            android.widget.TextView r1 = r1.getRoot()
            nh.n r2 = r3.S
            boolean r2 = r2.J()
            if (r2 == 0) goto L_0x0034
            r2 = 0
            goto L_0x0036
        L_0x0034:
            r2 = 8
        L_0x0036:
            r1.setVisibility(r2)
            if (r0 == 0) goto L_0x004d
            T r1 = r3.J
            gk.u3 r1 = (gk.u3) r1
            a7.g r1 = r1.f85622d
            com.tplink.design.topbar.TPMaterialToolBar r1 = r1.f22378b
            java.lang.String r2 = r0.getDisplayNickname()
            r1.setTitle(r2)
            r3.M2(r0)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.led.view.LedScheduleDetailActivity.w2():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int timeBeginOrDefault = this.P.getTimeBeginOrDefault();
        int u22 = u2(((u3) this.J).f85621c.f81366j);
        this.P.setTimeEnd(Integer.valueOf(u22));
        K2(timeBeginOrDefault, u22);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(boolean z10, int i10, int i11, int i12, boolean z11) {
        int u22 = u2(((u3) this.J).f85621c.f81363g);
        this.P.setTimeBegin(Integer.valueOf(u22));
        K2(u22, this.P.getTimeEndOrDefault());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z2() {
        if (((u3) this.J).f85621c.f81366j.getVisibility() == 0) {
            return g.s(((u3) this.J).f85621c.f81367k.getTitle().getText().toString(), ((u3) this.J).f85621c.f81367k.getContent().getText().toString(), getString(R.string.mp_security_expanded));
        }
        return g.s(((u3) this.J).f85621c.f81367k.getTitle().getText().toString(), ((u3) this.J).f85621c.f81367k.getContent().getText().toString(), getString(R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (n) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(n.class);
        w2();
        v2();
    }

    public void onBackPressed() {
        Intent intent = new Intent();
        Boolean enable = this.P.getEnable();
        Boolean enableNightMode = this.P.getEnableNightMode();
        Integer timeBegin = this.P.getTimeBegin();
        Integer timeEnd = this.P.getTimeEnd();
        LEDBean.LEDSchedule copy = this.Q.copy();
        copy.setEnable(enable);
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(enable) || !bool.equals(enableNightMode)) {
            copy.setEnableNightMode(Boolean.FALSE);
        } else {
            copy.setEnableNightMode(bool);
            copy.setTimeBegin(timeBegin);
            copy.setTimeEnd(timeEnd);
        }
        intent.putExtra("LedSchedule", copy);
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public u3 t1(@Nullable Bundle bundle) {
        return u3.c(getLayoutInflater());
    }
}
