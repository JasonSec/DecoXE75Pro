package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.feature.smart.onboarding.adapter.r0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTDeviceTypeViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import sb.d;
import y8.c;

@AndroidEntryPoint
public class IoTTPLinkDeviceTypeListActivity extends i<c> {
    private IoTDeviceTypeViewModel S;
    private String W;
    private String X;
    private EnumIotModuleType Y;
    private final g<Intent> Z = o2();

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f41013b1 = o2();

    /* renamed from: i1  reason: collision with root package name */
    private sb.c f41014i1;

    private void D0() {
        n2();
        r2();
    }

    private void n2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getString(IoTOtherDeviceTypeListActivity.f40995b1, "");
            this.X = extras.getString(IoTOtherDeviceTypeListActivity.f40996i1, "");
            this.Y = (EnumIotModuleType) extras.getSerializable(IoTOtherDeviceTypeListActivity.f40997v1);
        }
    }

    private g<Intent> o2() {
        return registerForActivityResult(new b.n(), new h1(this));
    }

    private void p2(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Intent intent = new Intent(this, IotWhiteListAddActivity.class);
        intent.putExtra(IoTOnboardingActivity.f40990v1, ioTOnboardingDeviceModel);
        intent.putExtra(IoTOnboardingActivity.f40992x1, false);
        startActivity(intent);
    }

    private void q2(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        if (this.S.s()) {
            p2(ioTOnboardingDeviceModel);
        } else if (!ioTOnboardingDeviceModel.isNeedPSECertification() || !this.S.r()) {
            IoTOnboardingActivity.r2(this, this.Z, ioTOnboardingDeviceModel);
        } else {
            IoTPSECertificationJPActivity.x2(this, this.f41013b1, ioTOnboardingDeviceModel);
        }
    }

    private void r2() {
        com.tplink.design.util.accessibility.g.g(((c) this.J).f52759b).m(true);
        List<IoTOnboardingDeviceModel> q10 = this.S.q(this.W, this.X, this.Y.toString());
        r0 r0Var = new r0(this, q10, this.S.l(q10));
        ((c) this.J).f52760c.setAdapter(r0Var);
        r0Var.i(new i1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel;
        if (this.f41014i1 == null) {
            this.f41014i1 = new sb.c();
        }
        if (!this.f41014i1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTTPLinkDeviceTypeListActivity", "lambda$initView$0", new Object[]{view})) && (ioTOnboardingDeviceModel = (IoTOnboardingDeviceModel) view.getTag()) != null) {
            q2(ioTOnboardingDeviceModel);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (IoTDeviceTypeViewModel) new w0(this).a(IoTDeviceTypeViewModel.class);
        D0();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: m2 */
    public c t1(@Nullable Bundle bundle) {
        return c.c(getLayoutInflater());
    }
}
