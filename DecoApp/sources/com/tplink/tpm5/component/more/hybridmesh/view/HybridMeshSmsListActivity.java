package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.n;
import com.tplink.tpm5.component.more.sms.view.SmsDetailActivity;
import com.tplink.tpm5.component.more.sms.view.SmsEditFragment;
import com.tplink.tpm5.component.more.sms.view.SmsListActivity;
import com.tplink.tpm5.component.more.sms.viewmodel.y;

public class HybridMeshSmsListActivity extends SmsListActivity {
    /* access modifiers changed from: protected */
    public Class<? extends SmsDetailActivity> F2() {
        return HybridMeshSmsDetailActivity.class;
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment G2() {
        return HybridMeshSmsEditFragment.T3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends y> H2() {
        return n.class;
    }
}
