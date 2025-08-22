package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.feature.smart.onboarding.adapter.r0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTDeviceTypeViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import sb.d;
import y8.c;

@AndroidEntryPoint
public class IoTOtherDeviceTypeListActivity extends e<c> {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f40995b1 = "iot_device_brand";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f40996i1 = "iot_device_category";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f40997v1 = "iot_device_module_type";
    private IoTDeviceTypeViewModel S;
    private String W;
    private String X;
    private final g<Intent> Y = o2();
    private sb.c Z;

    private void D0() {
        n2();
        q2();
    }

    private void n2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getString(f40995b1, "");
            this.X = extras.getString(f40996i1, "");
        }
    }

    private g<Intent> o2() {
        return registerForActivityResult(new b.n(), new k0(this));
    }

    private void p2(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Intent intent = new Intent(this, IotWhiteListAddActivity.class);
        intent.putExtra(IoTOnboardingActivity.f40990v1, ioTOnboardingDeviceModel);
        intent.putExtra(IoTOnboardingActivity.f40992x1, true);
        startActivity(intent);
    }

    private void q2() {
        com.tplink.design.util.accessibility.g.g(((c) this.J).f52759b).m(true);
        r0 r0Var = new r0(this, this.S.p(this.W, this.X));
        ((c) this.J).f52760c.setAdapter(r0Var);
        r0Var.i(new j0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel;
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (this.Z.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTOtherDeviceTypeListActivity", "lambda$initView$0", new Object[]{view})) || (ioTOnboardingDeviceModel = (IoTOnboardingDeviceModel) view.getTag()) == null) {
            return;
        }
        if (this.S.s()) {
            p2(ioTOnboardingDeviceModel);
        } else {
            IoTOnboardingActivity.r2(this, this.Y, ioTOnboardingDeviceModel);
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
