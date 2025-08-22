package com.tplink.tpm5.component.more.speedtest.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.adapter.d;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.speedtest.viewmodel.a;
import com.tplink.tpm5.component.more.speedtest.viewmodel.q;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment;
import gk.j6;
import gk.mh;
import java.util.List;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import sb.c;
import x2.b;

public class SpeedTestActivity extends BaseActivity implements SensorEventListener {
    private static final long E3 = 8000000;
    private static final long M3 = 100000;
    private static final long O2 = 50000000;
    private static final long V2 = 30000000;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f65274b2 = 186;

    /* renamed from: i2  reason: collision with root package name */
    private static final String f65275i2 = "speed_test_log_fragment";

    /* renamed from: v2  reason: collision with root package name */
    private static final long f65276v2 = 2500000000L;

    /* renamed from: w2  reason: collision with root package name */
    private static final long f65277w2 = 1000000000;

    /* renamed from: w3  reason: collision with root package name */
    private static final long f65278w3 = 15000000;

    /* renamed from: x2  reason: collision with root package name */
    private static final long f65279x2 = 200000000;

    /* renamed from: y2  reason: collision with root package name */
    private static final long f65280y2 = 100000000;
    private final SpeedTestServerParams Q = new SpeedTestServerParams();
    private j6 S;
    private c V1;
    private q W;
    private a X;
    private d Y;
    private long Z;

    /* renamed from: b1  reason: collision with root package name */
    private long f65281b1;

    /* renamed from: i1  reason: collision with root package name */
    private Double f65282i1;

    /* renamed from: v1  reason: collision with root package name */
    private Double f65283v1;

    /* renamed from: x1  reason: collision with root package name */
    private SensorManager f65284x1;

    /* renamed from: y1  reason: collision with root package name */
    private Vibrator f65285y1;

    private void A3() {
        E3();
        this.S.f82851e.setVisibility(4);
        this.S.M.getRoot().setVisibility(4);
        this.W.l0(this.Q);
        this.S.G.setVisibility(0);
        B0().u().f(R.id.speed_test_main_container, SpeedTestAnimFragment.w1(Boolean.FALSE)).o((String) null).q();
    }

    private void B3() {
        new SpeedTestLogFragment().show(B0(), f65275i2);
    }

    private void C3() {
        androidx.appcompat.app.c a10 = new b(this).J(R.string.m6_speed_test_privacy_title).n(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.m6_speed_test_privacy_message_v2, getString(R.string.about_item_title_privacy), true, nk.b.r(this), nk.b.u(this), new n(this))).B(R.string.iot_lights_device_not_compatible_continue_text, new o(this)).r(R.string.common_cancel, new p(this)).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
    }

    private void D3() {
        this.W.F().j(this, new m(this));
        this.W.I().j(this, new s(this));
        this.W.B().j(this, new t(this));
        this.W.v().j(this, new u(this));
        this.W.C().j(this, new v(this));
        this.X.f().j(this, new w(this));
        this.X.d();
    }

    private void E3() {
        SensorManager sensorManager = this.f65284x1;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    private void F3(SpeedTestBean speedTestBean) {
        this.Z = speedTestBean.getDownloadSpeed();
        this.f65281b1 = speedTestBean.getUploadSpeed();
        this.f65282i1 = speedTestBean.getPingTime();
        this.f65283v1 = speedTestBean.getPingJitter();
        ki.a aVar = new ki.a(this.Z, this.f65281b1, 1000 * speedTestBean.getLastSpeedTestTime(), this.f65282i1, this.f65283v1);
        TextView textView = this.S.f82868v;
        Object[] objArr = new Object[1];
        objArr[0] = aVar.e() != null ? Integer.toString(aVar.e().intValue()) : getString(R.string.common_no_info);
        textView.setText(getString(R.string.common_unit_ms, objArr));
        TextView textView2 = this.S.f82862p;
        Object[] objArr2 = new Object[1];
        objArr2[0] = aVar.d() != null ? Integer.toString(aVar.d().intValue()) : getString(R.string.common_no_info);
        textView2.setText(getString(R.string.common_unit_ms, objArr2));
        if (aVar.e() != null && aVar.d() == null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) this.S.f82866t.getLayoutParams();
            bVar.height = this.S.getRoot().getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_30);
            this.S.f82866t.setLayoutParams(bVar);
        }
        this.S.f82866t.setVisibility(aVar.e() != null ? 0 : 8);
        this.S.f82861o.setVisibility(aVar.d() != null ? 0 : 8);
        this.S.L.setText(jk.a.h(this, aVar.f()));
        this.S.f82853g.setText(aVar.c());
        this.S.f82854h.setText(aVar.b());
        this.S.Q.setText(aVar.i());
        this.S.S.setText(aVar.h());
        BandWidthBean A = this.W.A(this);
        if (A != null) {
            if (!Z2(A) || (((long) A.getDownstreamBandwidth()) >= this.Z && ((long) A.getUpstreamBandwidth()) >= this.f65281b1)) {
                this.S.f82869w.setVisibility(8);
            } else {
                this.S.f82869w.setVisibility(0);
            }
        }
    }

    private void G3(Long l10, boolean z10) {
        int i10;
        TextView textView;
        TextView textView2;
        int i11;
        if (!z10) {
            Long valueOf = Long.valueOf(l10.longValue() * 1024);
            j6 j6Var = this.S;
            g.x(j6Var.f82871y, j6Var.E);
            if (valueOf.longValue() <= 0) {
                this.S.E.setText(getString(R.string.speedtest_0_kbps_tips));
                textView = this.S.E;
                i10 = R.mipmap.ill_speed_test_offline;
            } else if (valueOf.longValue() >= f65276v2) {
                this.S.E.setText(R.string.speedtest_2_dot_5_gbps_tips);
                textView = this.S.E;
                i10 = R.mipmap.ill_speed_test_8k_2g5;
            } else if (valueOf.longValue() >= f65277w2) {
                this.S.E.setText(R.string.speedtest_1_gbps_tips);
                textView = this.S.E;
                i10 = R.mipmap.ill_speed_test_8k_1g;
            } else if (valueOf.longValue() >= f65279x2) {
                this.S.E.setText(R.string.speedtest_200_mbps_tips);
                textView = this.S.E;
                i10 = R.mipmap.ill_speed_test_4k;
            } else {
                if (valueOf.longValue() >= f65280y2) {
                    this.S.E.setText(R.string.speedtest_100_mbps_tips);
                } else {
                    if (valueOf.longValue() >= O2) {
                        textView2 = this.S.E;
                        i11 = R.string.speedtest_50_mbps_tips;
                    } else if (valueOf.longValue() >= V2) {
                        textView2 = this.S.E;
                        i11 = R.string.speedtest_30_mbps_tips;
                    } else if (valueOf.longValue() >= f65278w3) {
                        this.S.E.setText(getString(R.string.speedtest_15_mbps_tips));
                        textView = this.S.E;
                        i10 = R.mipmap.ill_speed_test_720p;
                    } else if (valueOf.longValue() >= E3) {
                        this.S.E.setText(getString(R.string.speedtest_8_mbps_tips));
                        textView = this.S.E;
                        i10 = R.mipmap.ill_speed_test_video;
                    } else {
                        this.S.E.setText(getString(R.string.speedtest_100_kbps_new_tips));
                        textView = this.S.E;
                        i10 = R.mipmap.ill_speed_test_web;
                    }
                    textView2.setText(getString(i11));
                }
                this.S.E.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.mipmap.ill_speed_test_1080p, 0, 0);
                return;
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i10, 0, 0);
        }
    }

    private void H3(SpeedTestBean speedTestBean, boolean z10) {
        if (speedTestBean == null || !speedTestBean.isEverTested()) {
            w3(true);
            return;
        }
        w3(false);
        this.S.f82871y.setEnabled(!z10);
        this.S.E.setVisibility(0);
        this.S.f82860n.setVisibility(8);
        this.S.f82859m.setVisibility(8);
        G3(Long.valueOf(speedTestBean.getDownloadSpeed()), z10);
        F3(speedTestBean);
        if (z10) {
            this.S.f82871y.setInProgress(false);
        }
    }

    /* access modifiers changed from: private */
    public void I3(List<ki.a> list) {
        if (list.isEmpty()) {
            this.S.f82857k.setVisibility(8);
            return;
        }
        this.S.f82857k.setVisibility(0);
        this.S.B.setOnClickListener(new b(this));
        if (list.size() <= 5) {
            this.S.B.setVisibility(8);
        } else {
            this.S.B.setVisibility(0);
            list = list.subList(0, 5);
        }
        this.S.f82855i.e0(this.X.g(list));
        this.Y.m(list);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0095, code lost:
        if (r10.W.N() != false) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ff, code lost:
        if (r10.W.N() != false) goto L_0x0103;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void J3(com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean r11) {
        /*
            r10 = this;
            r0 = 2131953411(0x7f130703, float:1.9543292E38)
            r1 = 2131959601(0x7f131f31, float:1.9555847E38)
            r2 = 2131953416(0x7f130708, float:1.9543302E38)
            r3 = 2131959581(0x7f131f1d, float:1.9555806E38)
            r4 = 8
            r5 = 0
            if (r11 == 0) goto L_0x0099
            long r6 = r11.getLastSpeedTestTime()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0099
            com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus r6 = r11.getStatus()
            com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus r7 = com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus.IDLE
            if (r6 != r7) goto L_0x0073
            gk.j6 r0 = r10.S
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r10.W
            boolean r1 = r1.N()
            if (r1 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r2 = r3
        L_0x0031:
            r0.setDefaultText((int) r2)
            r10.H3(r11, r5)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r11 = r10.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r11 = r11.H()
            if (r11 == 0) goto L_0x0118
            gk.j6 r11 = r10.S
            android.widget.Button r11 = r11.K
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r10.W
            boolean r0 = r0.T()
            if (r0 == 0) goto L_0x0055
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r10.W
            boolean r0 = r0.U()
            if (r0 != 0) goto L_0x0055
            r0 = r5
            goto L_0x0056
        L_0x0055:
            r0 = r4
        L_0x0056:
            r11.setVisibility(r0)
            gk.j6 r11 = r10.S
            android.widget.TextView r11 = r11.f82850d
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r10.W
            boolean r0 = r0.T()
            if (r0 == 0) goto L_0x006e
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r10.W
            boolean r0 = r0.U()
            if (r0 == 0) goto L_0x006e
            r4 = r5
        L_0x006e:
            r11.setVisibility(r4)
            goto L_0x0118
        L_0x0073:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r11 = r10.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean r11 = r11.y()
            r2 = 1
            r10.H3(r11, r2)
            gk.j6 r11 = r10.S
            android.widget.Button r11 = r11.K
            r11.setVisibility(r4)
            gk.j6 r11 = r10.S
            android.widget.TextView r11 = r11.f82850d
            r11.setVisibility(r5)
            gk.j6 r11 = r10.S
            com.tplink.design.button.TPIndeterminateProgressButton r11 = r11.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r2 = r10.W
            boolean r2 = r2.N()
            if (r2 == 0) goto L_0x0102
            goto L_0x0103
        L_0x0099:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r11 = r10.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r11 = r11.H()
            if (r11 == 0) goto L_0x00d5
            gk.j6 r11 = r10.S
            android.widget.Button r11 = r11.K
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r6 = r10.W
            boolean r6 = r6.T()
            if (r6 == 0) goto L_0x00b7
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r6 = r10.W
            boolean r6 = r6.U()
            if (r6 != 0) goto L_0x00b7
            r6 = r5
            goto L_0x00b8
        L_0x00b7:
            r6 = r4
        L_0x00b8:
            r11.setVisibility(r6)
            gk.j6 r11 = r10.S
            android.widget.TextView r11 = r11.f82850d
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r6 = r10.W
            boolean r6 = r6.T()
            if (r6 == 0) goto L_0x00d1
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r6 = r10.W
            boolean r6 = r6.U()
            if (r6 == 0) goto L_0x00d1
            r6 = r5
            goto L_0x00d2
        L_0x00d1:
            r6 = r4
        L_0x00d2:
            r11.setVisibility(r6)
        L_0x00d5:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r11 = r10.W
            boolean r11 = r11.U()
            r6 = 0
            r10.H3(r6, r11)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r11 = r10.W
            boolean r11 = r11.U()
            if (r11 == 0) goto L_0x0107
            gk.j6 r11 = r10.S
            android.widget.Button r11 = r11.K
            r11.setVisibility(r4)
            gk.j6 r11 = r10.S
            android.widget.TextView r11 = r11.f82850d
            r11.setVisibility(r5)
            gk.j6 r11 = r10.S
            com.tplink.design.button.TPIndeterminateProgressButton r11 = r11.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r2 = r10.W
            boolean r2 = r2.N()
            if (r2 == 0) goto L_0x0102
            goto L_0x0103
        L_0x0102:
            r0 = r1
        L_0x0103:
            r11.setDefaultText((int) r0)
            goto L_0x0118
        L_0x0107:
            gk.j6 r11 = r10.S
            com.tplink.design.button.TPIndeterminateProgressButton r11 = r11.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r10.W
            boolean r0 = r0.N()
            if (r0 == 0) goto L_0x0114
            goto L_0x0115
        L_0x0114:
            r2 = r3
        L_0x0115:
            r11.setDefaultText((int) r2)
        L_0x0118:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity.J3(com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0119  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K3(com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r6) {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r5.W
            boolean r0 = r0.P()
            gk.j6 r1 = r5.S
            android.widget.TextView r1 = r1.E
            r2 = 0
            r1.setVisibility(r2)
            gk.j6 r1 = r5.S
            android.widget.TextView r1 = r1.f82860n
            r3 = 8
            r1.setVisibility(r3)
            gk.j6 r1 = r5.S
            android.widget.TextView r1 = r1.f82859m
            r1.setVisibility(r3)
            if (r0 != 0) goto L_0x0025
            r5.y3()
            goto L_0x0144
        L_0x0025:
            if (r6 != 0) goto L_0x0049
            gk.j6 r6 = r5.S
            com.tplink.design.button.TPUnderlineButton r6 = r6.f82870x
            r6.setVisibility(r3)
            gk.j6 r6 = r5.S
            android.widget.TextView r6 = r6.f82850d
            r6.setVisibility(r2)
            gk.j6 r6 = r5.S
            android.widget.TextView r6 = r6.f82850d
            r0 = 2131959579(0x7f131f1b, float:1.9555802E38)
            r6.setText(r0)
        L_0x003f:
            gk.j6 r6 = r5.S
            android.widget.Button r6 = r6.K
            r6.setVisibility(r3)
            r0 = r2
            goto L_0x0144
        L_0x0049:
            java.util.List r1 = r6.getServerList()
            if (r1 != 0) goto L_0x005e
            gk.j6 r6 = r5.S
            com.tplink.design.button.TPUnderlineButton r6 = r6.f82870x
            r6.setVisibility(r2)
            gk.j6 r6 = r5.S
            android.widget.TextView r6 = r6.f82850d
            r6.setVisibility(r3)
            goto L_0x003f
        L_0x005e:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            boolean r1 = r1.T()
            if (r1 == 0) goto L_0x0144
            gk.j6 r1 = r5.S
            android.widget.Button r1 = r1.K
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r4 = r5.W
            boolean r4 = r4.U()
            if (r4 == 0) goto L_0x0074
            r4 = r3
            goto L_0x0075
        L_0x0074:
            r4 = r2
        L_0x0075:
            r1.setVisibility(r4)
            gk.j6 r1 = r5.S
            android.widget.TextView r1 = r1.f82850d
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r4 = r5.W
            boolean r4 = r4.U()
            if (r4 == 0) goto L_0x0085
            r3 = r2
        L_0x0085:
            r1.setVisibility(r3)
            java.lang.String r1 = "multiple"
            java.lang.String r3 = r6.getModeType()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x00a6
            gk.j6 r1 = r5.S
            android.widget.Button r1 = r1.K
            r3 = 2131959575(0x7f131f17, float:1.9555794E38)
        L_0x009b:
            r1.setText(r3)
            gk.j6 r1 = r5.S
            android.widget.TextView r1 = r1.f82850d
            r1.setText(r3)
            goto L_0x00c6
        L_0x00a6:
            boolean r1 = r6.isAutoSelect()
            if (r1 == 0) goto L_0x00b4
            gk.j6 r1 = r5.S
            android.widget.Button r1 = r1.K
            r3 = 2131952030(0x7f13019e, float:1.9540491E38)
            goto L_0x009b
        L_0x00b4:
            java.lang.StringBuilder r1 = r5.Q2(r6)
            gk.j6 r3 = r5.S
            android.widget.Button r3 = r3.K
            r3.setText(r1)
            gk.j6 r3 = r5.S
            android.widget.TextView r3 = r3.f82850d
            r3.setText(r1)
        L_0x00c6:
            com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams r1 = r5.Q
            boolean r3 = r6.isAutoSelect()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r1.setAutoSelect(r3)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            boolean r1 = r1.R()
            if (r1 == 0) goto L_0x0119
            com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams r1 = r5.Q
            java.lang.String r3 = r6.getModeType()
            r1.setModeType(r3)
            com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams r1 = r5.Q
            java.util.List r3 = r6.getSelectServerIdList()
            r1.setSelectServerIdList(r3)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            if (r1 == 0) goto L_0x0144
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            java.lang.String r3 = r6.getModeType()
            if (r3 == 0) goto L_0x0106
            java.lang.String r3 = r6.getModeType()
            goto L_0x0108
        L_0x0106:
            java.lang.String r3 = "single"
        L_0x0108:
            r1.setModeType(r3)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            java.util.List r3 = r6.getSelectServerIdList()
            r1.setSelectServerIdList(r3)
            goto L_0x0137
        L_0x0119:
            com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams r1 = r5.Q
            java.lang.String r3 = r6.getServerId()
            r1.setServerId(r3)
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            if (r1 == 0) goto L_0x0144
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            java.lang.String r3 = r6.getServerId()
            r1.setServerId(r3)
        L_0x0137:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r1.H()
            java.lang.Boolean r6 = r6.getAutoSelect()
            r1.setAutoSelect(r6)
        L_0x0144:
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r6 = r5.W
            boolean r6 = r6.U()
            if (r6 == 0) goto L_0x0163
            gk.j6 r6 = r5.S
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r0 = r5.W
            boolean r0 = r0.N()
            if (r0 == 0) goto L_0x015c
            r0 = 2131953411(0x7f130703, float:1.9543292E38)
            goto L_0x015f
        L_0x015c:
            r0 = 2131959601(0x7f131f31, float:1.9555847E38)
        L_0x015f:
            r6.setDefaultText((int) r0)
            goto L_0x017a
        L_0x0163:
            gk.j6 r6 = r5.S
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f82871y
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r1 = r5.W
            boolean r1 = r1.N()
            if (r1 == 0) goto L_0x0173
            r1 = 2131953416(0x7f130708, float:1.9543302E38)
            goto L_0x0176
        L_0x0173:
            r1 = 2131959581(0x7f131f1d, float:1.9555806E38)
        L_0x0176:
            r6.setDefaultText((int) r1)
            r2 = r0
        L_0x017a:
            gk.j6 r6 = r5.S
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f82871y
            r6.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity.K3(com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult):void");
    }

    private void M2() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(this.S.D);
        cVar.L(this.S.P.getId(), 6, this.S.f82852f.getId(), 6, 0);
        cVar.K(this.S.Q.getId(), 3, this.S.f82853g.getId(), 4);
        cVar.K(this.S.f82854h.getId(), 7, this.S.D.getId(), 7);
        cVar.r(this.S.D);
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.H(this.S.f82866t);
        cVar2.K(this.S.f82868v.getId(), 3, this.S.f82867u.getId(), 4);
        cVar2.K(this.S.f82868v.getId(), 6, this.S.f82867u.getId(), 6);
        cVar2.K(this.S.f82867u.getId(), 7, this.S.f82866t.getId(), 7);
        cVar2.L(this.S.f82867u.getId(), 3, this.S.f82866t.getId(), 3, 0);
        cVar2.r(this.S.f82866t);
        androidx.constraintlayout.widget.c cVar3 = new androidx.constraintlayout.widget.c();
        cVar3.H(this.S.f82861o);
        cVar3.K(this.S.f82862p.getId(), 3, this.S.f82863q.getId(), 4);
        cVar3.K(this.S.f82862p.getId(), 6, this.S.f82863q.getId(), 6);
        cVar3.K(this.S.f82863q.getId(), 7, this.S.f82861o.getId(), 7);
        cVar3.L(this.S.f82863q.getId(), 3, this.S.f82861o.getId(), 3, 0);
        cVar3.r(this.S.f82861o);
    }

    private Bitmap N2(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    private void O2(View view, View view2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void P2() {
        this.W.t();
        this.W.G();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.StringBuilder Q2(com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean r1 = new com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean
            r1.<init>()
            com.tplink.tpm5.component.more.speedtest.viewmodel.q r2 = r7.W
            boolean r2 = r2.R()
            if (r2 == 0) goto L_0x0044
            java.util.List r2 = r8.getSingleServerList()
            java.util.Iterator r2 = r2.iterator()
        L_0x001a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0067
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean r3 = (com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean) r3
            java.util.List r4 = r8.getSelectServerIdList()
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x001a
            java.lang.String r4 = r3.getServerId()
            java.util.List r5 = r8.getSelectServerIdList()
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x001a
            goto L_0x0066
        L_0x0044:
            java.util.List r2 = r8.getServerList()
            java.util.Iterator r2 = r2.iterator()
        L_0x004c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0067
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean r3 = (com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean) r3
            java.lang.String r4 = r3.getServerId()
            java.lang.String r5 = r8.getServerId()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x004c
        L_0x0066:
            r1 = r3
        L_0x0067:
            java.lang.String r8 = r1.getHostName()
            if (r8 == 0) goto L_0x0088
            java.lang.String r8 = r1.getLocationName()
            if (r8 != 0) goto L_0x0074
            goto L_0x0088
        L_0x0074:
            java.lang.String r8 = r1.getHostName()
            r0.append(r8)
            java.lang.String r8 = ", "
            r0.append(r8)
            java.lang.String r8 = r1.getLocationName()
        L_0x0084:
            r0.append(r8)
            return r0
        L_0x0088:
            r8 = 2131952030(0x7f13019e, float:1.9540491E38)
            java.lang.String r8 = r7.getString(r8)
            goto L_0x0084
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity.Q2(com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult):java.lang.StringBuilder");
    }

    private void R2() {
        SpeedTestSelectServerContainerFragment z32 = SpeedTestSelectServerContainerFragment.z3(this.W.H());
        z32.A3(new r(this));
        z32.show(B0(), SpeedTestSelectServerContainerFragment.class.getName());
    }

    private void S2() {
        com.tplink.libtputility.platform.a.p(this, "http://www.speedtest.net/privacy");
    }

    /* access modifiers changed from: private */
    public void T2(Uri uri) {
        if (uri != null) {
            z3(uri);
        }
    }

    private void U2() {
        SpeedTestAnimFragment speedTestAnimFragment = (SpeedTestAnimFragment) B0().r0(R.id.speed_test_main_container);
        if (speedTestAnimFragment != null) {
            speedTestAnimFragment.z0();
        }
        this.S.G.setVisibility(8);
        this.S.f82851e.setVisibility(0);
        this.S.M.getRoot().setVisibility(0);
        j6 j6Var = this.S;
        g.x(j6Var.M.f22382d, j6Var.f82871y);
        u3();
    }

    private void V2() {
        this.S.f82871y.setInProgress(true);
        if (!this.W.K()) {
            C3();
            return;
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59144j0, a.c.G2);
        A3();
    }

    /* access modifiers changed from: private */
    public void W2(Integer num) {
        int i10;
        if (num != null) {
            this.S.f82871y.setInProgress(false);
            if (num.intValue() == 1) {
                i10 = R.string.speed_test_unable_to_start_test;
            } else if (num.intValue() == 2) {
                i10 = R.string.speed_test_failed_to_test_internet_speed;
            } else if (num.intValue() == 0) {
                this.X.j();
                return;
            } else {
                return;
            }
            nk.b.D(getString(i10), this.S.getRoot());
        }
    }

    private void X2() {
        g.g(this.S.f82870x).h(new g(this));
        g.g(this.S.f82858l).t();
        g.g(this.S.J).g().r(new h(this)).h(new i(this));
        g.g(this.S.f82850d).r(new j(this));
        g.g(this.S.K).r(new k(this)).h(new l(this));
        this.S.f82871y.setProgressLabelText((CharSequence) getString(R.string.speed_test_testing_speed));
    }

    private void Y2() {
        View.OnClickListener onClickListener;
        View view;
        this.S.M.f22382d.setTitle(this.W.N() ? R.string.connectivity_check_title : R.string.m6_speed_test_title_new);
        if (this.X.i()) {
            this.S.f82865s.f81672b.setText(R.string.manager_permission_note_tip);
            this.S.f82865s.getRoot().setVisibility(0);
        }
        this.S.f82871y.setOnClickListener(new x(this));
        this.S.K.setOnClickListener(new y(this));
        this.S.E.setText(this.W.N() ? R.string.connectivity_check_never_test_info : R.string.speed_test_never_test_info);
        this.S.f82848b.setOnClickListener(new z(this));
        this.S.f82872z.setOnClickListener(new c(this));
        if (g.q(this)) {
            view = this.S.J;
            onClickListener = new d(this);
        } else {
            view = this.S.A;
            onClickListener = new e(this);
        }
        view.setOnClickListener(onClickListener);
        this.S.f82870x.setOnClickListener(new f(this));
        d dVar = new d();
        this.Y = dVar;
        this.S.I.setAdapter(dVar);
    }

    private boolean Z2(BandWidthBean bandWidthBean) {
        return bandWidthBean.isHasSetBandwidth() && ((bandWidthBean.isEnable() && this.W.L()) || this.W.M()) && bandWidthBean.getDownstreamBandwidth() > 0 && bandWidthBean.getUpstreamBandwidth() > 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(SpeedTestServerResult speedTestServerResult) {
        K3(speedTestServerResult);
        p.t().p0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        return getString(R.string.speed_test_activate_to_refresh);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3() {
        Object[] objArr = {this.S.f82853g.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this, this.S.f82854h.getText().toString())};
        String s10 = g.s(this.S.L.getText().toString(), getString(R.string.client_list_connection_download_speed_label, objArr), getString(R.string.client_list_connection_upload_speed_label, new Object[]{this.S.Q.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this, this.S.S.getText().toString())}));
        String[] strArr = {this.S.f82867u.getText().toString(), v3(this.S.f82868v.getText().toString())};
        Boolean bool = Boolean.TRUE;
        String t10 = g.t(strArr, bool);
        String t11 = g.t(new String[]{this.S.f82863q.getText().toString(), v3(this.S.f82862p.getText().toString())}, bool);
        if (this.S.f82866t.getVisibility() == 0 && this.S.f82861o.getVisibility() == 0) {
            return g.s(s10, t10, t11);
        } else if (this.S.f82866t.getVisibility() == 0 && this.S.f82861o.getVisibility() == 8) {
            return g.s(s10, t10);
        } else if (this.S.f82866t.getVisibility() != 8 || this.S.f82861o.getVisibility() != 0) {
            return s10;
        } else {
            return g.s(s10, t11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d3() {
        return getString(R.string.speed_test_activate_to_share);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e3() {
        return this.S.f82850d.getText().toString().replace(com.alibaba.android.arouter.utils.b.f17338h, "");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f3() {
        String charSequence = this.S.K.getText().toString();
        return charSequence.replace(l.f58374u, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.mp_report_and) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replace("Inc", getString(R.string.speed_test_incorporated));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return getString(R.string.speed_test_activate_to_select_test_server);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.X.i()) {
                onPageReadOnly(this.S.getRoot());
                this.S.f82871y.O();
                return;
            }
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.X.i()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                R2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$2", new Object[]{view}))) {
            this.S.f82869w.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.X.i()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                QosBandwidthFragment.R4(this, B0(), false, Long.valueOf(this.Z), Long.valueOf(this.f65281b1));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$4", new Object[]{view}))) {
            x3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$5", new Object[]{view}))) {
            x3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.X.i()) {
                onPageReadOnly(this.S.getRoot());
                return;
            }
            this.W.G();
            this.S.f82870x.setVisibility(8);
            this.S.f82850d.setVisibility(0);
            this.S.K.setVisibility(8);
            this.S.f82850d.setText(R.string.speed_test_obtaining_server);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 o3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(this));
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(DialogInterface dialogInterface, int i10) {
        this.W.p();
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59144j0, a.c.G2);
        A3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(DialogInterface dialogInterface, int i10) {
        this.S.f82871y.setInProgress(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(Void voidR) {
        U2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestActivity", "lambda$updateSpeedTestHistoryView$8", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59144j0, a.c.E2);
            B3();
        }
    }

    private void u3() {
        SensorManager sensorManager = this.f65284x1;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            SensorManager sensorManager2 = this.f65284x1;
            sensorManager2.registerListener(this, sensorManager2.getDefaultSensor(1), 3);
        }
    }

    private String v3(String str) {
        return str.replace(getString(R.string.common_simple_unit_ms), getString(R.string.common_full_unit_ms));
    }

    private void w3(boolean z10) {
        if (z10) {
            this.S.E.setText(this.W.N() ? R.string.connectivity_check_never_test_info : R.string.speed_test_never_test_info);
            this.S.E.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.mipmap.ill_speed_test_no_data, 0, 0);
            this.S.f82864r.setVisibility(8);
            this.S.J.setVisibility(8);
            E3();
            return;
        }
        this.S.f82864r.setVisibility(0);
        this.S.J.setVisibility(0);
        u3();
    }

    private void x3() {
        mh c10 = mh.c(getLayoutInflater());
        c10.f83727k.setText(this.W.z());
        c10.f83730n.setText(this.S.f82868v.getText());
        c10.f83725i.setText(this.S.f82862p.getText());
        c10.f83728l.setVisibility(this.S.f82866t.getVisibility());
        c10.f83724h.setVisibility(this.S.f82861o.getVisibility());
        c10.f83738v.setText(this.S.L.getText());
        c10.f83721e.setText(this.S.f82853g.getText());
        c10.f83722f.setText(this.S.f82854h.getText());
        c10.f83741y.setText(this.S.Q.getText());
        c10.f83742z.setText(this.S.S.getText());
        c10.f83735s.setText(this.S.E.getText());
        c10.f83735s.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, this.S.E.getCompoundDrawablesRelative()[1], (Drawable) null, (Drawable) null);
        c10.f83731o.setImageBitmap(f7.b.e("https://www.tp-link.com/en/deco-mesh-wifi/", getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_72), com.tplink.tpm5.util.extensions.b.P(this, R.mipmap.ic_launcher), 0.2f));
        O2(c10.f83736t, this.S.F);
        this.W.j0(N2(c10.f83736t));
    }

    private void y3() {
        this.S.f82870x.setVisibility(8);
        this.S.f82850d.setVisibility(8);
        this.S.K.setVisibility(8);
        this.S.f82864r.setVisibility(8);
        this.S.J.setVisibility(8);
        this.S.E.setVisibility(8);
        this.S.f82860n.setVisibility(0);
        this.S.f82860n.setText(getString(R.string.speed_test_internet_disconnected));
        this.S.f82859m.setVisibility(0);
        this.S.f82859m.setText(getString(R.string.speed_test_internet_disconnected_tips));
    }

    private void z3(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("android.intent.extra.SUBJECT", "");
        intent.putExtra("android.intent.extra.TEXT", "");
        intent.setFlags(268435456);
        startActivityForResult(Intent.createChooser(intent, (CharSequence) null), f65274b2);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59618w;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        D3();
    }

    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, @androidx.annotation.Nullable Intent intent) {
        if (i10 == f65274b2) {
            u3();
        } else {
            super.onActivityResult(i10, i11, intent);
        }
    }

    public void onBackPressed() {
        if (this.W.U()) {
            this.W.u();
        }
        super.onBackPressed();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_log, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.common_log) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59144j0, a.c.E2);
            B3();
            return false;
        } else if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            onBackPressed();
            return false;
        }
    }

    public void onPageReadOnly(View view) {
        TPSnackBar.p(view, getString(R.string.manager_permission_toast), new q(this));
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        E3();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        u3();
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        if (type != 1) {
            return;
        }
        if (((double) Math.abs(fArr[0])) > 19.5d || ((double) Math.abs(fArr[1])) > 19.5d || ((double) Math.abs(fArr[2])) > 19.5d) {
            E3();
            this.f65285y1.vibrate(300);
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59144j0, a.c.F2);
            x3();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        j6 c10 = j6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.f65284x1 = (SensorManager) getSystemService(IoTOnboardingDeviceModel.IotCategory.SENSOR);
        this.f65285y1 = (Vibrator) getSystemService("vibrator");
        this.W = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        this.X = (com.tplink.tpm5.component.more.speedtest.viewmodel.a) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(com.tplink.tpm5.component.more.speedtest.viewmodel.a.class);
        P2();
        Y2();
        X2();
        if (g.E(this)) {
            M2();
        }
    }
}
