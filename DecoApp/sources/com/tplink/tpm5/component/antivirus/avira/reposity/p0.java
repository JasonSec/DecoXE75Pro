package com.tplink.tpm5.component.antivirus.avira.reposity;

import java.util.Set;
import java.util.concurrent.Callable;

public final /* synthetic */ class p0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoAntivirusWhitelistRepository f59764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f59765b;

    public /* synthetic */ p0(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository, Set set) {
        this.f59764a = topoAntivirusWhitelistRepository;
        this.f59765b = set;
    }

    public final Object call() {
        return TopoAntivirusWhitelistRepository.v(this.f59764a, this.f59765b);
    }
}
