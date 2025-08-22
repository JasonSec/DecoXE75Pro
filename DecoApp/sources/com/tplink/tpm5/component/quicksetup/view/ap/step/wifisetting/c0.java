package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;

public final /* synthetic */ class c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWifiCreateFragment f77782a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f77783b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ QsMasterResult f77784c;

    public /* synthetic */ c0(MeshWifiCreateFragment meshWifiCreateFragment, boolean z10, QsMasterResult qsMasterResult) {
        this.f77782a = meshWifiCreateFragment;
        this.f77783b = z10;
        this.f77784c = qsMasterResult;
    }

    public final void run() {
        this.f77782a.J3(this.f77783b, this.f77784c);
    }
}
