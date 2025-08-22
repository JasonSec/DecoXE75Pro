package com.tplink.tpm5.component.network.client.repository;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class p0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoParentalControlsClientRepository f72527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f72528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72529c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f72530d;

    public /* synthetic */ p0(TopoParentalControlsClientRepository topoParentalControlsClientRepository, List list, String str, List list2) {
        this.f72527a = topoParentalControlsClientRepository;
        this.f72528b = list;
        this.f72529c = str;
        this.f72530d = list2;
    }

    public final Object call() {
        return TopoParentalControlsClientRepository.F(this.f72527a, this.f72528b, this.f72529c, this.f72530d);
    }
}
