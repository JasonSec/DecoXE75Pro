package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.cpe.view.NetworkSearchActivity;
import com.tplink.tpm5.component.more.cpe.viewmodel.j1;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.h;

public class HybridMeshNetworkSearchActivity extends NetworkSearchActivity {
    /* access modifiers changed from: protected */
    public void B2() {
        new HybridMeshNetworkSearchFragment().show(B0(), HybridMeshNetworkSearchFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public Class<? extends j1> t2() {
        return h.class;
    }
}
