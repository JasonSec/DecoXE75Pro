package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.k;
import com.tplink.tpm5.component.more.pin.view.ChangePinActivity;
import com.tplink.tpm5.component.more.pin.viewmodel.u;

public class HybridMeshChangePinActivity extends ChangePinActivity {
    /* access modifiers changed from: private */
    public /* synthetic */ void a3(boolean z10) {
        finish();
    }

    /* access modifiers changed from: protected */
    public Class<? extends u> C2() {
        return k.class;
    }

    /* access modifiers changed from: protected */
    public void R2(Integer num) {
        HybridMeshPinVerifyFragment o42 = HybridMeshPinVerifyFragment.o4(3, num);
        o42.b4(new m(this));
        o42.show(B0(), HybridMeshPinVerifyFragment.class.getName());
    }
}
