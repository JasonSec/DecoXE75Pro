package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import ol.a;

public final /* synthetic */ class h implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f79408a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f79409b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TssAccountRepository f79410c;

    public /* synthetic */ h(MeshWirelessRepository meshWirelessRepository, c cVar, TssAccountRepository tssAccountRepository) {
        this.f79408a = meshWirelessRepository;
        this.f79409b = cVar;
        this.f79410c = tssAccountRepository;
    }

    public final void run() {
        TssAccountRepository.U2(this.f79408a, this.f79409b, this.f79410c);
    }
}
