package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class r0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71035a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71036b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WirelessInfoBean f71037c;

    public /* synthetic */ r0(MeshWirelessRepository meshWirelessRepository, long j10, WirelessInfoBean wirelessInfoBean) {
        this.f71035a = meshWirelessRepository;
        this.f71036b = j10;
        this.f71037c = wirelessInfoBean;
    }

    public final Object call() {
        return this.f71035a.i1(this.f71036b, this.f71037c);
    }
}
