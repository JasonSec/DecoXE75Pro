package com.tplink.tpm5.component.more.hybridmesh.view;

import android.os.Bundle;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.view.UserCpeProfileFragment;
import com.tplink.tpm5.component.more.cpe.viewmodel.x1;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.s;

public class HybridMeshUserCpeProfileFragment extends UserCpeProfileFragment {
    public static HybridMeshUserCpeProfileFragment K3(CpeProfileBean cpeProfileBean, int i10) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("cpe_profile", cpeProfileBean);
        bundle.putInt("current_profile_id", i10);
        HybridMeshUserCpeProfileFragment hybridMeshUserCpeProfileFragment = new HybridMeshUserCpeProfileFragment();
        hybridMeshUserCpeProfileFragment.setArguments(bundle);
        return hybridMeshUserCpeProfileFragment;
    }

    /* access modifiers changed from: protected */
    public Class<? extends x1> j3() {
        return s.class;
    }
}
