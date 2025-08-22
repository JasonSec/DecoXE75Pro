package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;

public class MeshInternetDetectDeltaAPFragment extends MeshInternetDetectBaseFragment {
    @NonNull
    public static MeshInternetDetectDeltaAPFragment g9(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectDeltaAPFragment meshInternetDetectDeltaAPFragment = new MeshInternetDetectDeltaAPFragment();
        meshInternetDetectDeltaAPFragment.setArguments(bundle);
        return meshInternetDetectDeltaAPFragment;
    }

    private void h9(String str, boolean z10) {
        if (l6() && this.f77877q != null) {
            this.f77876p.b().getMeshInfoBean().setFrontModem(str);
            this.f77877q.Z(this.f77876p);
            com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
            if (z10) {
                bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
            }
            bVar.p(OnboardingStep.WAN_SETTING);
            this.f77877q.G(bVar);
        }
    }

    /* access modifiers changed from: protected */
    public void H8(InternetBean internetBean) {
        MeshInfoBean meshInfoBean;
        String str;
        boolean z10 = false;
        int i10 = ((l) this.f77872l).i(internetBean, false);
        String frontModem = internetBean.getFrontModem();
        if (i10 == 0) {
            z10 = true;
        }
        h9(frontModem, z10);
        if (i10 == 0) {
            meshInfoBean = this.f76916v;
            str = "online";
        } else if (i10 == 1 || i10 == 2) {
            if (l6()) {
                meshInfoBean = this.f76916v;
                str = "offline";
            } else {
                L8();
                return;
            }
        } else if (i10 == 3) {
            V8();
            return;
        } else {
            return;
        }
        meshInfoBean.setMasterInternetStatus(str);
        b6();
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
