package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import ol.o;

public final /* synthetic */ class c1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoAtHomeRepository f75369a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f75370b;

    public /* synthetic */ c1(TopoAtHomeRepository topoAtHomeRepository, String str) {
        this.f75369a = topoAtHomeRepository;
        this.f75370b = str;
    }

    public final Object apply(Object obj) {
        return TopoAtHomeRepository.p4(this.f75369a, this.f75370b, (Boolean) obj);
    }
}
