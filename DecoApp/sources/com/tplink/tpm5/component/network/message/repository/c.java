package com.tplink.tpm5.component.network.message.repository;

import java.util.List;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f74125a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f74126b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f74127c;

    public /* synthetic */ c(p pVar, List list, List list2) {
        this.f74125a = pVar;
        this.f74126b = list;
        this.f74127c = list2;
    }

    public final void accept(Object obj) {
        this.f74125a.d0(this.f74126b, this.f74127c, (Boolean) obj);
    }
}
