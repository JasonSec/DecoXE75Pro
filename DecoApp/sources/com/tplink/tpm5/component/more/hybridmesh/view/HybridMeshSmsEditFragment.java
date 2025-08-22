package com.tplink.tpm5.component.more.hybridmesh.view;

import android.os.Bundle;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.m;
import com.tplink.tpm5.component.more.sms.view.SmsEditFragment;
import com.tplink.tpm5.component.more.sms.viewmodel.q;

public class HybridMeshSmsEditFragment extends SmsEditFragment {
    public static HybridMeshSmsEditFragment T3() {
        return new HybridMeshSmsEditFragment();
    }

    public static HybridMeshSmsEditFragment U3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("boxType", str);
        bundle.putString("number", str2);
        HybridMeshSmsEditFragment hybridMeshSmsEditFragment = new HybridMeshSmsEditFragment();
        hybridMeshSmsEditFragment.setArguments(bundle);
        return hybridMeshSmsEditFragment;
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> G3() {
        return m.class;
    }
}
