package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.view.CpeProfileListFragment;
import com.tplink.tpm5.component.more.cpe.viewmodel.b0;
import com.tplink.tpm5.component.more.cpe.viewmodel.z0;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.c;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.g;

public class HybridMeshCpeProfileListFragment extends CpeProfileListFragment {
    /* access modifiers changed from: protected */
    public Class<? extends z0> Q2() {
        return g.class;
    }

    /* access modifiers changed from: protected */
    public Class<? extends b0> R2() {
        return c.class;
    }

    /* access modifiers changed from: protected */
    public void c3(CpeProfileBean cpeProfileBean) {
        HybridMeshUserCpeProfileFragment.K3(cpeProfileBean, this.X).show(getChildFragmentManager(), HybridMeshUserCpeProfileFragment.class.getName());
    }
}
