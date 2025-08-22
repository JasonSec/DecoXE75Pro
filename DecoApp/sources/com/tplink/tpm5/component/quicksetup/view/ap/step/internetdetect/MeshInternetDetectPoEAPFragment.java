package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;

public class MeshInternetDetectPoEAPFragment extends MeshInternetDetectBaseFragment {
    @NonNull
    public static MeshInternetDetectPoEAPFragment g9(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectPoEAPFragment meshInternetDetectPoEAPFragment = new MeshInternetDetectPoEAPFragment();
        meshInternetDetectPoEAPFragment.setArguments(bundle);
        return meshInternetDetectPoEAPFragment;
    }

    private void h9(boolean z10) {
        if (l6() && this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
            bVar.p(OnboardingStep.WAN_SETTING);
            if (z10) {
                bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
            }
            bVar.n(bVar.o(), OnboardingStep.POE_MOUNT_GUIDE);
            this.f77877q.G(bVar);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if ("dynamic_ip".equals(r4.getAutoDetectType()) != false) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H8(com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean r4) {
        /*
            r3 = this;
            V r0 = r3.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.l r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.l) r0
            r1 = 0
            int r0 = r0.i(r4, r1)
            r2 = 1
            if (r0 != 0) goto L_0x000d
            r1 = r2
        L_0x000d:
            r3.h9(r1)
            if (r0 == 0) goto L_0x004f
            if (r0 == r2) goto L_0x001f
            r1 = 2
            if (r0 == r1) goto L_0x001f
            r4 = 3
            if (r0 == r4) goto L_0x001b
            goto L_0x0059
        L_0x001b:
            r3.V8()
            goto L_0x0059
        L_0x001f:
            com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean r4 = r4.getIpv4()
            boolean r0 = r3.l6()
            if (r0 == 0) goto L_0x004b
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r3.f76916v
            java.lang.String r1 = "offline"
            r0.setMasterInternetStatus(r1)
            if (r4 == 0) goto L_0x004b
            java.lang.String r0 = "connected"
            java.lang.String r1 = r4.getDialStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            java.lang.String r0 = "dynamic_ip"
            java.lang.String r4 = r4.getAutoDetectType()
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x004b
            goto L_0x0056
        L_0x004b:
            r3.L8()
            goto L_0x0059
        L_0x004f:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r4 = r3.f76916v
            java.lang.String r0 = "online"
            r4.setMasterInternetStatus(r0)
        L_0x0056:
            r3.b6()
        L_0x0059:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectPoEAPFragment.H8(com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean):void");
    }

    /* access modifiers changed from: protected */
    public void I8() {
    }

    /* access modifiers changed from: protected */
    public void J8() {
    }

    /* access modifiers changed from: protected */
    public void W8(int i10) {
    }
}
