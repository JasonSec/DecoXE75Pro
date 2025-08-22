package com.tplink.tpm5.component.quicksetup.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.onboarding.content.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.d;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.e;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.f;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import java.util.List;
import x2.b;

public class MeshOnboardingActivity extends MeshOnBoardingBaseActivity {
    public static final int V1 = a.a();

    /* renamed from: b2  reason: collision with root package name */
    public static final int f76505b2 = a.a();

    /* renamed from: i1  reason: collision with root package name */
    public static final int f76506i1 = a.a();

    /* renamed from: i2  reason: collision with root package name */
    private static final String f76507i2;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f76508v1 = a.a();

    /* renamed from: v2  reason: collision with root package name */
    private static final String f76509v2;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f76510x1 = a.a();

    /* renamed from: y1  reason: collision with root package name */
    public static final int f76511y1 = a.a();

    /* renamed from: b1  reason: collision with root package name */
    private boolean f76512b1;

    static {
        String simpleName = MeshOnboardingActivity.class.getSimpleName();
        f76507i2 = simpleName;
        f76509v2 = simpleName + ".EXTRA_APP_ONBOARDING_TYPE";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(DialogInterface dialogInterface, int i10) {
        this.M.R3();
        if (y2()) {
            Intent intent = new Intent();
            intent.putExtra(c.f77928f, true);
            intent.putExtra(c.f77930h, this.W.b().getMasterResult());
            setResult(f76511y1, intent);
        } else {
            setResult(f76505b2);
        }
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent(this, FirmwareActivity.class));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DialogInterface dialogInterface) {
        finish();
    }

    private boolean E2() {
        return !this.W.b().isTssV2Setup() && !this.f76512b1 && !this.W.b().isEasyMeshSetup();
    }

    private void F2() {
        new b(this).d(false).m(R.string.dashboard_add_new_device_need_to_update_firmware).B(R.string.update, new a(this)).r(R.string.common_cancel, new b()).y(new c(this)).O();
    }

    private boolean G2() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.Q;
        if (meshOnboardingAttachmentBean == null) {
            return false;
        }
        if (meshOnboardingAttachmentBean.isPreConnected()) {
            return true;
        }
        return (this.Q.getPreScanResult() == null && this.Q.getPreScanAddress() == null) ? false : true;
    }

    public static void H2(Activity activity, g<Intent> gVar, OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        Intent intent = new Intent(activity, MeshOnboardingActivity.class);
        intent.putExtra(MeshOnBoardingBaseActivity.Y, onboardingDeviceModel);
        intent.putExtra(MeshOnBoardingBaseActivity.Z, meshOnboardingAttachmentBean);
        intent.putExtra(f76509v2, meshOnboardingAttachmentBean == null || !meshOnboardingAttachmentBean.isReOnBoarding());
        gVar.b(intent);
    }

    private void r2(@NonNull com.tplink.tpm5.component.onboarding.flow.c<MeshOnboardingCriteria> cVar) {
        com.tplink.tpm5.component.quicksetup.view.tss.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.tss.flow.b();
        List<OnboardingStep> b10 = cVar.b();
        OnboardingStep onboardingStep = OnboardingStep.ALEXA_SETUP;
        if (b10.contains(onboardingStep)) {
            bVar.q(bVar.r() - 1, onboardingStep);
        }
        List<OnboardingStep> b11 = cVar.b();
        OnboardingStep onboardingStep2 = OnboardingStep.TELEPHONY_SETUP;
        if (b11.contains(onboardingStep2)) {
            bVar.q(bVar.r() - 1, onboardingStep2);
        }
        List<OnboardingStep> b12 = cVar.b();
        OnboardingStep onboardingStep3 = OnboardingStep.DECT_SETUP;
        if (b12.contains(onboardingStep3)) {
            bVar.q(bVar.r() - 1, onboardingStep3);
        }
        List<OnboardingStep> b13 = cVar.b();
        OnboardingStep onboardingStep4 = OnboardingStep.COMBO_CONNECT;
        if (b13.contains(onboardingStep4)) {
            bVar.q(bVar.r() - 1, onboardingStep4);
        }
        List<OnboardingStep> b14 = cVar.b();
        OnboardingStep onboardingStep5 = OnboardingStep.POE_MOUNT_GUIDE;
        if (b14.contains(onboardingStep5)) {
            bVar.q(bVar.r() - 1, onboardingStep5);
        }
        List<OnboardingStep> b15 = cVar.b();
        OnboardingStep onboardingStep6 = OnboardingStep.OUTDOOR_MOUNT_GUIDE;
        if (b15.contains(onboardingStep6)) {
            bVar.q(bVar.r(), onboardingStep6);
        }
        this.S = bVar;
    }

    private void s2() {
        if (this.M.z0(this.W.b().getMasterResult()) >= 2) {
            this.M.u3();
        }
    }

    private void t2() {
        com.tplink.tpm5.component.onboarding.flow.c<MeshOnboardingCriteria> bVar;
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.Q;
        if (meshOnboardingAttachmentBean == null || !meshOnboardingAttachmentBean.isTssV2Setup()) {
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean2 = this.Q;
            if (meshOnboardingAttachmentBean2 == null || meshOnboardingAttachmentBean2.getIspInfoBean() == null) {
                MeshOnboardingAttachmentBean meshOnboardingAttachmentBean3 = this.Q;
                if (meshOnboardingAttachmentBean3 == null || !meshOnboardingAttachmentBean3.isEasyMeshAgentSetup()) {
                    this.S = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
                    if (G2()) {
                        ((com.tplink.tpm5.component.quicksetup.view.ap.flow.b) this.S).p(OnboardingStep.CONNECT_GUIDE);
                        return;
                    }
                    return;
                }
                bVar = new com.tplink.tpm5.component.quicksetup.view.easymesh.flow.b();
            } else {
                bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.c();
            }
            this.S = bVar;
            return;
        }
        x2();
    }

    private void u2() {
        this.S = this.Q.isTssV2Setup() ? new d() : new com.tplink.tpm5.component.quicksetup.view.easymesh.flow.c(false, this.Q.isMultiEasyMeshDevice());
    }

    private void v2() {
        this.S = this.Q.isTssV2Setup() ? new e() : new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b();
        if (this.Q.getQsMasterResult().getGroupId() != null) {
            return;
        }
        if (this.Q.isTssV2Setup()) {
            ((e) this.S).q(0, OnboardingStep.WIFI_CONNECT);
        } else {
            ((com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b) this.S).l(0, OnboardingStep.WIFI_CONNECT);
        }
    }

    private void w2() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.Q;
        if (meshOnboardingAttachmentBean == null || !meshOnboardingAttachmentBean.isEasyMeshSetup()) {
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean2 = this.Q;
            if (meshOnboardingAttachmentBean2 == null || !meshOnboardingAttachmentBean2.isFastSwitchSetup()) {
                MeshOnboardingAttachmentBean meshOnboardingAttachmentBean3 = this.Q;
                if (meshOnboardingAttachmentBean3 == null || (!meshOnboardingAttachmentBean3.isTssSetup() && !this.Q.isTssV2Setup())) {
                    this.S = new com.tplink.tpm5.component.quicksetup.view.re.flow.b();
                    MeshOnboardingAttachmentBean meshOnboardingAttachmentBean4 = this.Q;
                    if (meshOnboardingAttachmentBean4 != null && meshOnboardingAttachmentBean4.isReAddNewDevice()) {
                        ((com.tplink.tpm5.component.quicksetup.view.re.flow.b) this.S).o(0);
                        return;
                    }
                    return;
                }
                this.S = new com.tplink.tpm5.component.quicksetup.view.re.flow.c(this.Q.isTssV2Setup());
                return;
            }
            v2();
            return;
        }
        u2();
    }

    private void x2() {
        this.S = this.Q.isTssSyncGatewayConfigSetup() ? new f() : this.Q.isEasyMeshAgentSetup() ? new com.tplink.tpm5.component.quicksetup.view.tss.flow.c() : new com.tplink.tpm5.component.quicksetup.view.tss.flow.b();
    }

    private boolean y2() {
        return this.W.b().getMasterResult() != null && !TextUtils.isEmpty(this.W.b().getMasterResult().getGroupKey()) && !TextUtils.isEmpty(this.W.b().getMasterResult().getMasterDeviceId());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r2.Q;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean z2() {
        /*
            r2 = this;
            boolean r0 = r2.f76512b1
            r1 = 0
            if (r0 == 0) goto L_0x0020
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean r0 = r2.Q
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.isTssV2Setup()
            if (r0 == 0) goto L_0x0020
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean r0 = r2.Q
            boolean r0 = r0.isTssSyncGatewayConfigSetup()
            if (r0 != 0) goto L_0x0020
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean r0 = r2.Q
            boolean r0 = r0.isEasyMeshAgentSetup()
            if (r0 != 0) goto L_0x0020
            r1 = 1
        L_0x0020:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity.z2():boolean");
    }

    public void G(com.tplink.tpm5.component.onboarding.flow.c<MeshOnboardingCriteria> cVar) {
        if (z2()) {
            r2(cVar);
        } else {
            super.G(cVar);
        }
    }

    /* access modifiers changed from: protected */
    public int h2() {
        return this.f76512b1 ? R.anim.slide_in : super.h2();
    }

    /* access modifiers changed from: protected */
    public void j2() {
        Intent intent = getIntent();
        String str = f76509v2;
        if (intent.hasExtra(str)) {
            this.f76512b1 = getIntent().getBooleanExtra(str, false);
        }
    }

    /* access modifiers changed from: protected */
    public void k2() {
        if (this.f76512b1) {
            t2();
        } else {
            w2();
        }
    }

    /* access modifiers changed from: protected */
    public com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> l2() {
        this.W = new com.tplink.tpm5.component.onboarding.flow.b<>(new MeshOnboardingCriteria(this.P, this.Q), this.S.a());
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.Q;
        if (meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isFastSwitchSetup()) {
            this.W.b().setStartReplaceTime(System.currentTimeMillis());
        }
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean2 = this.Q;
        if (meshOnboardingAttachmentBean2 != null && meshOnboardingAttachmentBean2.isDefaultBleOnBoarding()) {
            this.W.b().setSwitchBle();
        }
        return this.W;
    }

    /* access modifiers changed from: protected */
    public void m2() {
        if (!this.f76512b1) {
            if (this.W.b().getMasterResult() != null) {
                this.M.D3();
            }
            if (this.M.E0() != null) {
                this.W.b().updateReFlowDeviceModel(this.M.E0());
            }
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.Q;
            if (meshOnboardingAttachmentBean == null || !meshOnboardingAttachmentBean.isFastSwitchSetup()) {
                this.W.b().updateQsMasterResult(this.M.v0());
            }
        }
        this.W = this.S.c(this, this.W, (OnboardingFlowControlState) null);
        if (E2()) {
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean2 = this.Q;
            if ((meshOnboardingAttachmentBean2 == null || !meshOnboardingAttachmentBean2.isReAddNewDevice()) && !this.M.j1(this.W.b().getMasterResult())) {
                F2();
            } else {
                s2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        t0 t0Var = this.M;
        if (t0Var != null) {
            t0Var.S();
        }
    }

    public void s() {
        new b(this).m(R.string.quicksetup_quit_message).B(R.string.common_yes, new d(this)).r(R.string.common_no, (DialogInterface.OnClickListener) null).O();
    }

    public void y(Integer num, Intent intent) {
        if (num != null) {
            setResult(num.intValue(), intent);
            finish();
            return;
        }
        s();
    }
}
