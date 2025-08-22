package com.tplink.tpm5.component.quicksetup.view.tss.step.softap;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssOperationMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.MeshWiFiConnectFragment;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.b;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.f;

public class MeshTssSyncConfigFragment extends MeshWiFiConnectFragment {
    private EnumOperationMode Q3(String str) {
        return QsTssOperationMode.MODE_AP.equals(str) ? EnumOperationMode.MODE_AP : QsTssOperationMode.MODE_3G_MODEM.equals(str) ? EnumOperationMode.MODE_LTE : QsTssOperationMode.MODE_5G_MODEM.equals(str) ? EnumOperationMode.MODE_MOBILE_5G : QsTssOperationMode.MODE_DSL_MODEM.equals(str) ? EnumOperationMode.MODE_DSL_MODEM : EnumOperationMode.MODE_ROUTER;
    }

    private void R3() {
        if (this.f77877q != null) {
            this.f77876p.b().setTssSyncGatewayConfigSetup(false);
            this.f77877q.Z(this.f77876p);
            this.f77877q.G(new b());
        }
    }

    private void S3() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new f());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(QsTssSyncResult qsTssSyncResult) {
        if (qsTssSyncResult == null || !this.f77876p.b().isTssSyncGatewayConfigSetup()) {
            R3();
        } else {
            EnumOperationMode Q3 = Q3(qsTssSyncResult.getOperationMode());
            if (Q3 != EnumOperationMode.MODE_ROUTER) {
                this.f77875o.M3(Q3);
            }
            S3();
        }
        super.Z2();
    }

    @NonNull
    public static MeshTssSyncConfigFragment U3(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssSyncConfigFragment meshTssSyncConfigFragment = new MeshTssSyncConfigFragment();
        meshTssSyncConfigFragment.setArguments(bundle);
        return meshTssSyncConfigFragment;
    }

    /* access modifiers changed from: protected */
    public boolean M3() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void Z2() {
        this.f77875o.C0();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        super.z1();
        this.f77875o.R0().j(getViewLifecycleOwner(), new a(this));
    }
}
