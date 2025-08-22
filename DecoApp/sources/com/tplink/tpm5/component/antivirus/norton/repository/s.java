package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.k;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoPublicIpLookupRepository f59865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f59866b;

    public /* synthetic */ s(TopoPublicIpLookupRepository topoPublicIpLookupRepository, k kVar) {
        this.f59865a = topoPublicIpLookupRepository;
        this.f59866b = kVar;
    }

    public final Object call() {
        return TopoPublicIpLookupRepository.n(this.f59865a, this.f59866b);
    }
}
