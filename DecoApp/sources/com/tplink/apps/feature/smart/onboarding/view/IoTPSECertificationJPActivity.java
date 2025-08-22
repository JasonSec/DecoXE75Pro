package com.tplink.apps.feature.smart.onboarding.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.apps.design.view.flow.content.a;
import com.tplink.apps.feature.smart.onboarding.bean.IoTDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import dagger.hilt.android.AndroidEntryPoint;
import sb.c;
import sb.d;
import y8.i;

@AndroidEntryPoint
public class IoTPSECertificationJPActivity extends f<i> {
    public static final int Y = a.a();
    private IoTOnboardingDeviceModel S;
    private g<Intent> W;
    private c X;

    private void p2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.S = (IoTOnboardingDeviceModel) extras.getSerializable("iotDeviceModel");
        }
    }

    private g<Intent> q2() {
        return registerForActivityResult(new b.n(), new m0(this));
    }

    private void r2() {
        int i10;
        TextView textView;
        com.tplink.design.util.accessibility.g.g(((i) this.J).f52953l).m(true);
        if (this.S.getAddDeviceType().getIoTDeviceType().equals(IoTDeviceType.SMART_BULB) || this.S.getAddDeviceType().getIoTDeviceType().equals(IoTDeviceType.TAPO_SMART_BULB)) {
            ((i) this.J).f52949h.setVisibility(8);
            ((i) this.J).f52950i.setVisibility(8);
            ((i) this.J).f52951j.setText(c.i.mp_iot_pse_bulb_description);
            ((i) this.J).f52944c.setText(c.i.mp_iot_pse_bulb_content_1);
            ((i) this.J).f52945d.setText(c.i.mp_iot_pse_bulb_content_2);
            ((i) this.J).f52946e.setText(c.i.mp_iot_pse_bulb_content_3);
            ((i) this.J).f52947f.setText(c.i.mp_iot_pse_bulb_content_4);
            textView = ((i) this.J).f52948g;
            i10 = c.i.mp_iot_pse_bulb_content_5;
        } else {
            ((i) this.J).f52949h.setVisibility(0);
            ((i) this.J).f52950i.setVisibility(0);
            ((i) this.J).f52951j.setText(c.i.mp_iot_pse_plug_description);
            ((i) this.J).f52944c.setText(c.i.mp_iot_pse_plug_content_1);
            ((i) this.J).f52945d.setText(c.i.mp_iot_pse_plug_content_2);
            ((i) this.J).f52946e.setText(c.i.mp_iot_pse_plug_content_3);
            ((i) this.J).f52947f.setText(c.i.mp_iot_pse_plug_content_4);
            ((i) this.J).f52948g.setText(c.i.mp_iot_pse_plug_content_5);
            ((i) this.J).f52949h.setText(c.i.mp_iot_pse_plug_content_6);
            textView = ((i) this.J).f52950i;
            i10 = c.i.mp_iot_pse_plug_content_7;
        }
        textView.setText(i10);
        this.W = q2();
        ((i) this.J).f52943b.setOnClickListener(new n0(this));
        ((i) this.J).f52952k.setOnClickListener(new o0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.V1;
        if (c10 == i10 || c10 == (i10 = IoTOnboardingActivity.f40987b2)) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTPSECertificationJPActivity", "lambda$initView$0", new Object[]{view}))) {
            IoTOnboardingActivity.r2(this, this.W, this.S);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTPSECertificationJPActivity", "lambda$initView$1", new Object[]{view}))) {
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    private void w2() {
        new x2.b(this).K(getString(c.i.mp_iot_pse_eject_titile)).n(getString(c.i.mp_iot_pse_eject_content)).r(c.i.mp_iot_pse_eject_negative_button_text, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_pse_eject_positive_button_text, new p0(this)).O();
    }

    public static void x2(Activity activity, g<Intent> gVar, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Intent intent = new Intent(activity, IoTPSECertificationJPActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("iotDeviceModel", ioTOnboardingDeviceModel);
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        p2();
        r2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o2 */
    public i t1(@Nullable Bundle bundle) {
        return i.c(getLayoutInflater());
    }
}
