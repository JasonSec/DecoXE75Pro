package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.cpe.view.BandSearchActivity;
import com.tplink.tpm5.component.more.cpe.viewmodel.m;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.a;

public class HybridBandSearchActivity extends BandSearchActivity {
    /* access modifiers changed from: protected */
    public void B2() {
        new HybridMeshBandSearchFragment().show(B0(), HybridMeshBandSearchFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public Class<? extends m> s2() {
        return a.class;
    }
}
