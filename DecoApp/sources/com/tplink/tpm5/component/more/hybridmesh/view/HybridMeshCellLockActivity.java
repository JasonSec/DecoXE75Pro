package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.cpe.view.CellLockActivity;
import com.tplink.tpm5.component.more.cpe.view.CellLockContainerFragment;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.b;

public class HybridMeshCellLockActivity extends CellLockActivity {
    /* access modifiers changed from: protected */
    public Class<? extends r> r3() {
        return b.class;
    }

    /* access modifiers changed from: protected */
    public CellLockContainerFragment s3() {
        return new HybridMeshCellLockContainerFragment();
    }
}
