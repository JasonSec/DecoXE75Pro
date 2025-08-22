package com.tplink.tpm5.component.more.hybridmesh.view;

import android.os.Bundle;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.k;
import com.tplink.tpm5.component.more.pin.view.PinVerifyFragment;
import com.tplink.tpm5.component.more.pin.viewmodel.u;

public class HybridMeshPinVerifyFragment extends PinVerifyFragment {
    public static HybridMeshPinVerifyFragment o4(int i10, Integer num) {
        Bundle bundle = new Bundle();
        bundle.putInt("extra_page", i10);
        bundle.putInt("extra_remaining_attempts", num.intValue());
        HybridMeshPinVerifyFragment hybridMeshPinVerifyFragment = new HybridMeshPinVerifyFragment();
        hybridMeshPinVerifyFragment.setArguments(bundle);
        return hybridMeshPinVerifyFragment;
    }

    public static HybridMeshPinVerifyFragment p4(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("extra_page", 1);
        bundle.putBoolean("extra_ping_settings", z10);
        HybridMeshPinVerifyFragment hybridMeshPinVerifyFragment = new HybridMeshPinVerifyFragment();
        hybridMeshPinVerifyFragment.setArguments(bundle);
        return hybridMeshPinVerifyFragment;
    }

    /* access modifiers changed from: protected */
    public Class<? extends u> L3() {
        return k.class;
    }
}
