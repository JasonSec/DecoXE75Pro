package com.tplink.tpm5.component.more.hybridmesh.view;

import android.os.Bundle;
import com.tplink.tpm5.component.more.cpe.view.CellLockListFragment;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.b;

public class HybridMeshCellLockListFragment extends CellLockListFragment {
    public static HybridMeshCellLockListFragment z1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("cellLockParamType", z10);
        HybridMeshCellLockListFragment hybridMeshCellLockListFragment = new HybridMeshCellLockListFragment();
        hybridMeshCellLockListFragment.setArguments(bundle);
        return hybridMeshCellLockListFragment;
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> r1() {
        return b.class;
    }
}
