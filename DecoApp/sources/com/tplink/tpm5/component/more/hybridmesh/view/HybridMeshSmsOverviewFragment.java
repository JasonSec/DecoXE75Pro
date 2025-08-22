package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.o;
import com.tplink.tpm5.component.more.sms.view.SmsEditFragment;
import com.tplink.tpm5.component.more.sms.view.SmsListActivity;
import com.tplink.tpm5.component.more.sms.view.SmsOverviewFragment;
import com.tplink.tpm5.component.more.sms.viewmodel.z;

public class HybridMeshSmsOverviewFragment extends SmsOverviewFragment {
    /* access modifiers changed from: protected */
    public SmsEditFragment v1() {
        return HybridMeshSmsEditFragment.T3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends SmsListActivity> w1() {
        return HybridMeshSmsListActivity.class;
    }

    /* access modifiers changed from: protected */
    public Class<? extends z> x1() {
        return o.class;
    }
}
