package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.view.View;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv4Params;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshConfigBackupSettingFragment f76691a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WanIPv4Params f76692b;

    public /* synthetic */ o(MeshConfigBackupSettingFragment meshConfigBackupSettingFragment, WanIPv4Params wanIPv4Params) {
        this.f76691a = meshConfigBackupSettingFragment;
        this.f76692b = wanIPv4Params;
    }

    public final void onClick(View view) {
        this.f76691a.n2(this.f76692b, view);
    }
}
