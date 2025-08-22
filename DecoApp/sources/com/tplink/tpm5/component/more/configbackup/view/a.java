package com.tplink.tpm5.component.more.configbackup.view;

import android.view.View;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupActivity f61935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f61936b;

    public /* synthetic */ a(ConfigBackupActivity configBackupActivity, ConfigBackupBean configBackupBean) {
        this.f61935a = configBackupActivity;
        this.f61936b = configBackupBean;
    }

    public final void onClick(View view) {
        this.f61935a.D2(this.f61936b, view);
    }
}
