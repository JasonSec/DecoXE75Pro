package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.h;
import java.util.concurrent.Callable;

public final /* synthetic */ class q implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoPortCheckerRepository f59862a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f59863b;

    public /* synthetic */ q(TopoPortCheckerRepository topoPortCheckerRepository, h hVar) {
        this.f59862a = topoPortCheckerRepository;
        this.f59863b = hVar;
    }

    public final Object call() {
        return TopoPortCheckerRepository.i(this.f59862a, this.f59863b);
    }
}
