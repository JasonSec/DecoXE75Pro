package com.tplink.tpm5.component.more.hybridmesh.view;

import com.tplink.tpm5.component.more.hybridmesh.viewmodel.q;
import com.tplink.tpm5.component.more.sms.view.SmsEditFragment;
import com.tplink.tpm5.component.more.sms.view.SmsV2DetailActivity;
import com.tplink.tpm5.component.more.sms.view.SmsV2ListFragment;
import com.tplink.tpm5.component.more.sms.viewmodel.k1;

public class HybridMeshSmsV2ListFragment extends SmsV2ListFragment {
    /* access modifiers changed from: protected */
    public Class<? extends k1> A1() {
        return q.class;
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment y1() {
        return HybridMeshSmsEditFragment.T3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends SmsV2DetailActivity> z1() {
        return HybridMeshSmsV2DetailActivity.class;
    }
}
