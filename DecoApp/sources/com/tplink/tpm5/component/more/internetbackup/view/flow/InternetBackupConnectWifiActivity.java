package com.tplink.tpm5.component.more.internetbackup.view.flow;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.g;
import com.tplink.tpm5.component.onboarding.content.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.MeshOnBoardingBaseActivity;

public class InternetBackupConnectWifiActivity extends MeshOnBoardingBaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final int f63275b1 = a.a();

    public static void n2(Activity activity, g<Intent> gVar, OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        Intent intent = new Intent(activity, InternetBackupConnectWifiActivity.class);
        intent.putExtra(MeshOnBoardingBaseActivity.Y, onboardingDeviceModel);
        intent.putExtra(MeshOnBoardingBaseActivity.Z, meshOnboardingAttachmentBean);
        gVar.b(intent);
    }

    /* access modifiers changed from: protected */
    public void j2() {
    }

    /* access modifiers changed from: protected */
    public void k2() {
        this.S = new a();
    }

    /* access modifiers changed from: protected */
    public b<MeshOnboardingCriteria> l2() {
        return new b<>(new MeshOnboardingCriteria(this.P, this.Q), this.S.a());
    }

    /* access modifiers changed from: protected */
    public void m2() {
        this.W = this.S.c(this, this.W, (OnboardingFlowControlState) null);
    }

    public void s() {
        setResult(f63275b1);
        finish();
    }
}
