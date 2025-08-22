package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.r;
import com.tplink.tpm5.component.more.sms.view.SmsActivity;
import com.tplink.tpm5.component.more.sms.viewmodel.m1;

public class HybridMeshSmsActivity extends SmsActivity {
    /* access modifiers changed from: protected */
    public Class<? extends m1> p2() {
        return r.class;
    }

    /* access modifiers changed from: protected */
    public void s2() {
        r2(HybridMeshSmsOverviewFragment.class.getName(), new HybridMeshSmsOverviewFragment());
    }

    /* access modifiers changed from: protected */
    public void t2() {
        r2(HybridMeshSmsV2ListFragment.class.getName(), new HybridMeshSmsV2ListFragment());
    }
}
