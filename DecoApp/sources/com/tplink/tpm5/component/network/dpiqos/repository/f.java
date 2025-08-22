package com.tplink.tpm5.component.network.dpiqos.repository;

import java.util.List;
import ol.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoDpiQosRepository f74044a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f74045b;

    public /* synthetic */ f(TopoDpiQosRepository topoDpiQosRepository, List list) {
        this.f74044a = topoDpiQosRepository;
        this.f74045b = list;
    }

    public final void run() {
        TopoDpiQosRepository.W(this.f74044a, this.f74045b);
    }
}
