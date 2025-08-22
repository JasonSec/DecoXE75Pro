package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.b;
import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoMacLookupRepository f59848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f59849b;

    public /* synthetic */ f(TopoMacLookupRepository topoMacLookupRepository, b bVar) {
        this.f59848a = topoMacLookupRepository;
        this.f59849b = bVar;
    }

    public final Object call() {
        return TopoMacLookupRepository.k(this.f59848a, this.f59849b);
    }
}
