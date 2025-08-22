package com.tplink.apps.feature.smart.management.client.view;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Locale;
import sb.c;
import sb.d;
import v8.j0;

@AndroidEntryPoint
public class SmartSensorActivity extends n {

    /* renamed from: v2  reason: collision with root package name */
    private static c f40243v2;
    /* access modifiers changed from: private */
    public Animation V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public Animation f40244b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f40245i2;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public j0 f40246x1;

    /* renamed from: y1  reason: collision with root package name */
    private IotSensorBean f40247y1;

    class a implements Animation.AnimationListener {
        a() {
        }

        public void onAnimationEnd(Animation animation) {
            if (SmartSensorActivity.this.f40246x1.f52315l.getAnimation() != null) {
                SmartSensorActivity.this.f40246x1.f52315l.startAnimation(SmartSensorActivity.this.f40244b2);
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    class b implements Animation.AnimationListener {
        b() {
        }

        public void onAnimationEnd(Animation animation) {
            if (SmartSensorActivity.this.f40246x1.f52315l.getAnimation() != null) {
                SmartSensorActivity.this.f40246x1.f52315l.startAnimation(SmartSensorActivity.this.V1);
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    private void V2(boolean z10) {
        IotSensorBean iotSensorBean = this.f40247y1;
        iotSensorBean.setTemp_scale(z10 ? "C" : "F");
        this.W.I0(iotSensorBean);
    }

    private Animation W2() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new DecelerateInterpolator());
        return alphaAnimation;
    }

    private Animation X2() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new DecelerateInterpolator());
        return alphaAnimation;
    }

    private void Y2() {
        if (s2() instanceof IotSensorBean) {
            this.f40247y1 = (IotSensorBean) s2();
        }
    }

    private void Z2() {
        this.V1 = X2();
        this.f40244b2 = W2();
        F2();
        m3();
        g.g(this.f40246x1.f52323t).g().r(new m3(this)).f(new n3(this));
        g.g(this.f40246x1.f52324u).g().r(new o3(this)).f(new p3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a3() {
        return getString(c.k.common_unit) + kl.a.f87086c + getString(c.g.mp_iot_lamp_color_temperature_unit_c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean b3() {
        return Boolean.valueOf(this.f40246x1.f52323t.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3() {
        return getString(c.k.common_unit) + kl.a.f87086c + getString(c.g.mp_iot_lamp_color_temperature_unit_f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean d3() {
        return Boolean.valueOf(this.f40246x1.f52324u.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f40245i2 == null) {
            this.f40245i2 = new sb.c();
        }
        if (!this.f40245i2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSensorActivity", "lambda$setListener$4", new Object[]{view}))) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f3(View view) {
        if (f40243v2 == null) {
            f40243v2 = new sb.c();
        }
        f40243v2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSensorActivity", "lambda$setListener$5", new Object[]{view}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.f40245i2 == null) {
            this.f40245i2 = new sb.c();
        }
        if (!this.f40245i2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSensorActivity", "lambda$setTemperatureSensorView$6", new Object[]{view}))) {
            if (this.W.e0()) {
                onPageReadOnly(((v8.g) this.J).getRoot());
                return;
            }
            this.f40246x1.f52323t.setSelected(true);
            this.f40246x1.f52324u.setSelected(false);
            V2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f40245i2 == null) {
            this.f40245i2 = new sb.c();
        }
        if (!this.f40245i2.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartSensorActivity", "lambda$setTemperatureSensorView$7", new Object[]{view}))) {
            if (this.W.e0()) {
                onPageReadOnly(((v8.g) this.J).getRoot());
                return;
            }
            this.f40246x1.f52323t.setSelected(false);
            this.f40246x1.f52324u.setSelected(true);
            V2(false);
        }
    }

    private void i3() {
        this.f40246x1.f52308e.setVisibility(8);
        this.f40246x1.f52309f.setVisibility(8);
        this.f40246x1.f52310g.setVisibility(8);
        this.f40246x1.f52306c.setVisibility(8);
        this.f40246x1.f52307d.setVisibility(8);
        this.f40246x1.f52317n.setVisibility(8);
        this.f40246x1.f52320q.setVisibility(8);
        this.f40246x1.f52321r.setVisibility(8);
        this.f40246x1.f52325v.setVisibility(8);
        this.f40246x1.f52324u.setVisibility(8);
        this.f40246x1.f52323t.setVisibility(8);
        this.f40246x1.f52311h.setVisibility(8);
        this.f40246x1.f52312i.setVisibility(8);
    }

    private void j3() {
        TPSingleLineItemView tPSingleLineItemView;
        int i10 = 8;
        if (!this.f40247y1.isBatteryDetectSupport() || EnumIotSensorStatus.LOW != this.f40247y1.getBattery()) {
            ((v8.g) this.J).f52222k.getRoot().setVisibility(8);
            tPSingleLineItemView = ((v8.g) this.J).f52214c;
            if (this.f40166b1) {
                i10 = 0;
            }
        } else {
            ((v8.g) this.J).f52222k.getRoot().setVisibility(0);
            ((v8.g) this.J).f52222k.f52172c.setText(getString(c.h.mp_iot_smart_sensor_low_battery));
            ((v8.g) this.J).f52222k.f52171b.setVisibility(8);
            ((v8.g) this.J).f52222k.f52172c.setCompoundDrawablesRelativeWithIntrinsicBounds(c.d.mp_iot_svg_smart_device_low_battery_big, 0, 0, 0);
            tPSingleLineItemView = ((v8.g) this.J).f52214c;
        }
        tPSingleLineItemView.setVisibility(i10);
    }

    private void k3() {
        this.f40246x1.f52311h.setVisibility(0);
        this.f40246x1.f52312i.setVisibility(0);
        this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_contact_sensor_offline);
    }

    private void l3() {
        boolean z10 = false;
        this.f40246x1.f52306c.setVisibility(0);
        this.f40246x1.f52307d.setVisibility(0);
        if (this.f40247y1.getOpen() == EnumIotSensorStatus.OPEN) {
            z10 = true;
        }
        this.f40246x1.f52306c.setImageResource(z10 ? c.g.mp_iot_ill_smart_contact_sensor_open : c.g.mp_iot_ill_smart_contact_sensor_close);
        this.f40246x1.f52307d.setText(getString(z10 ? c.h.mp_iot_smart_sensor_contact_open : c.h.mp_iot_smart_sensor_contact_close));
    }

    private void m3() {
        this.f40246x1.f52305b.setOnClickListener(new i3(this));
        ((v8.g) this.J).f52222k.f52171b.setOnClickListener(new j3());
        this.V1.setAnimationListener(new a());
        this.f40244b2.setAnimationListener(new b());
    }

    private void n3() {
        this.f40246x1.f52311h.setVisibility(0);
        this.f40246x1.f52312i.setVisibility(0);
        this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_motion_sensor_offline);
    }

    private void o3() {
        this.f40246x1.f52308e.setVisibility(0);
        this.f40246x1.f52309f.setVisibility(0);
        this.f40246x1.f52310g.setVisibility(0);
        if (this.f40247y1.getPresence() == EnumIotSensorStatus.DETECT) {
            this.f40246x1.f52309f.setVisibility(8);
            this.f40246x1.f52310g.setVisibility(0);
            if (this.f40247y1.getMotion_last_trigger_time() > 0) {
                String k10 = b7.b.k(this, Long.valueOf(this.f40247y1.getMotion_last_trigger_time() * 1000));
                this.f40246x1.f52310g.setText(String.format("%1$s \n%2$s", new Object[]{getString(c.h.mp_iot_smart_motion_sensor_detected), k10}));
                return;
            }
            return;
        }
        this.f40246x1.f52309f.setVisibility(0);
        this.f40246x1.f52310g.setVisibility(8);
    }

    private void p3() {
        ((v8.g) this.J).getRoot().setBackgroundResource(this.f40247y1.isOnline() ? c.d.mp_iot_bitmap_smart_client_common_bg : 0);
        this.f40246x1.f52315l.setBackgroundResource(0);
        i3();
        if (this.f40247y1.isOnline()) {
            if (this.f40247y1.isMotionSensor()) {
                o3();
            }
            if (this.f40247y1.isContactSensor()) {
                l3();
            }
            if (this.f40247y1.isSmokeSensor() || this.f40247y1.isCOSensor() || this.f40247y1.isFireSensor() || this.f40247y1.isWaterSensor()) {
                r3();
            }
            if (this.f40247y1.isTemperatureSensor()) {
                t3();
            }
            j3();
            return;
        }
        if (this.f40247y1.isMotionSensor()) {
            n3();
        }
        if (this.f40247y1.isContactSensor()) {
            k3();
        }
        if (this.f40247y1.isSmokeSensor() || this.f40247y1.isCOSensor() || this.f40247y1.isFireSensor() || this.f40247y1.isWaterSensor()) {
            q3();
        }
        if (this.f40247y1.isTemperatureSensor()) {
            s3();
        }
    }

    private void q3() {
        this.f40246x1.f52311h.setVisibility(0);
        this.f40246x1.f52312i.setVisibility(0);
        if (this.f40247y1.isSmokeSensor()) {
            this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_smoke_sensor_offline);
        }
        if (this.f40247y1.isCOSensor()) {
            this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_co_sensor_offline);
        }
        if (this.f40247y1.isFireSensor()) {
            this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_fire_sensor_offline);
        }
        if (this.f40247y1.isWaterSensor()) {
            this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_water_sensor_offline);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:89:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r3() {
        /*
            r14 = this;
            v8.j0 r0 = r14.f40246x1
            android.widget.FrameLayout r0 = r0.f52317n
            r1 = 0
            r0.setVisibility(r1)
            v8.j0 r0 = r14.f40246x1
            android.widget.LinearLayout r0 = r0.f52320q
            r0.setVisibility(r1)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            r0.setVisibility(r1)
            v8.j0 r0 = r14.f40246x1
            android.view.View r0 = r0.f52315l
            r0.clearAnimation()
            v8.j0 r0 = r14.f40246x1
            android.view.View r0 = r0.f52315l
            android.view.animation.Animation r2 = r14.V1
            r0.setAnimation(r2)
            v8.j0 r0 = r14.f40246x1
            android.view.View r0 = r0.f52315l
            android.view.animation.Animation r2 = r14.f40244b2
            r0.setAnimation(r2)
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r0 = r14.f40247y1
            boolean r0 = r0.isSmokeSensor()
            r2 = 1
            if (r0 == 0) goto L_0x0060
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r3 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = r3.getSmoke()
            if (r0 != r3) goto L_0x0044
            r0 = r2
            goto L_0x0045
        L_0x0044:
            r0 = r1
        L_0x0045:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r4 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r4.getSmoke()
            if (r3 != r4) goto L_0x0051
            r3 = r2
            goto L_0x0052
        L_0x0051:
            r3 = r1
        L_0x0052:
            if (r0 != 0) goto L_0x0062
            if (r3 != 0) goto L_0x0062
            v8.j0 r4 = r14.f40246x1
            android.widget.ImageView r4 = r4.f52318o
            int r5 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_smoke_sensor_normal
            r4.setImageResource(r5)
            goto L_0x0062
        L_0x0060:
            r0 = r1
            r3 = r0
        L_0x0062:
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r4 = r14.f40247y1
            boolean r4 = r4.isCOSensor()
            if (r4 == 0) goto L_0x0092
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r5 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = r5.getCo()
            if (r4 != r5) goto L_0x0076
            r4 = r2
            goto L_0x0077
        L_0x0076:
            r4 = r1
        L_0x0077:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r6 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r6 = r6.getCo()
            if (r5 != r6) goto L_0x0083
            r5 = r2
            goto L_0x0084
        L_0x0083:
            r5 = r1
        L_0x0084:
            if (r4 != 0) goto L_0x0094
            if (r5 != 0) goto L_0x0094
            v8.j0 r6 = r14.f40246x1
            android.widget.ImageView r6 = r6.f52318o
            int r7 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_normal
            r6.setImageResource(r7)
            goto L_0x0094
        L_0x0092:
            r4 = r1
            r5 = r4
        L_0x0094:
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r6 = r14.f40247y1
            boolean r6 = r6.isFireSensor()
            if (r6 == 0) goto L_0x00b5
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r6 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r7 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r7 = r7.getFire()
            if (r6 != r7) goto L_0x00a8
            r6 = r2
            goto L_0x00a9
        L_0x00a8:
            r6 = r1
        L_0x00a9:
            if (r6 != 0) goto L_0x00b6
            v8.j0 r7 = r14.f40246x1
            android.widget.ImageView r7 = r7.f52318o
            int r8 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_fire_sensor_normal
            r7.setImageResource(r8)
            goto L_0x00b6
        L_0x00b5:
            r6 = r1
        L_0x00b6:
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r7 = r14.f40247y1
            boolean r7 = r7.isWaterSensor()
            if (r7 == 0) goto L_0x00e6
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r7 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r8 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r8 = r8.getWater()
            if (r7 != r8) goto L_0x00ca
            r7 = r2
            goto L_0x00cb
        L_0x00ca:
            r7 = r1
        L_0x00cb:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r8 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r9 = r14.f40247y1
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r9 = r9.getWater()
            if (r8 != r9) goto L_0x00d7
            r8 = r2
            goto L_0x00d8
        L_0x00d7:
            r8 = r1
        L_0x00d8:
            if (r7 != 0) goto L_0x00e8
            if (r8 != 0) goto L_0x00e8
            v8.j0 r9 = r14.f40246x1
            android.widget.ImageView r9 = r9.f52318o
            int r10 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_water_sensor_normal
            r9.setImageResource(r10)
            goto L_0x00e8
        L_0x00e6:
            r7 = r1
            r8 = r7
        L_0x00e8:
            if (r3 != 0) goto L_0x00f1
            if (r5 != 0) goto L_0x00f1
            if (r8 == 0) goto L_0x00ef
            goto L_0x00f1
        L_0x00ef:
            r9 = r1
            goto L_0x00f2
        L_0x00f1:
            r9 = r2
        L_0x00f2:
            if (r0 != 0) goto L_0x00fd
            if (r4 != 0) goto L_0x00fd
            if (r6 != 0) goto L_0x00fd
            if (r7 == 0) goto L_0x00fb
            goto L_0x00fd
        L_0x00fb:
            r10 = r1
            goto L_0x00fe
        L_0x00fd:
            r10 = r2
        L_0x00fe:
            v8.j0 r11 = r14.f40246x1
            android.widget.ImageView r11 = r11.f52319p
            r12 = 8
            if (r9 != 0) goto L_0x010a
            if (r10 != 0) goto L_0x010a
            r13 = r1
            goto L_0x010b
        L_0x010a:
            r13 = r12
        L_0x010b:
            r11.setVisibility(r13)
            v8.j0 r11 = r14.f40246x1
            android.widget.TextView r11 = r11.f52322s
            if (r9 == 0) goto L_0x0116
            r13 = r1
            goto L_0x0117
        L_0x0116:
            r13 = r12
        L_0x0117:
            r11.setVisibility(r13)
            v8.j0 r11 = r14.f40246x1
            android.widget.TextView r11 = r11.f52316m
            if (r10 == 0) goto L_0x0122
            r13 = r1
            goto L_0x0123
        L_0x0122:
            r13 = r12
        L_0x0123:
            r11.setVisibility(r13)
            if (r9 == 0) goto L_0x0152
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            android.view.animation.Animation r9 = r9.getAnimation()
            if (r9 == 0) goto L_0x013b
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            android.view.animation.Animation r10 = r14.V1
            r9.startAnimation(r10)
        L_0x013b:
            T r9 = r14.J
            v8.g r9 = (v8.g) r9
            androidx.coordinatorlayout.widget.CoordinatorLayout r9 = r9.getRoot()
            int r10 = com.tplink.apps.feature.smart.management.c.d.mp_iot_bitmap_smart_device_warning_bg
            r9.setBackgroundResource(r10)
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            int r10 = com.tplink.apps.feature.smart.management.c.d.mp_iot_shape_smart_sensor_warning_bg
        L_0x014e:
            r9.setBackgroundResource(r10)
            goto L_0x017b
        L_0x0152:
            if (r10 == 0) goto L_0x017b
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            android.view.animation.Animation r9 = r9.getAnimation()
            if (r9 == 0) goto L_0x0167
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            android.view.animation.Animation r10 = r14.V1
            r9.startAnimation(r10)
        L_0x0167:
            T r9 = r14.J
            v8.g r9 = (v8.g) r9
            androidx.coordinatorlayout.widget.CoordinatorLayout r9 = r9.getRoot()
            int r10 = com.tplink.apps.feature.smart.management.c.d.mp_iot_bitmap_smart_device_emergency_bg
            r9.setBackgroundResource(r10)
            v8.j0 r9 = r14.f40246x1
            android.view.View r9 = r9.f52315l
            int r10 = com.tplink.apps.feature.smart.management.c.d.mp_iot_shape_smart_sensor_emergency_bg
            goto L_0x014e
        L_0x017b:
            android.app.Application r9 = r14.getApplication()
            com.tplink.apps.data.iot.client.model.base.IotSensorBean r10 = r14.f40247y1
            java.lang.String r10 = r10.getSpace_id()
            com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel r11 = r14.W
            java.util.List r11 = r11.O()
            java.lang.String r9 = com.tplink.apps.feature.smart.management.space.bean.a.d(r9, r10, r11)
            if (r4 == 0) goto L_0x01d6
            if (r0 == 0) goto L_0x01af
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_and_co_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
        L_0x01a1:
            r0.setText(r1)
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            int r1 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_emergency
        L_0x01aa:
            r0.setImageResource(r1)
            goto L_0x02ab
        L_0x01af:
            v8.j0 r0 = r14.f40246x1
            if (r3 == 0) goto L_0x01c0
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_and_co_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x01a1
        L_0x01c0:
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_emergency
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_co_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x01d6:
            if (r5 == 0) goto L_0x020f
            if (r0 == 0) goto L_0x01e9
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_and_co_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x01a1
        L_0x01e9:
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            if (r3 == 0) goto L_0x01fb
            int r1 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_emergency
            r0.setImageResource(r1)
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            int r1 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_warining
            goto L_0x01aa
        L_0x01fb:
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_co_sensor_warining
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_co_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x020f:
            if (r0 == 0) goto L_0x022d
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_smoke_sensor_emergency
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
        L_0x0228:
            r0.setText(r1)
            goto L_0x02ab
        L_0x022d:
            if (r3 == 0) goto L_0x0247
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_smoke_sensor_warning
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_tip_with_location
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x0247:
            if (r6 == 0) goto L_0x0261
            v8.j0 r0 = r14.f40246x1
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_fire_sensor_emergency
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_fire_tip
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x0261:
            v8.j0 r0 = r14.f40246x1
            if (r7 == 0) goto L_0x027b
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_water_sensor_emergency
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_water_tip
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x027b:
            if (r8 == 0) goto L_0x0293
            android.widget.ImageView r0 = r0.f52318o
            int r3 = com.tplink.apps.feature.smart.management.c.g.mp_iot_ill_smart_water_sensor_warning
            r0.setImageResource(r3)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r3 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_water_tip
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r9
            java.lang.String r1 = r14.getString(r3, r2)
            goto L_0x0228
        L_0x0293:
            android.widget.TextView r0 = r0.f52322s
            r0.setVisibility(r12)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52316m
            r0.setVisibility(r12)
            v8.j0 r0 = r14.f40246x1
            android.widget.TextView r0 = r0.f52321r
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_network_device_status_looks_well
            java.lang.String r1 = r14.getString(r1)
            goto L_0x0228
        L_0x02ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartSensorActivity.r3():void");
    }

    private void s3() {
        this.f40246x1.f52311h.setVisibility(8);
        this.f40246x1.f52312i.setVisibility(8);
        this.f40246x1.f52325v.setVisibility(0);
        this.f40246x1.f52324u.setVisibility(0);
        this.f40246x1.f52323t.setVisibility(0);
        this.f40246x1.f52325v.setTemperatureOffline();
        this.f40246x1.f52325v.setContentDescription((CharSequence) null);
        this.f40246x1.f52323t.setSelected(false);
        this.f40246x1.f52324u.setSelected(false);
    }

    private void t3() {
        TextView textView;
        this.f40246x1.f52325v.setVisibility(0);
        this.f40246x1.f52324u.setVisibility(0);
        this.f40246x1.f52323t.setVisibility(0);
        String temp_scale = this.f40247y1.getTemp_scale();
        if (!TextUtils.isEmpty(temp_scale) && temp_scale.equalsIgnoreCase("C")) {
            float temp_c = this.f40247y1.getTemp_c();
            this.f40246x1.f52325v.setTemperature(String.format(Locale.getDefault(), "%.1f℃", new Object[]{Float.valueOf(temp_c)}), temp_c);
            this.f40246x1.f52325v.setContentDescription(getString(c.g.mp_iot_m6_iot_space_detail_display_temp) + ", " + temp_c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.g.mp_iot_lamp_color_temperature_unit_c));
            textView = this.f40246x1.f52323t;
        } else if (TextUtils.isEmpty(temp_scale) || !temp_scale.equalsIgnoreCase("F")) {
            this.f40246x1.f52325v.setTemperatureOffline();
            this.f40246x1.f52325v.setContentDescription((CharSequence) null);
            this.f40246x1.f52323t.setSelected(false);
            this.f40246x1.f52324u.setSelected(false);
            this.f40246x1.f52323t.setEnabled(false);
            this.f40246x1.f52324u.setEnabled(false);
            this.f40246x1.f52324u.setOnClickListener(new k3(this));
            this.f40246x1.f52324u.setOnClickListener(new l3(this));
        } else {
            float temp_f = this.f40247y1.getTemp_f();
            this.f40246x1.f52325v.setTemperature(String.format(Locale.getDefault(), "%.1f℉", new Object[]{Float.valueOf(temp_f)}), temp_f);
            this.f40246x1.f52325v.setContentDescription(getString(c.g.mp_iot_m6_iot_space_detail_display_temp) + ", " + temp_f + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.g.mp_iot_lamp_color_temperature_unit_f));
            textView = this.f40246x1.f52324u;
        }
        textView.setSelected(true);
        this.f40246x1.f52324u.setOnClickListener(new k3(this));
        this.f40246x1.f52324u.setOnClickListener(new l3(this));
    }

    private void u3() {
        IotSensorBean iotSensorBean = this.f40247y1;
        if (iotSensorBean == null || iotSensorBean.getDetail() == null) {
            ((v8.g) this.J).getRoot().setBackgroundResource(0);
            i3();
            this.f40246x1.f52311h.setImageResource(c.g.mp_iot_ill_smart_motion_sensor_offline);
            return;
        }
        p3();
    }

    /* access modifiers changed from: protected */
    public void F2() {
        Y2();
        u3();
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_sensor;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        this.f40246x1 = j0.a(p2());
        Z2();
    }
}
