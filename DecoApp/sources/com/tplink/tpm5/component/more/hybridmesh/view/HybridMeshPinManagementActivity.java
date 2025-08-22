package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.j;
import com.tplink.tpm5.component.more.pin.view.PinManagementActivity;
import com.tplink.tpm5.component.more.pin.viewmodel.g;

public class HybridMeshPinManagementActivity extends PinManagementActivity {
    /* access modifiers changed from: private */
    public /* synthetic */ void S2(boolean z10, boolean z11) {
        G2(z11, z10);
    }

    /* access modifiers changed from: protected */
    public void K2(boolean z10) {
        HybridMeshPinVerifyFragment p42 = HybridMeshPinVerifyFragment.p4(z10);
        p42.b4(new n(this, z10));
        p42.show(B0(), HybridMeshPinVerifyFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public Class<? extends g> w2() {
        return j.class;
    }

    /* access modifiers changed from: protected */
    public void x2() {
        K1(HybridMeshChangePinActivity.class);
    }

    /* access modifiers changed from: protected */
    public void y2(boolean z10) {
        HybridMeshPinVerifyFragment.o4(z10 ? 3 : 2, -1).show(B0(), HybridMeshPinVerifyFragment.class.getName());
    }
}
