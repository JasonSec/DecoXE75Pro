package com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentbind;

import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EasyMeshAgentBindFragment f78021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ QsMasterResult f78022b;

    public /* synthetic */ a(EasyMeshAgentBindFragment easyMeshAgentBindFragment, QsMasterResult qsMasterResult) {
        this.f78021a = easyMeshAgentBindFragment;
        this.f78022b = qsMasterResult;
    }

    public final void run() {
        this.f78021a.K1(this.f78022b);
    }
}
