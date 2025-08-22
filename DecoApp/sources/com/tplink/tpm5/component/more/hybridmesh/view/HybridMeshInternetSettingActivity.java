package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.cpe.viewmodel.p0;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.f;

public class HybridMeshInternetSettingActivity extends InternetSettingActivity {
    /* access modifiers changed from: protected */
    public Class<? extends p0> O2() {
        return f.class;
    }

    /* access modifiers changed from: protected */
    public void P2() {
        K1(HybridBandSearchActivity.class);
    }

    /* access modifiers changed from: protected */
    public void Q2() {
        K1(HybridMeshCellLockActivity.class);
    }

    /* access modifiers changed from: protected */
    public void R2() {
        new HybridMeshCpeProfileListFragment().show(B0(), HybridMeshCpeProfileListFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void S2() {
        K1(HybridMeshNetworkSearchActivity.class);
    }

    /* access modifiers changed from: protected */
    public void T2() {
        K1(HybridMeshRadioFrequencyActivity.class);
    }

    /* access modifiers changed from: protected */
    public void U2() {
        K1(HybridMeshWanIpActivity.class);
    }
}
